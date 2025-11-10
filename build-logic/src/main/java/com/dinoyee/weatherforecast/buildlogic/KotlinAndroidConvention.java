package com.dinoyee.weatherforecast.buildlogic;

import org.gradle.api.Project;
import org.jetbrains.kotlin.gradle.dsl.KotlinAndroidProjectExtension;

final class KotlinAndroidConvention {
    private KotlinAndroidConvention() {}

    static void configure(Project project) {
        project.getExtensions().configure(KotlinAndroidProjectExtension.class, extension ->
            extension.getCompilerOptions().getJvmTarget().set(AndroidConfig.JVM_TARGET)
        );
    }
}
