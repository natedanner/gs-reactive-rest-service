plugins {
  id("org.springframework.boot") version "4.0.1"
  id("io.spring.dependency-management") version "1.1.7"
  kotlin("jvm") version "2.2.21"
  kotlin("plugin.spring") version "2.2.21"
}

group = "com.example"
version = "0.0.1-SNAPSHOT"

java {
  toolchain {
    languageVersion = JavaLanguageVersion.of(17)
  }
}

repositories {
  mavenCentral()
}
configurations.all {
    resolutionStrategy.eachDependency { details ->
      if (details.requested.group == "io.netty" && details.requested.name == "netty-codec-http3") {
        details.useVersion("4.2.13.Final")
        details.because("CVE-2026-42582")
      } else if (details.requested.group == "io.netty" && details.requested.name == "netty-codec-dns") {
        details.useVersion("4.2.13.Final")
        details.because("CVE-2026-42579")
      } else if (details.requested.group == "io.netty" && details.requested.name == "netty-handler-proxy") {
        details.useVersion("4.2.13.Final")
        details.because("CVE-2026-42578")
      } else if (details.requested.group == "io.netty" && details.requested.name == "netty-codec-http") {
        details.useVersion("4.2.13.Final")
        details.because("CVE-2026-33870, CVE-2026-42584, CVE-2026-42587, CVE-2026-41417, CVE-2026-42580, CVE-2026-42581, CVE-2026-42585")
      } else if (details.requested.group == "io.netty" && details.requested.name == "netty-transport-native-epoll") {
        details.useVersion("4.2.13.Final")
        details.because("CVE-2026-42577")
      } else if (details.requested.group == "io.netty" && details.requested.name == "netty-codec-compression") {
        details.useVersion("4.2.13.Final")
        details.because("CVE-2026-42583")
      } else if (details.requested.group == "io.netty" && details.requested.name == "netty-codec-http2") {
        details.useVersion("4.2.13.Final")
        details.because("CVE-2026-33871, CVE-2026-42587")
      } else if (details.requested.group == "org.springframework.boot" && details.requested.name == "spring-boot") {
        details.useVersion("4.0.6")
        details.because("CVE-2026-40976, CVE-2026-40973")
      } else if (details.requested.group == "ch.qos.logback" && details.requested.name == "logback-core") {
        details.useVersion("1.5.25")
        details.because("CVE-2026-1225")
      } else if (details.requested.group == "tools.jackson.core" && details.requested.name == "jackson-core") {
        details.useVersion("3.1.1")
        details.because("CVE-2026-29062, GHSA-2m67-wjpj-xhg9, GHSA-72hv-8253-57qq")
      } else if (details.requested.group == "org.springframework" && details.requested.name == "spring-webflux") {
        details.useVersion("7.0.7")
        details.because("CVE-2026-22737, CVE-2026-22745, CVE-2026-22735, CVE-2026-22740, CVE-2026-22741")
      }
    }
}

dependencies {

  implementation("org.springframework.boot:spring-boot-starter-webflux")
  implementation("org.springframework.boot:spring-boot-starter-webclient")
  implementation("org.jetbrains.kotlin:kotlin-reflect")
  testImplementation("org.springframework.boot:spring-boot-starter-test")
  testImplementation("org.springframework.boot:spring-boot-starter-webflux-test")
  testImplementation("io.projectreactor:reactor-test")
}

kotlin {
  compilerOptions {
    freeCompilerArgs.addAll("-Xjsr305=strict", "-Xannotation-default-target=param-property")
  }
}

tasks.withType<Test> {
  useJUnitPlatform()
}
