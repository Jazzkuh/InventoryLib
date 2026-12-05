plugins {
    `java-library`
}

dependencies {
    api(project(":common"))

    compileOnly("io.papermc.paper:paper-api:26.2.build.135-stable")
}
