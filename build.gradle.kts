plugins {
    kotlin("jvm") version "2.3.0"
}

group = "com.example"
version = "1.0-SNAPSHOT"

repositories {
    mavenLocal()
    mavenCentral()
}

dependencies {
    testImplementation(kotlin("test"))
    implementation("com.example:broken-contracts-lib:1.0-SNAPSHOT")
}

kotlin {
    jvmToolchain(17)
}

tasks.test {
    useJUnitPlatform()
}