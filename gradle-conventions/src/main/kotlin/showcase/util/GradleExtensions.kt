package showcase.util

import com.android.build.api.dsl.ApplicationExtension
import com.android.build.api.dsl.CommonExtension
import org.gradle.api.Project
import org.gradle.api.artifacts.MinimalExternalModuleDependency
import org.gradle.api.artifacts.VersionCatalog
import org.gradle.api.artifacts.VersionCatalogsExtension
import org.gradle.kotlin.dsl.configure
import org.gradle.kotlin.dsl.getByType

val Project.libs: VersionCatalog
    get() = extensions.getByType<VersionCatalogsExtension>().named("libs")

fun VersionCatalog.version(name: String): String =
    findVersion(name).get().requiredVersion

fun VersionCatalog.library(name: String): MinimalExternalModuleDependency =
    findLibrary(name).get().get()

fun Project.android(action: CommonExtension.() -> Unit) {
    extensions.configure(action)
}

fun Project.androidApplication(action: ApplicationExtension.() -> Unit) {
    extensions.configure(action)
}
