import net.neoforged.moddevgradle.dsl.NeoForgeExtension

plugins {
    id("com.iamkaf.multiloader.common")
}

val minecraftVersion = project.name

val accessTransformer = rootProject.file("versions/$minecraftVersion/common/src/main/resources/META-INF/accesstransformer.cfg")

// Graph-only builds skip ModDevGradle, so the extension exists only when the plugin is applied.
if (accessTransformer.isFile) {
    pluginManager.withPlugin("net.neoforged.moddev") {
        extensions.configure<NeoForgeExtension> {
            accessTransformers.from(accessTransformer)
        }
    }
}

dependencies {
    compileOnly("org.slf4j:slf4j-api:1.7.36")
}
