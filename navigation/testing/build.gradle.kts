plugins {
    alias(libs.plugins.navkit.kmp.library)
    alias(libs.plugins.navkit.kmp.desktop)
}

kotlin {
    sourceSets {
        commonMain {
            dependencies {
                implementation(projects.navigation.api)
                implementation(projects.navigation.impl)
            }
        }
        commonTest {
            dependencies {
                implementation(libs.navigation3.runtime)
            }
        }
    }
}
