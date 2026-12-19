# Tests Desktop — Cucumber + SikuliX con Java

Módulo del proyecto **ValidadorAPIs** que integra la automatización visual de
escritorio con **SikuliX**, **Cucumber** y **JUnit 5**, manteniendo el mismo
enfoque BDD en español que los módulos de API y Web.

## Estado actual

**Etapa 1 — Módulo y configuración de Gradle.**

El módulo `desktop/` ya está registrado en `settings.gradle` y configura:

- Java 17.
- Maven Central.
- SikuliX `2.0.5` (`com.sikulix:sikulixapi`).
- JUnit Jupiter `5.7.0`.
- Cucumber `7.11.1` (`cucumber-java`).
- Allure `2.17.2` (`allure-junit5`).

La tarea `test` queda deshabilitada por defecto porque los tests de escritorio
requieren una sesión gráfica y la aplicación objetivo abierta.

## Próximas etapas

1. ~~Crear el módulo `desktop/` y configurar Gradle.~~ ✅
2. Integrar SikuliX con Java 17.
3. Implementar el Smoke Test de SauceDemo con Cucumber y JUnit.
4. Integrar evidencias y reportes Allure.

## Estructura prevista

```
desktop/
├─ build.gradle
├─ README.md
└─ src/test/
   ├─ java/com/lucas/barabas/desktop/
   │  ├─ data/        # Datos de prueba de SauceDemo
   │  ├─ runner/      # Runner de Cucumber para JUnit Platform
   │  ├─ steps/       # Step definitions y hooks
   │  └─ utils/       # Configuración y helpers de SikuliX
   └─ resources/
      ├─ features/    # Escenarios Gherkin en español
      └─ imagenes/    # Patrones visuales (.png) usados por SikuliX
```

## Requisitos

- JDK 17 (el proyecto ya lo requiere).
- Sesión gráfica disponible (los tests visuales no corren en modo headless).
- La aplicación de escritorio a automatizar abierta o iniciada por el propio
  framework.
- Patrones visuales (`.png`) capturados en la resolución y escala esperadas.

## Verificación de la configuración

```bash
# Windows
gradlew.bat :desktop:dependencies --configuration testRuntimeClasspath
gradlew.bat :desktop:build

# Linux / macOS
./gradlew :desktop:dependencies --configuration testRuntimeClasspath
./gradlew :desktop:build
```

En Linux/macOS reemplazá `gradlew.bat` por `./gradlew`.
