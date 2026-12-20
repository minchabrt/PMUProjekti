plugins {
    alias(libs.plugins.android.application) apply false
    id("com.google.devtools.ksp") version "2.3.9" apply false
    alias(libs.plugins.safe.args) apply false
}
