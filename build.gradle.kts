plugins {
    id("java")
    id("com.vanniktech.maven.publish") version "0.37.0"
}

var group = "dev.syntheziser"
var version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(platform("org.junit:junit-bom:6.0.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

tasks.test {
    useJUnitPlatform()
}

mavenPublishing {
    publishToMavenCentral()

    coordinates("dev.syntheziser", "simpleftc", version)
    pom {
        name.set("Simple FTC")
        description.set("A modern data-driven FTC library")
        inceptionYear.set("2026")
        url.set("https://github.com/a-personlol3421/simpleftc")

        licenses {
            license {
                name.set("GNU General Public License v3.0")
                url.set("https://www.gnu.org/licenses/gpl-3.0.en.html")
                distribution.set("repo")
            }
        }
    }

    signAllPublications()
}