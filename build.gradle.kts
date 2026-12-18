plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.android.library) apply false
    alias(libs.plugins.kotlin.compose) apply false
    alias(libs.plugins.kotlin.jvm) apply false
    alias(libs.plugins.ksp) apply false
    alias(libs.plugins.detekt) apply false
    alias(libs.plugins.kover)
}

dependencies {
    kover(project(":app"))
    kover(project(":core:model"))
    kover(project(":core:domain"))
    kover(project(":core:data"))
    kover(project(":core:database"))
    kover(project(":core:network"))
    kover(project(":core:designsystem"))
    kover(project(":core:testing"))
    kover(project(":feature:catalog"))
    kover(project(":feature:cart"))
    kover(project(":feature:checkout"))
    kover(project(":feature:history"))
}

kover {
    reports {
        total {
            xml {
                xmlFile.set(layout.buildDirectory.file("reports/kover/report.xml"))
            }
        }
    }
}
