package com.stalemated.spellbladestweaks;

import org.junit.jupiter.api.Test;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.tree.ClassNode;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;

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

    private static ClassNode classNode(String className) throws IOException {
        ClassNode node = new ClassNode();
        try (InputStream bytes = SpellbladesTargetsTest.class.getResourceAsStream("/" + className.replace('.', '/') + ".class")) {
            new ClassReader(bytes).accept(node, ClassReader.SKIP_CODE);
        }
        return node;
    }
}
