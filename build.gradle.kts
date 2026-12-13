import org.jetbrains.kotlin.gradle.ExperimentalWasmDsl
import org.jetbrains.kotlin.gradle.targets.js.yarn.YarnRootExtension

plugins {
    alias(libs.plugins.kotlin.multiplatform)
    alias(libs.plugins.kotlin.serialization)

    alias(libs.plugins.compose.multiplatform)
    alias(libs.plugins.compose.compiler)

    alias(libs.plugins.spotless)
}

kotlin {
    val javaVersion = libs.versions.java.get()
    jvmToolchain(javaVersion.toInt())

    js(IR) {
        browser()
        binaries.executable()
    }

    @OptIn(ExperimentalWasmDsl::class)
    wasmJs {
        browser()
        binaries.executable()
    }

    sourceSets {
        val webMain by creating {}
        jsMain {}
        wasmJsMain {}

        commonMain.dependencies {
            implementation(libs.kotlinx.datetime)
            implementation(libs.kotlinx.serialization.json)

            implementation(libs.compose.runtime)
            implementation(libs.compose.foundation)
            implementation(libs.compose.material3)
            implementation(libs.material.icons.extended)
            implementation(libs.compose.adaptive)
            implementation(libs.compose.ui)
            implementation(libs.compose.components.resources)
            implementation(libs.material3.adaptive.navigation.suite)

            implementation(libs.compose.ui.tooling.preview)

            implementation(libs.lifecycle.viewmodel)
            implementation(libs.lifecycle.viewmodel.compose)

            implementation(npm("@js-joda/timezone", "2.3.0"))
        }
        commonTest.dependencies {
            implementation(kotlin("test"))
        }
    }
}

rootProject.extensions.configure<YarnRootExtension> {
    resolution("serialize-javascript", "7.1.3")
    resolution("webpack", "5.104.1")
    resolution("diff", "8.0.3")
    resolution("qs", "6.16.1")
    resolution("uuid", "11.1.1")
    resolution("webpack-dev-server", "5.2.6")
    resolution("ws", "8.21.0")
    resolution("fast-uri", "3.1.9")
    resolution("js-yaml", "4.3.2")
    resolution("body-parser", "1.20.9")
    resolution("compression", "1.8.2")
    resolution("cross-spawn", "7.1.1")
    resolution("engine.io", "6.6.13")
    resolution("follow-redirects", "1.16.2")
    resolution("http-proxy-middleware", "2.0.12")
    resolution("launch-editor", "2.14.2")
    resolution("proxy-addr", "2.0.8")
    resolution("shell-quote", "1.11.0")
    resolution("source-map-js", "1.2.2")
    resolution("terser", "5.51.3")
    resolution("webpack-dev-middleware", "7.4.6")
    resolution("websocket-driver", "0.8.3")
    resolution("brace-expansion", "2.1.7")
}

spotless {
    kotlin {
        ktlint()
        target("**/*.kt")
        targetExclude("build/**/*.kt", "bin/**/*.kt")
    }

    kotlinGradle {
        ktlint()
        target("**/*.kts")
        targetExclude("build/**/*.kts", "bin/**/*.kts")
    }
}
