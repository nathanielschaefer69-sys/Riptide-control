
package com.example.riptidecontrol;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class RiptideControl implements ModInitializer {
    public static final String MOD_ID = "riptide_control";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("Riptide Control loaded. Riptide is disabled.");
    }
}
