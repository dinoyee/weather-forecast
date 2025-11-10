plugins {
    `java-gradle-plugin`
}

group = "com.dinoyee.weatherforecast.buildlogic"

dependencies {
    compileOnly("com.android.tools.build:gradle:8.13.0")
    compileOnly("org.jetbrains.kotlin:kotlin-gradle-plugin:2.0.21")
}

gradlePlugin {
    plugins {
        register("weatherAndroidApplication") {
            id = "weatherforecast.android.application"
            implementationClass = "com.dinoyee.weatherforecast.buildlogic.AndroidApplicationConventionPlugin"
        }
        register("weatherAndroidLibrary") {
            id = "weatherforecast.android.library"
            implementationClass = "com.dinoyee.weatherforecast.buildlogic.AndroidLibraryConventionPlugin"
        }
        register("weatherAndroidCompose") {
            id = "weatherforecast.android.compose"
            implementationClass = "com.dinoyee.weatherforecast.buildlogic.AndroidComposeConventionPlugin"
        }
    }
}
