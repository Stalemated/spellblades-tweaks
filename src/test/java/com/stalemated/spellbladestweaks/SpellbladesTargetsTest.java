package com.stalemated.spellbladestweaks;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.MethodInsnNode;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

class SpellbladesTargetsTest {
    @Test
    void theCancelledMixinOnlyDrawsAfterimages() throws Exception {
        List<String> injected = classNode("com.spellbladenext.mixin.RenderMixin").methods.stream()
                .map(method -> method.name)
                .filter(name -> !name.startsWith("<"))
                .toList();

        assertEquals(List.of("renderCleann"), injected);
    }

    @ParameterizedTest
    @CsvSource({
            "com.spellbladenext.mixin.LivingEntityMixin, tick_SB_HEAD, setTicksFrozen, 2",
            "com.spellbladenext.mixin.LivingEntityMixin, hurtreal, heal, 1",
            "com.spellbladenext.mixin.SpellRenderMixin, iconTextureReplaceSpellblade, setReturnValue, 1",
            "com.spellbladenext.effect.Hex, removeAttributeModifiers, findClosestMatch, 1",
            "com.spellbladenext.Spellblades, lambda$onInitialize$65, findClosestMatch, 1",
            "com.spellbladenext.entity.Magister, tick, getEntities, 1",
            "com.spellbladenext.entity.ai.MagusAttackGoal, spawnParticlesSlash, schedule, 1",
            "com.spellbladenext.entity.ai.MagusThrowGoal, spawnParticlesSlash, schedule, 1"
    })
    void theChangedCallsAreTheOnlyOnesInTheirMethod(String owner, String caller, String call, int expected) throws Exception {
        long calls = classNode(owner).methods.stream()
                .filter(method -> method.name.equals(caller))
                .flatMap(method -> Stream.of(method.instructions.toArray()))
                .filter(instruction -> instruction instanceof MethodInsnNode invoked && invoked.name.equals(call))
                .count();

        assertEquals(expected, calls);
    }

    private static ClassNode classNode(String className) throws IOException {
        ClassNode node = new ClassNode();
        try (InputStream bytes = SpellbladesTargetsTest.class.getResourceAsStream("/" + className.replace('.', '/') + ".class")) {
            new ClassReader(bytes).accept(node, ClassReader.SKIP_DEBUG | ClassReader.SKIP_FRAMES);
        }
        return node;
    }
}
