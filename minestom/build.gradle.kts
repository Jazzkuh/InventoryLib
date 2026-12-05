plugins {
    `java-library`
}

dependencies {
    api(project(":common"))

    compileOnly("net.minestom:minestom:2026.12.05a-26.2")
    compileOnly("net.kyori:adventure-api:5.2.0")
}
