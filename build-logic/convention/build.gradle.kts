plugins {
    `kotlin-dsl`
}

group = "io.thernal.navkit.buildlogic"

kotlin {
    jvmToolchain(libs.versions.jvm.get().toInt())
}

// compileOnly throughout: the plugins themselves are put on the consuming build's classpath by the
// root `build.gradle.kts`, which declares each one `apply false`. These entries only supply the
// Gradle DSL types the conventions below configure.
dependencies {
    compileOnly(libs.android.gradle.plugin)
    compileOnly(libs.kotlin.gradle.plugin)
    compileOnly(libs.compose.compiler.gradle.plugin)
    // implementation, not compileOnly: unlike the others, the Detekt plugin is applied by a
    // convention rather than declared in the root build, so it has to travel with build-logic.
    implementation(libs.detekt.gradle.plugin)
    testImplementation(libs.junit4)
}

gradlePlugin {
    plugins {
        register("kmpLibrary") {
            id = "io.thernal.navkit.kmp.library"
            implementationClass = "io.thernal.navkit.buildlogic.KmpLibraryConventionPlugin"
        }
        register("kmpDesktop") {
            id = "io.thernal.navkit.kmp.desktop"
            implementationClass = "io.thernal.navkit.buildlogic.KmpDesktopConventionPlugin"
        }
        register("compose") {
            id = "io.thernal.navkit.compose"
            implementationClass = "io.thernal.navkit.buildlogic.ComposeConventionPlugin"
        }
        register("androidApplication") {
            id = "io.thernal.navkit.android.application"
            implementationClass = "io.thernal.navkit.buildlogic.AndroidApplicationConventionPlugin"
        }
        register("injection") {
            id = "io.thernal.navkit.injection"
            implementationClass = "io.thernal.navkit.buildlogic.InjectionConventionPlugin"
        }
    }
}
