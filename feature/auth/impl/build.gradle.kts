plugins {
    alias(libs.plugins.mino.android.feature.impl)
}

android {
    namespace = "team.mino.feature.auth"
}

dependencies {
    implementation(project(":feature:auth:api"))
    implementation(project(":feature:sample:api"))

    implementation(libs.kakao.sdk.user)
}
