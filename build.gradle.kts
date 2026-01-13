// Top-level build file where you can add configuration options common to all sub-projects/modules.
plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.android) apply false
    alias(libs.plugins.kotlin.kapt) apply false   // 👈 aquí es obligatorio
    alias(libs.plugins.hilt.android) apply false // opcional, pero recomendable
    alias(libs.plugins.ksp) apply false
}