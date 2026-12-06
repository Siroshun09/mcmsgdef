plugins {
    alias(libs.plugins.javaLib)
}

repositories {
    mavenCentral()
}

jdk { release = 21 }
tests { junit(libs.junit.bom) }

publication {
    description = "A library to define and load messages for Adventure's translation system."
    github("Siroshun09/mcmsgdef")
    apache2()
    developer("Siroshun09")
}

dependencies {
    compileOnlyApi(libs.annotations)
    compileOnlyApi(libs.adventure)
    compileOnlyApi(libs.adventure.text.minimessage)

    testImplementation(libs.adventure)
    testImplementation(libs.adventure.text.minimessage)
}
