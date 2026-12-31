plugins {
    java
}

repositories {
    mavenCentral()
    maven { url = uri("https://maven-central.storage-download.googleapis.com/maven2/") } // Maven Central 이 막힌 네트워크용 예비(같은 내용의 공개 미러)
}

dependencies {
    implementation("org.yaml:snakeyaml:1.24")
    implementation("org.apache.logging.log4j:log4j-slf4j-impl:2.14.1")
    implementation("org.apache.commons:commons-lang3:3.18.0")
    runtimeOnly("com.h2database:h2:1.4.199")
    testImplementation("junit:junit:4.12")
}
