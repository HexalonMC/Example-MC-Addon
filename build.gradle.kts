plugins {
    id("java-library")
    id("com.gradleup.shadow") version "9.6.1"
}

repositories {
    mavenCentral()
    maven("https://repo.papermc.io/repository/maven-public/")
    maven("https://gamingto12.me/maven")
}

dependencies {
    compileOnly("io.papermc.paper:paper-api:26.3.build.+")
    implementation("me.gamingto12:hexalon-minecraft-api:1.5.3") // not compileOnly since we are only using the Minecraft helpers
}

java {
    toolchain.languageVersion = JavaLanguageVersion.of(25)
}

tasks {
    build {
        dependsOn(shadowJar)
    }

    processResources {
        val props = mapOf("version" to version)
        filesMatching("paper-plugin.yml") {
            expand(props)
        }
    }

    shadowJar {
        archiveFileName.set("HexalonMCExample.jar")
        // replace `com.example.exampleaddon` with your package.
        // relocating the package is also required or else the plugin with throw errors to console.
        relocate("me.gamingto12.api.minecraft", "com.example.exampleaddon.libs.hexalon")
    }
}
