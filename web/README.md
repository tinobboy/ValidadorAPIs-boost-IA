# Tests Web — Cucumber + Playwright con Java

Módulo del proyecto **ValidadorAPIs** que integra los tests E2E del proyecto
**ValidadorWeb** (originalmente en TypeScript) como escenarios **Cucumber**
con **Gherkin en español**, ejecutados con **Playwright Java** y **JUnit 5**.

## Casos de prueba

Feature: `src/test/resources/features/Carrito.feature`

| Escenario | Tags | Validaciones |
| --- | --- | --- |
| Agregar 1 producto y hacer checkout | `@web @smoke @carrito` | Flujo base completo |
| Agregar 2 productos y validar el carrito | `@web @carrito @dos-productos` | Badge = 2, cantidad, nombres y precios |
| Agregar 3 productos y validar el carrito | `@web @carrito @tres-productos` | Badge = 3, cantidad, nombres y precios |
| Checkout con 2 productos | `@web @checkout @dos-productos` | Carrito + resumen + subtotal + compra exitosa |
| Checkout con 3 productos | `@web @checkout @tres-productos` | Carrito + resumen + subtotal + compra exitosa |

Los productos se definen en `data/ProductoSauceDemo`:

- `Sauce Labs Backpack` — $29.99
- `Sauce Labs Bike Light` — $9.99
- `Sauce Labs Bolt T-Shirt` — $15.99

## Estructura

```
web/
├─ build.gradle
├─ README.md
└─ src/test/
   ├─ java/com/lucas/barabas/web/
   │  ├─ data/
   │  │  └─ ProductoSauceDemo.java      # Productos y precios esperados
   │  ├─ pages/                         # Page Objects
   │  │  ├─ LoginPage.java
   │  │  ├─ InventoryPage.java
   │  │  ├─ ProductsPage.java
   │  │  ├─ CartPage.java
   │  │  └─ CheckoutPage.java
   │  ├─ runner/
   │  │  └─ RunWebCucumberTest.java     # Runner @Suite de Cucumber
   │  ├─ steps/                         # Step definitions y hooks
   │  │  ├─ WebHooks.java
   │  │  ├─ WebScenarioContext.java
   │  │  ├─ LoginSteps.java
   │  │  ├─ ProductSteps.java
   │  │  └─ CheckoutSteps.java
   │  └─ utils/
   │     ├─ Assertions.java
   │     ├─ Waits.java
   │     ├─ DatosLogin.java
   │     ├─ PlaywrightManager.java
   │     └─ ProductosAssertions.java
   └─ resources/
      ├─ features/
      │  └─ Carrito.feature            # Escenarios Gherkin en español
      └─ JsonDatos/
         └─ datoLogin.json             # Credenciales de prueba
```

## Requisitos

- JDK 17 (el proyecto ya lo requiere).
- No hace falta Node.js: Playwright descarga sus propios navegadores.

## Instalación de navegadores

La primera vez hay que descargar el navegador que usa Playwright:

```bash
# Windows
gradlew.bat :web:installPlaywrightBrowsers

# Linux / macOS
./gradlew :web:installPlaywrightBrowsers
```

En Linux, si faltan dependencias del sistema:

```bash
./gradlew :web:installPlaywrightDeps
```

## Ejecución

```bash
# Windows: todos los escenarios web
gradlew.bat :web:runWebTests

# Linux / macOS
./gradlew :web:runWebTests
```

Filtrar por tag de Cucumber:

```bash
# Solo escenarios de 2 productos
gradlew.bat :web:runWebTests -Dcucumber.filter.tags="@dos-productos"

# Solo checkout
gradlew.bat :web:runWebTests -Dcucumber.filter.tags="@checkout"

# Combinar tags
gradlew.bat :web:runWebTests -Dcucumber.filter.tags="@checkout and not @tres-productos"
```

Por defecto corre en modo headless (sin interfaz). Para ver el navegador:

```bash
gradlew.bat :web:runWebTests -Dplaywright.headless=false
```

## Reportes

Cada ejecución genera:

- `web/build/reports/cucumber/web-report.html`
- `web/build/reports/cucumber/web-report.json`

También queda el reporte estándar de Gradle en
`web/build/reports/tests/runWebTests/index.html`.

## Decisiones de implementación

- `RunWebCucumberTest` usa el engine de Cucumber para JUnit Platform.
- `WebHooks` inicia Playwright una sola vez y abre un contexto aislado por
  escenario; al finalizar cierra todo.
- `WebScenarioContext` se inyecta con PicoContainer y guarda la página actual
  y los productos agregados para que los steps compartan estado.
- `ProductoSauceDemo` centraliza nombres y precios esperados, evitando strings
  duplicados en los tests.
- `ProductosAssertions` valida cantidad, nombres y precios tanto en el carrito
  como en el resumen del checkout.
- El `sleep` fijo de 6 segundos del proyecto original se reemplazó por la
  aserción de URL del inventario, que espera automáticamente la navegación.
- Las credenciales se leen de `datoLogin.json` (en el proyecto TypeScript el
  archivo existía pero el test usaba valores hardcodeados).
