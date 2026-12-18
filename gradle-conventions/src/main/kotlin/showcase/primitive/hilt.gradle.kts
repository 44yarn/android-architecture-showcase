package showcase.primitive

import showcase.util.libs
import showcase.util.library
import showcase.util.version

plugins {
    id("com.google.devtools.ksp")
    id("com.google.dagger.hilt.android")
}

dependencies {
    add("implementation", libs.library("daggerHiltCore"))
    add("implementation", libs.library("androidxHiltNavCompose"))
    add("ksp", libs.library("daggerHiltCompiler"))
    add("ksp", libs.library("androidxHiltCompiler"))
    // Hilt bundles an older kotlin-metadata-jvm than the Kotlin compiler emits (2.5 metadata vs 2.4 max).
    // Pin it for the aggregating javac task (hiltJavaCompile*).
    add("annotationProcessor", "org.jetbrains.kotlin:kotlin-metadata-jvm:${libs.version("kotlin")}")
}
