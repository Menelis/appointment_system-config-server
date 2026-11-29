# Appointment System Config Server

Centralized configuration server for the **Appointment System** microservices ecosystem, built with Spring Boot and Spring Cloud Config Server. It serves externalized application properties from a Git backend while allowing individual client services to specify their own Git label (`SPRING_CLOUD_CONFIG_LABEL`).

## Tech Stack & Dependencies

* **Java:** 25
* **Spring Boot:** 4.1.2
* **Spring Cloud:** 2025.1.4 (`spring-cloud-config-server`)
* **Observability:** Spring Boot Actuator (`health`, `info`, `probes` with liveness & readiness states)
* **Build & Code Quality:**
    * Maven (`spring-boot-maven-plugin`)
    * Checkstyle (`maven-checkstyle-plugin` 3.6.0 with `custom_check_style.xml` and `za.co:code-format:1.0.0`)
    * Spotless (`spotless-maven-plugin` 3.10.4 with Palantir Java Format 2.102.0 and POM sorting)

---

## Configuration Overview

* **Server Port:** `8888`
* **Git Search Paths:**
    * `{application}`
    * `services/{application}`
* **Actuator Endpoints Exposed:** `/actuator/info`, `/actuator/health`, `/actuator/health/liveness`, `/actuator/health/readiness`

---

## Prerequisites

* JDK 25+
* Maven 3.9+ (or Maven Wrapper)
* Access to the configuration repository (`https://github.com/Menelis/appointment_system-config.git`)

---

## Environment Variables

Before starting the server, configure the following required environment variables (each client service supplies its own label):

| Variable | Required | Example Value | Description |
| :--- | :---: | :--- | :--- |
| `SPRING_PROFILES_ACTIVE` | Yes | `default` | Active Spring profile(s) for the config server. |
| `SPRING_CLOUD_CONFIG_SERVER_GIT_URI` | Yes | `https://github.com/Menelis/appointment_system-config.git` | Git repository URI containing service configurations. |

---

## Running the Application

### Windows
```shell
SET SPRING_PROFILES_ACTIVE=default
SET SPRING_CLOUD_CONFIG_SERVER_GIT_URI=https://github.com/Menelis/appointment_system-config.git
```

### Linux / macOS
```shell
export SPRING_PROFILES_ACTIVE=default
export SPRING_CLOUD_CONFIG_SERVER_GIT_URI=https://github.com/Menelis/appointment_system-config.git
```
mvn spring-boot:run