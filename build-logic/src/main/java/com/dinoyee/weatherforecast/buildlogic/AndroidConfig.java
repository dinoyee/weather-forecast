package com.dinoyee.weatherforecast.buildlogic;

import org.gradle.api.JavaVersion;
import org.jetbrains.kotlin.gradle.dsl.JvmTarget;

final class AndroidConfig {
    static final int COMPILE_SDK = 36;
    static final int MIN_SDK = 26;
    static final int TARGET_SDK = 36;
    static final JavaVersion JAVA_VERSION = JavaVersion.VERSION_11;
    static final JvmTarget JVM_TARGET = JvmTarget.JVM_11;

    private AndroidConfig() {}
}
