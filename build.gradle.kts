import com.github.jengelman.gradle.plugins.shadow.tasks.ShadowJar

plugins {
    java
    id("gg.essential.loom") version "1.15.54"
    id("com.gradleup.shadow") version "9.6.1"
}

group = "si.seraph"
version = property("modVersion") as String
base.archivesName = "seraph"

java.toolchain.languageVersion = JavaLanguageVersion.of(8)

loom {
    // Loads the coremod in the development client; in production FML reads the manifest instead
    runConfigs.named("client") {
        vmArg("-Dfml.coreMods.load=si.seraph.mod.forge.SeraphLoadingPlugin")
    }
    forge {
        pack200Provider = dev.architectury.pack200.java.Pack200Adapter()
    }
}

repositories {
    mavenCentral()
    maven("https://repo.essential.gg/repository/maven-public")
    maven("https://repo.hypixel.net/repository/Hypixel/")
}

// Libraries embedded in the mod jar
val shade: Configuration by configurations.creating
configurations.implementation { extendsFrom(shade) }

dependencies {
    minecraft("com.mojang:minecraft:1.8.9")
    mappings("de.oceanlabs.mcp:mcp_stable:22-1.8.9")
    forge("net.minecraftforge:forge:1.8.9-11.15.1.2318-1.8.9")

    shade("org.jetbrains.kotlin:kotlin-stdlib:2.3.10")
    shade("org.jetbrains.kotlinx:kotlinx-serialization-json-jvm:1.9.0")
    shade("org.ow2.asm:asm-util:9.8")
    shade("org.antlr:antlr4-runtime:4.13.2")
    shade("org.java-websocket:Java-WebSocket:1.6.0")
    shade("org.slf4j:slf4j-api:2.0.13")
    shade("com.moandjiezana.toml:toml4j:0.7.2") { isTransitive = false } // Gson comes from Minecraft
    shade("net.hypixel:mod-api:1.0.1") { isTransitive = false }
    shade("io.sentry:sentry:8.33.0")
    shade("org.mozilla:rhino:1.7.15.1")
    // HTML renderer of the settings screen: not published anywhere, extracted from the original jar
    shade(files("libs/ultralight-bindings-1.0.0.jar"))

    // Provided by the Lunar client at runtime
    compileOnly("net.kyori:adventure-api:4.9.3")

    // Only used for @SneakyThrows: the original was Kotlin, which has no checked exceptions
    compileOnly("org.projectlombok:lombok:1.18.48")
    annotationProcessor("org.projectlombok:lombok:1.18.48")
}

// Minecraft brings ASM 5.0.3 (another artifact name, so Gradle sees no conflict): ours has to come first
sourceSets.main {
    compileClasspath = shade + compileClasspath
    runtimeClasspath = shade + runtimeClasspath
}

tasks {
    withType<JavaCompile>().configureEach {
        options.encoding = "UTF-8"
        options.compilerArgs.add("-Xlint:-options")
    }

    processResources {
        val props = mapOf("version" to project.version)
        inputs.properties(props)
        filesMatching(listOf("mcmod.info", "si/seraph/mod/build-info.properties")) { expand(props) }
    }

    jar { archiveClassifier = "thin" }

    val shadowJar = named<ShadowJar>("shadowJar") {
        archiveClassifier = "dev"
        configurations = listOf(shade)
        duplicatesStrategy = DuplicatesStrategy.EXCLUDE
        mergeServiceFiles()

        // Private copies, so that other mods can ship other versions
        val libs = "si.seraph.libs"
        for (name in listOf(
            "kotlin", "kotlinx", "org.jetbrains.annotations", "org.intellij.lang.annotations",
            "org.objectweb.asm", "org.antlr.v4", "org.java_websocket", "org.slf4j",
            "com.moandjiezana.toml", "net.hypixel", "io.sentry", "org.mozilla",
        )) relocate(name, "$libs.$name")

        // Forge 1.8.9 reads every class of a mod jar with ASM 5, which rejects Java 9+ classes
        exclude("META-INF/versions/**", "**/module-info.class", "META-INF/maven/**", "META-INF/proguard/**")
        exclude("META-INF/*.kotlin_module", "**/*.kotlin_builtins", "**/*.kotlin_metadata")
    }

    remapJar {
        inputFile = shadowJar.flatMap { it.archiveFile }
        archiveClassifier = ""
        manifest.attributes(
            "FMLCorePlugin" to "si.seraph.mod.forge.SeraphLoadingPlugin",
            "FMLCorePluginContainsFMLMod" to "true",
        )
    }
}
