plugins {
  `java-library`
}

repositories {
  mavenCentral()
}

dependencies {
  implementation("de.gesellix:docker-client:2.0.202612052351")
  runtimeOnly("org.slf4j:slf4j-simple:2.0.20")
  testImplementation("org.junit.jupiter:junit-jupiter:6.1.3")
}

tasks.named<Test>("test") {
  useJUnitPlatform()
}
