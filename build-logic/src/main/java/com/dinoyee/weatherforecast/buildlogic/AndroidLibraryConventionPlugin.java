package com.dinoyee.weatherforecast.buildlogic;

import com.android.build.api.dsl.LibraryExtension;
import org.gradle.api.Plugin;
import org.gradle.api.Project;

public final class AndroidLibraryConventionPlugin implements Plugin<Project> {
    @Override
    public void apply(Project target) {
        target.getPluginManager().apply("com.android.library");
        target.getPluginManager().apply("org.jetbrains.kotlin.android");

        target.getExtensions().configure(LibraryExtension.class, extension -> {
            extension.setCompileSdk(AndroidConfig.COMPILE_SDK);
            extension.getDefaultConfig().setMinSdk(AndroidConfig.MIN_SDK);
            extension.getCompileOptions().setSourceCompatibility(AndroidConfig.JAVA_VERSION);
            extension.getCompileOptions().setTargetCompatibility(AndroidConfig.JAVA_VERSION);
        });

        KotlinAndroidConvention.configure(target);
    }
}
