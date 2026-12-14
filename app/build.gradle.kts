import java.util.Base64

plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}
android {
    namespace = "com.moaz.evorii"
    compileSdk = 34
    defaultConfig {
        applicationId = "com.moaz.evorii"
        minSdk = 24
        targetSdk = 34
        versionCode = 5
        versionName = "0.1.4"
    }
    buildTypes { release { isMinifyEnabled = false } }
    compileOptions { sourceCompatibility = JavaVersion.VERSION_17; targetCompatibility = JavaVersion.VERSION_17 }
    kotlinOptions { jvmTarget = "17" }
    buildFeatures { compose = true }
    sourceSets {
        getByName("main") {
            // Launcher icon decoded at build time from Moaz's official symbol (base64 text asset,
            // because the GitHub connector pushes UTF-8 files only, not binary images).
            res.srcDir(layout.buildDirectory.dir("generated/evoriiIcon/res").get().asFile)
        }
    }
    composeOptions { kotlinCompilerExtensionVersion = "1.5.14" }
}
dependencies {
    implementation(platform("androidx.compose:compose-bom:2024.06.00"))
    implementation("androidx.activity:activity-compose:1.9.0")
    implementation("androidx.compose.material3:material3")
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.ui:ui-tooling-preview")
    implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.8.2")
    implementation("androidx.lifecycle:lifecycle-runtime-compose:2.8.2")
    debugImplementation("androidx.compose.ui:ui-tooling")
    testImplementation("junit:junit:4.13.2")
}

val generateLauncherIcon by tasks.registering {
    val symbolAsset = layout.projectDirectory.file("src/main/assets/evorii_symbol.b64")
    val iconFile = layout.buildDirectory.file("generated/evoriiIcon/res/drawable-nodpi/ic_launcher_symbol.jpg")
    inputs.file(symbolAsset)
    outputs.file(iconFile)
    doLast {
        val encoded = symbolAsset.asFile.readText().filterNot { it.isWhitespace() }
        val out = iconFile.get().asFile
        out.parentFile.mkdirs()
        out.writeBytes(Base64.getDecoder().decode(encoded))
    }
}
tasks.named("preBuild") { dependsOn(generateLauncherIcon) }
// Resource merging reads the generated icon dir, so declare the dependency
// explicitly (Gradle implicit-dependency validation otherwise fails the build).
tasks.configureEach {
    if ((name.startsWith("merge") && name.endsWith("Resources")) ||
        name.startsWith("process") && name.endsWith("Resources") ||
        name.startsWith("package")
    ) {
        dependsOn(generateLauncherIcon)
    }
}
