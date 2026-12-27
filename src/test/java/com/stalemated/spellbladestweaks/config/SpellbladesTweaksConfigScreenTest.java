package com.stalemated.spellbladestweaks.config;

import com.stalemated.lib.compat.yacl.SLibTesting;
import com.stalemated.lib.config.InMemoryConfigManager;
import org.junit.jupiter.api.Test;

import java.nio.file.Path;

class SpellbladesTweaksConfigScreenTest {
    @Test
    void theConfigScreenBuilds() throws Exception {
        SLibTesting.assertScreenBuilds(
                SpellbladesTweaksConfigScreen.builder(null, new InMemoryConfigManager<>(new SpellbladesTweaksConfig(), SpellbladesTweaksConfig::new, null)),
                Path.of(SpellbladesTweaksConfigScreenTest.class.getResource("/assets/spellblades_tweaks/lang/en_us.json").toURI())
        );
    }
}
