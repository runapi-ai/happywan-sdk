plugins {
  `java-library`
  `maven-publish`
}

extra["runapiSlug"] = "happywan"

description = "RunAPI HappyWan Java SDK for HappyWan workflows."

java {
  withSourcesJar()
  withJavadocJar()
}

dependencies {
  api("ai.runapi:runapi-core:0.12.2")

  testImplementation(platform("org.junit:junit-bom:5.10.3"))
  testImplementation("org.junit.jupiter:junit-jupiter")
}

publishing {
  publications {
    create<MavenPublication>("mavenJava") {
      from(components["java"])
      artifactId = "runapi-happywan"
      pom {
        name = "RunAPI HappyWan Java SDK"
        description = "RunAPI HappyWan Java SDK for HappyWan workflows."
        url = "https://runapi.ai/models/happywan"
        licenses {
          license {
            name = "Apache License, Version 2.0"
            url = "https://www.apache.org/licenses/LICENSE-2.0"
          }
        }
        developers {
          developer {
            id = "runapi"
            name = "RunAPI"
            email = "contact@runapi.ai"
          }
        }
        scm {
          url = "https://github.com/runapi-ai/happywan-sdk"
          connection = "scm:git:https://github.com/runapi-ai/happywan-sdk.git"
          developerConnection = "scm:git:ssh://git@github.com/runapi-ai/happywan-sdk.git"
        }
      }
    }
  }
}
