plugins {
    id("java-ext")
}


dependencies {
    implementation(libs.jackson.databind)

    implementation(libs.logback)
    testImplementation(platform(libs.junit.bom))
    testImplementation(libs.junit.jupiter)
    testRuntimeOnly(libs.junit.launcher)

    testImplementation(libs.mockito.core)
    testImplementation(libs.mockito.junit)
}

tasks.test {
    useJUnitPlatform()
}
