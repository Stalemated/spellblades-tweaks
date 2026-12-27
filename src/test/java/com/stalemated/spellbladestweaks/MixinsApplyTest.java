package com.stalemated.spellbladestweaks;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.lang.reflect.Method;
import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

class MixinsApplyTest {
    @Test
    void spellbladesNoLongerDrawsAfterimagesPerEntity() throws Exception {
        assertEquals(List.of(), methodsContaining("net.minecraft.client.renderer.LevelRenderer", "renderCleann"));
    }

    @ParameterizedTest
    @ValueSource(strings = {
            "com.spellbladenext.items.Orb$1",
            "com.spellbladenext.items.Rifle$1",
            "com.spellbladenext.items.armor.MagisterArmor$1",
            "com.spellbladenext.items.armor.MagusArmor$1"
    })
    void itemsReuseTheirRenderer(String provider) throws Exception {
        assertEquals(1, methodsContaining(provider, "spellblades_tweaks$reuseItemRenderer").size());
    }

    @ParameterizedTest
    @CsvSource({
            "com.spellbladenext.entity.ai.MagusFollowGoal, waitForATarget",
            "net.minecraft.world.entity.LivingEntity, freezeUnlessBurning",
            "net.minecraft.world.entity.LivingEntity, neverHealBelowZero",
            "net.minecraft.world.item.ItemStack, skipItemsWithoutSpells"
    })
    void bugFixesReachTheirTarget(String target, String fix) throws Exception {
        assertEquals(1, methodsContaining(target, "spellblades_tweaks$" + fix).size());
    }

    private static List<String> methodsContaining(String className, String text) throws ClassNotFoundException {
        Class<?> target = Class.forName(className, false, MixinsApplyTest.class.getClassLoader());
        return Stream.of(target.getDeclaredMethods()).map(Method::getName).filter(name -> name.contains(text)).toList();
    }
}
