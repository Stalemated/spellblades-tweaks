import dev.kikugie.stonecutter.build.StonecutterBuildExtension

val sc = extensions.getByType<StonecutterBuildExtension>()

fun dependencyVersion(key: String): String = sc.properties.get<String>("deps.$key")

val mixinSquared = "com.github.bawnorton.mixinsquared:mixinsquared-fabric:${dependencyVersion("mixinsquared")}"

val compileMods = listOf(
    "maven.modrinth:spellblades-and-such:${dependencyVersion("spellblades")}",
    "maven.modrinth:spell-engine:${dependencyVersion("spell_engine")}",
    "maven.modrinth:spell-power:${dependencyVersion("spell_power")}",
    "maven.modrinth:azurelib:${dependencyVersion("azurelib")}",
)

val runtimeMods = listOf(
    "maven.modrinth:runes:${dependencyVersion("runes")}",
    "maven.modrinth:extra-rpg-attributes:${dependencyVersion("extra_rpg_attributes")}",
    "maven.modrinth:trinkets:${dependencyVersion("trinkets")}",
    "maven.modrinth:cloth-config:${dependencyVersion("cloth_config")}",
    "maven.modrinth:playeranimator:${dependencyVersion("playeranimator")}",
    "dev.onyxstudios.cardinal-components-api:cardinal-components-base:${dependencyVersion("cardinal_components")}",
    "dev.onyxstudios.cardinal-components-api:cardinal-components-entity:${dependencyVersion("cardinal_components")}",
)

val runtimeLibraries = listOf(
    "com.github.ZsoltMolnarrr:TinyConfig:${dependencyVersion("tiny_config")}",
    "me.shedaniel.cloth:basic-math:${dependencyVersion("basic_math")}",
)

repositories {
    exclusiveContent {
        forRepository { maven("https://maven.ladysnake.org/releases") { name = "Ladysnake" } }
        filter { includeGroup("dev.onyxstudios.cardinal-components-api") }
    }
    exclusiveContent {
        forRepository { maven("https://maven.shedaniel.me/") { name = "Shedaniel" } }
        filter { includeGroup("me.shedaniel.cloth") }
    }
    exclusiveContent {
        forRepository { maven("https://jitpack.io") { name = "JitPack" } }
        filter {
            includeGroup("com.github.ZsoltMolnarrr")
            includeGroup("com.github.bawnorton.mixinsquared")
        }
    }
}

dependencies {
    add("implementation", mixinSquared)
    add("annotationProcessor", mixinSquared)
    add("include", mixinSquared)

    compileMods.forEach {
        add("modCompileOnly", it) { isTransitive = false }
        add("modLocalRuntime", it) { isTransitive = false }
    }
    runtimeMods.forEach { add("modLocalRuntime", it) { isTransitive = false } }
    runtimeLibraries.forEach { add("localRuntime", it) { isTransitive = false } }
}
