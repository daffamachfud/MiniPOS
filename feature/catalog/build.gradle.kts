plugins {
    alias(libs.plugins.minipos.android.library)
}

android {
    namespace = "id.daffamachfud.minipos.feature.catalog"
}

dependencies {
    implementation(project(":core:domain"))
    implementation(project(":core:designsystem"))
}
