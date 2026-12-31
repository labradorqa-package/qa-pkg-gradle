plugins {
    java
}

repositories {
    mavenCentral()
}

dependencies {
    implementation("org.yaml:snakeyaml:1.24")
    implementation("org.apache.logging.log4j:log4j-slf4j-impl:2.14.1")
    implementation("org.apache.commons:commons-lang3:3.18.0")
    runtimeOnly("com.h2database:h2:1.4.199")
    testImplementation("junit:junit:4.12")
}
