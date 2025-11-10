package com.dinoyee.weatherforecast.buildlogic;

import com.android.build.api.dsl.CommonExtension;
import org.gradle.api.Plugin;
import org.gradle.api.Project;

public final class AndroidComposeConventionPlugin implements Plugin<Project> {
    @Override
    public void apply(Project target) {
        Object extension = target.getExtensions().findByName("android");
        if (extension instanceof CommonExtension<?, ?, ?, ?, ?, ?> commonExtension) {
            commonExtension.getBuildFeatures().setCompose(true);
        }
    }
}
