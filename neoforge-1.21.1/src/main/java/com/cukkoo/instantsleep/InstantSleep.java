package com.cukkoo.instantsleep;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Mod(InstantSleep.MOD_ID)
public class InstantSleep {
    public static final String MOD_ID = "instantsleep";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public InstantSleep(IEventBus modEventBus, ModContainer container) {
        LOGGER.info("InstantSleep loaded — right-click a bed to skip to morning instantly");
    }
}
