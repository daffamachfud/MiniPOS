plugins {
    `kotlin-dsl`
}

group = "id.daffamachfud.minipos.buildlogic"

java {
    sourceCompatibility = JavaVersion.VERSION_17
    targetCompatibility = JavaVersion.VERSION_17
}

dependencies {
    compileOnly(libs.android.gradlePlugin)
    compileOnly(libs.kotlin.gradlePlugin)
    implementation(libs.detekt.gradlePlugin)
}

gradlePlugin {
    plugins {
        register("androidApplication") {
            id = "minipos.android.application"
            implementationClass = "id.daffamachfud.minipos.AndroidApplicationConventionPlugin"
        }
        register("androidLibrary") {
            id = "minipos.android.library"
            implementationClass = "id.daffamachfud.minipos.AndroidLibraryConventionPlugin"
        }
        register("jvmLibrary") {
            id = "minipos.jvm.library"
            implementationClass = "id.daffamachfud.minipos.JvmLibraryConventionPlugin"
        }
    }
}
