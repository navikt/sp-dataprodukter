plugins {
    alias(libs.plugins.sykepenger.deployable)
}

sykepengerDeployable {
    mainClass = "no.nav.helse.MainKt"
}

dependencies {
    implementation(libs.rapidsAndRivers)
    implementation(libs.flyway.database.postgresql)
    implementation(libs.kotliquery)
    implementation(libs.hikariCP)
    implementation(libs.postgresql)

    testImplementation(libs.tbdLibs.rapidsAndRiversTest)
    testImplementation(libs.tbdLibs.postgresTestdatabaser)
}
