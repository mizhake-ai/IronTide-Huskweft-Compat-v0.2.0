package com.lusoplays.warcompat;

import java.util.Comparator;
import java.util.List;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/** Adds basic rival-faction targeting and retaliation to ordinary Mob entities. */
@Mod.EventBusSubscriber(modid = WarCompat.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public final class FactionCombatEvents {
    private static final double SEARCH_RADIUS = 40.0D;
    private static final int SEARCH_INTERVAL_TICKS = 20;
    private static final String LAST_RIVAL_HIT = "warcompat_last_rival_hit";

    private FactionCombatEvents() {
    }

    /** Immediately retaliate when a mob is damaged by a living rival. */
    @SubscribeEvent
    public static void onLivingHurt(LivingHurtEvent event) {
        LivingEntity victim = event.getEntity();
        if (victim.level().isClientSide || !(victim instanceof Mob victimMob)) {
            return;
        }

        LivingEntity attacker = event.getSource().getEntity() instanceof LivingEntity living
                ? living
                : null;

        if (attacker == null || !attacker.isAlive() || !FactionClassifier.areRivals(victim, attacker)) {
            return;
        }

        victimMob.getPersistentData().putUUID(LAST_RIVAL_HIT, attacker.getUUID());
        victimMob.setTarget(attacker);

        // Keep ordinary Mob attackers focused on the entity that hit them.
        if (attacker instanceof Mob attackerMob && attackerMob.getTarget() != victim) {
            attackerMob.setTarget(victim);
        }
    }

    /** Periodically find the closest rival in a bounded area. */
    @SubscribeEvent
    public static void onLivingTick(LivingEvent.LivingTickEvent event) {
        LivingEntity living = event.getEntity();
        if (living.level().isClientSide || !(living instanceof Mob mob) || !living.isAlive()) {
            return;
        }

        if (FactionClassifier.of(mob) == FactionClassifier.Faction.OTHER) {
            return;
        }
        if (living.tickCount % SEARCH_INTERVAL_TICKS != 0) {
            return;
        }

        LivingEntity currentTarget = mob.getTarget();
        if (currentTarget != null && currentTarget.isAlive()
                && FactionClassifier.areRivals(mob, currentTarget)) {
            return;
        }

        Level level = mob.level();
        AABB searchArea = mob.getBoundingBox().inflate(SEARCH_RADIUS);
        List<Mob> rivals = level.getEntitiesOfClass(
                Mob.class,
                searchArea,
                candidate -> candidate != mob
                        && candidate.isAlive()
                        && FactionClassifier.areRivals(mob, candidate)
        );

        rivals.stream()
                .filter(mob::canAttack)
                .min(Comparator.comparingDouble(mob::distanceToSqr))
                .ifPresent(mob::setTarget);
    }
}
