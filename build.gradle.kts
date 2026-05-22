plugins {
    id("java")
}

group = "com.swnck.heapiest"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

tasks.withType<JavaExec>().configureEach {
    jvmArgs(
        "--enable-native-access=ALL-UNNAMED",
        "-Djava.library.path=src/main/java/com/swnck/heapiest"
    )
}

tasks.jar {
    manifest {
        attributes["Main-Class"] = "com.swnck.heapiest.SimulateHeapOverflow"
    }
}