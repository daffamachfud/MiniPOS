plugins {
    alias(libs.plugins.minipos.android.library)
}

android {
    namespace = "id.daffamachfud.minipos.core.data"
}

dependencies {
    implementation(project(":core:domain"))
    implementation(project(":core:database"))
    implementation(project(":core:network"))

    testImplementation(libs.junit)
    testImplementation(libs.kotlinx.coroutines.test)
}
