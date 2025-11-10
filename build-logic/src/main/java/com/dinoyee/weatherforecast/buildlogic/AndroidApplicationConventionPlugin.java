package com.dinoyee.weatherforecast.buildlogic;

import com.android.build.api.dsl.ApplicationExtension;
import org.gradle.api.Plugin;
import org.gradle.api.Project;

public final class AndroidApplicationConventionPlugin implements Plugin<Project> {
    @Override
    public void apply(Project target) {
        target.getPluginManager().apply("com.android.application");
        target.getPluginManager().apply("org.jetbrains.kotlin.android");

        target.getExtensions().configure(ApplicationExtension.class, extension -> {
            extension.setCompileSdk(AndroidConfig.COMPILE_SDK);
            extension.getDefaultConfig().setMinSdk(AndroidConfig.MIN_SDK);
            extension.getDefaultConfig().setTargetSdk(AndroidConfig.TARGET_SDK);
            extension.getCompileOptions().setSourceCompatibility(AndroidConfig.JAVA_VERSION);
            extension.getCompileOptions().setTargetCompatibility(AndroidConfig.JAVA_VERSION);
        });

        KotlinAndroidConvention.configure(target);
    }
}
