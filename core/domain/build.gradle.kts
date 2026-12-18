plugins {
    alias(libs.plugins.minipos.jvm.library)
}

dependencies {
    api(project(":core:model"))
    testImplementation(libs.junit)
}
