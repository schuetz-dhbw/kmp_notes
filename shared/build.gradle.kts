import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.androidMultiplatformLibrary)
    alias(libs.plugins.composeMultiplatform)
    alias(libs.plugins.composeCompiler)
    alias(libs.plugins.kotlinSerialization)
    alias(libs.plugins.sqldelight)
}

kotlin {
    jvm()
    
    android {
       namespace = "de.dhbw.heidenheim.schuetz.notes.shared"
       compileSdk = libs.versions.android.compileSdk.get().toInt()
       minSdk = libs.versions.android.minSdk.get().toInt()
    
       compilerOptions {
           jvmTarget = JvmTarget.JVM_11
       }
       androidResources {
           enable = true
       }
       withHostTest {
           isIncludeAndroidResources = true
       }
       withDeviceTestBuilder {
           sourceSetTreeName = "test"
       }.configure {
           instrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
       }
    }
    
    sourceSets {
        androidMain.dependencies {
            implementation(libs.compose.uiToolingPreview)
            implementation(libs.compose.uiTooling)
            // Datenbank-Treiber für Android
            implementation(libs.sqldelight.android.driver)
            // androidContext() für Koin
            implementation(libs.koin.android)
            // HTTP-Engine für Android
            implementation(libs.ktor.client.okhttp)
        }
        jvmMain.dependencies {
            // Datenbank-Treiber für Desktop (JDBC + SQLite)
            implementation(libs.sqldelight.sqlite.driver)
            // HTTP-Engine für Desktop (OkHttp läuft auf jeder JVM)
            implementation(libs.ktor.client.okhttp)
        }
        commonMain.dependencies {
            implementation(libs.compose.runtime)
            implementation(libs.compose.foundation)
            implementation(libs.compose.material3)
            implementation(libs.compose.ui)
            implementation(libs.compose.components.resources)
            implementation(libs.compose.uiToolingPreview)
            implementation(libs.androidx.lifecycle.viewmodelCompose)
            implementation(libs.androidx.lifecycle.runtimeCompose)
            implementation(libs.kermit)
            implementation(libs.navigation3.ui)
            implementation(libs.lifecycle.viewmodel.navigation3)
            implementation(libs.kotlinx.serialization.json)
            implementation(libs.koin.core)
            implementation(libs.koin.compose)
            implementation(libs.koin.compose.viewmodel)
            // Queries als Flow beobachten
            implementation(libs.sqldelight.coroutines)
            // Datum/Uhrzeit formatieren (Zeitzone, Datumsformat)
            implementation(libs.kotlinx.datetime)
            // Einstellungen als Schlüssel-Wert-Paare
            implementation(libs.datastore.preferences)
            // HTTP-Client, JSON-Umwandlung, Logging der Requests
            implementation(libs.ktor.client.core)
            implementation(libs.ktor.client.content.negotiation)
            implementation(libs.ktor.serialization.kotlinx.json)
            implementation(libs.ktor.client.logging)
            // Bilder aus dem Netz laden; Download über Ktor (nutzt dieselbe Engine)
            implementation(libs.coil.compose)
            implementation(libs.coil.network.ktor3)
        }
        commonTest.dependencies {
            implementation(libs.kotlin.test)
            // runTest, TestDispatcher, Dispatchers.setMain
            implementation(libs.kotlinx.coroutinesTest)
        }
    }
}

dependencies {
    androidRuntimeClasspath(libs.compose.uiTooling)
}

sqldelight {
    databases {
        create("NotesDatabase") {
            packageName.set("de.dhbw.heidenheim.schuetz.notes.db")
        }
    }
}