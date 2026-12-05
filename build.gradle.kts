subprojects {
    apply(plugin = "java-library")
    apply(plugin = "maven-publish")

    group = providers.gradleProperty("group").getOrElse("com.jazzkuh.inventorylib")
    version = providers.gradleProperty("version").getOrElse("1.1-SNAPSHOT")

    extensions.configure<JavaPluginExtension> {
        toolchain {
            languageVersion = JavaLanguageVersion.of(25)
        }
    }

    tasks.withType<JavaCompile>().configureEach {
        options.encoding = "UTF-8"
        if (project.name == "common") {
            options.release.set(21)
        }
        options.compilerArgs.add("-parameters")
    }

    dependencies {
        "compileOnly"("org.projectlombok:lombok:1.18.48")
        "annotationProcessor"("org.projectlombok:lombok:1.18.48")
        "compileOnly"("net.kyori:adventure-text-minimessage:5.2.0")
    }

    extensions.configure<PublishingExtension> {
        publications {
            create<MavenPublication>("maven") {
                from(components["java"])
            }
        }
    }
}
