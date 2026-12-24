package com.lusoplays.warcompat;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraftforge.registries.ForgeRegistries;

/** Identifies entities using the namespace of their registered entity type. */
public final class FactionClassifier {
    public enum Faction {
        HUSKWEFT,
        IRONTIDE,
        OTHER
    }

    private FactionClassifier() {
    }

    public static Faction of(Entity entity) {
        if (entity == null) {
            return Faction.OTHER;
        }

        ResourceLocation key = ForgeRegistries.ENTITY_TYPES.getKey(entity.getType());
        if (key == null) {
            return Faction.OTHER;
        }

        return switch (key.getNamespace()) {
            case "huskweft" -> Faction.HUSKWEFT;
            case "irontide" -> Faction.IRONTIDE;
            default -> Faction.OTHER;
        };
    }

    public static boolean areRivals(Entity first, Entity second) {
        Faction firstFaction = of(first);
        Faction secondFaction = of(second);

        return (firstFaction == Faction.HUSKWEFT && secondFaction == Faction.IRONTIDE)
                || (firstFaction == Faction.IRONTIDE && secondFaction == Faction.HUSKWEFT);
    }
}
