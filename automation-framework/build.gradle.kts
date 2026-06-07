plugins {
    kotlin("jvm") version "1.9.22"
}

repositories {
    mavenCentral()
}

dependencies {
    implementation("org.jetbrains.kotlin:kotlin-stdlib")
    
    // JUnit 5
    testImplementation("org.junit.jupiter:junit-jupiter-api:5.10.1")
    testRuntimeOnly("org.junit.jupiter:junit-jupiter-engine:5.10.1")
    testImplementation("org.junit.jupiter:junit-jupiter-params:5.10.1")
    testImplementation("org.junit.platform:junit-platform-launcher:1.10.1")
    
    // RestAssured
    testImplementation("io.rest-assured:rest-assured:5.3.2")
    testImplementation("io.rest-assured:kotlin-extensions:5.3.2")
    
    // Selenium for UI Automation
    testImplementation("org.seleniumhq.selenium:selenium-java:4.16.1")
    
    // Jackson YAML/JSON for Config and Serialization
    testImplementation("com.fasterxml.jackson.module:jackson-module-kotlin:2.15.3")
    testImplementation("com.fasterxml.jackson.dataformat:jackson-dataformat-yaml:2.15.3")
    
    // Logging
    testImplementation("org.slf4j:slf4j-api:2.0.9")
    testImplementation("org.slf4j:slf4j-simple:2.0.9")
}

tasks.test {
    useJUnitPlatform()
    testLogging {
        events("passed", "skipped", "failed")
    }
}
