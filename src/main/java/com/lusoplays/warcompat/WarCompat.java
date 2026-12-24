package com.lusoplays.warcompat;

import com.mojang.logging.LogUtils;
import net.minecraftforge.fml.common.Mod;
import org.slf4j.Logger;

/** Main entry point for the Iron Tide / Huskweft compatibility mod. */
@Mod(WarCompat.MOD_ID)
public final class WarCompat {
    public static final String MOD_ID = "warcompat";
    private static final Logger LOGGER = LogUtils.getLogger();

    public WarCompat() {
        LOGGER.info("Iron Tide: War Against Huskweft compatibility mod loaded.");
    }
}
