package com.cukkoo.instantsleep;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class InstantSleep implements ModInitializer {
    public static final String MOD_ID = "instantsleep";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("InstantSleep loaded — right-click a bed to skip to morning instantly");
    }
}
