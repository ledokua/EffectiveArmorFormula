package net.ledok.effectivearmor;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class EffectiveArmorFormulaMod implements ModInitializer {
    public static final String MOD_ID = "effective_armor";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("Effective Armor Formula mod has been initialized!");
    }
}
