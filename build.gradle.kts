val kotlin_version: String by project
val logback_version: String by project

plugins {
    kotlin("jvm") version "2.3.0"
    id("io.ktor.plugin") version "3.4.0"
}

group = "com.github.emberlyte"
version = "0.0.1"

application {
    mainClass.set("com.github.emberlyte.ApplicationKt")
}

kotlin {
    jvmToolchain(21)
}


ktor {
    fatJar {
        archiveFileName.set("app.jar")
    }
}


val exposedVersion = "1.0.0"

dependencies {

    implementation("com.zaxxer:HikariCP:7.0.2")

    implementation("org.xerial:sqlite-jdbc:3.51.2.0")

    implementation("org.jetbrains.exposed:exposed-core:$exposedVersion")
    implementation("org.jetbrains.exposed:exposed-dao:$exposedVersion")
    implementation("org.jetbrains.exposed:exposed-jdbc:$exposedVersion")

    implementation("io.github.cdimascio:dotenv-kotlin:6.4.1")

    implementation("dev.inmo:tgbotapi-jvm:30.0.2")

    implementation("ch.qos.logback:logback-classic:1.5.32")

    implementation("io.ktor:ktor-server-core-jvm")
    implementation("io.ktor:ktor-server-netty")
    implementation("ch.qos.logback:logback-classic:$logback_version")
    implementation("io.ktor:ktor-server-core")
    implementation("io.ktor:ktor-server-config-yaml")
    testImplementation("io.ktor:ktor-server-test-host")
    testImplementation("org.jetbrains.kotlin:kotlin-test-junit:$kotlin_version")
}
