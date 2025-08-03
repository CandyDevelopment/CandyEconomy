plugins {
    alias(libs.plugins.kotlin.jvm)
    alias(libs.plugins.kotlin.kapt)
    alias(libs.plugins.kotlin.plugin.serialization)
}

allprojects {
    apply(plugin = "org.jetbrains.kotlin.jvm")
    apply(plugin = "org.jetbrains.kotlin.kapt")
    apply(plugin = "org.jetbrains.kotlin.plugin.serialization")

    group = "net.deechael"
    version = "1.0-SNAPSHOT"

    repositories {
        mavenCentral()
        maven {
            name = "papermc"
            url = uri("https://repo.papermc.io/repository/maven-public/")
        }
        maven {
            url = uri("https://repo.extendedclip.com/releases/")
        }
        maven("https://repo.codemc.org/repository/maven-public")
        maven("https://repo.codemc.org/repository/maven-snapshots")
        maven("https://repo.momirealms.net/releases/")
        maven("https://maven.nostal.ink/repository/maven-public")
        maven("https://maven.elytrium.net/repo/")
        maven("https://repo.minebench.de/")
        maven("https://repo.rosewooddev.io/repository/public/")
        maven("https://jitpack.io")
        maven("https://repo.auroramc.gg/releases/")
        maven("https://repo.thenextlvl.net/releases")
    }

    dependencies {
        // tasks
        implementation(rootProject.libs.kotlinx.coroutines)
        implementation(rootProject.libs.krontab)
        // serialization
        implementation(rootProject.libs.kotlinx.serialization.core)
        implementation(rootProject.libs.kotlinx.serialization.json)
        implementation(rootProject.libs.tomlkt)
        // adventure extension
        implementation(rootProject.libs.advkt)
        // database
        implementation(rootProject.libs.exposed.core)
        implementation(rootProject.libs.exposed.jdbc)
        implementation(rootProject.libs.exposed.dao)
        implementation(rootProject.libs.exposed.javatime)
        implementation(rootProject.libs.exposed.json)
        implementation(rootProject.libs.hikaricp)
        implementation(rootProject.libs.h2)
        implementation(rootProject.libs.mysql)
        implementation(rootProject.libs.mariadb)
        implementation(rootProject.libs.postgresql)
        implementation(rootProject.libs.mongodb.driver)
        implementation(rootProject.libs.mongodb.bson)
        // cache
        implementation(rootProject.libs.caffeine)
        implementation(rootProject.libs.aedile)
    }

    kotlin {
        jvmToolchain(21)
    }
}