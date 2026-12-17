package id.daffamachfud.minipos

import com.android.build.api.dsl.ApplicationExtension
import com.android.build.api.dsl.LibraryExtension
import org.gradle.api.JavaVersion

internal fun configureKotlinAndroid(
    extension: ApplicationExtension,
) {
    extension.apply {
        compileSdk {
            version = release(37)
        }
        defaultConfig {
            minSdk = 26
        }
        compileOptions {
            sourceCompatibility = JavaVersion.VERSION_11
            targetCompatibility = JavaVersion.VERSION_11
        }
    }
}

internal fun configureKotlinAndroid(
    extension: LibraryExtension,
) {
    extension.apply {
        compileSdk {
            version = release(37)
        }
        defaultConfig {
            minSdk = 26
        }
        compileOptions {
            sourceCompatibility = JavaVersion.VERSION_11
            targetCompatibility = JavaVersion.VERSION_11
        }
    }
}
