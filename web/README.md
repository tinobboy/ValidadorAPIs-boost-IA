# Tests Web — Playwright con Java

Módulo del proyecto **ValidadorAPIs** que integra los tests E2E del proyecto
**ValidadorWeb** (originalmente en TypeScript) reescritos en **Java** con
**Playwright** y **JUnit 5**.

## Casos de prueba

| Suite | Caso | Validaciones |
| --- | --- | --- |
| `SauceDemoWebTest` | Agregar 1 producto y hacer checkout | Flujo base completo |
| `SauceDemoProductsTest` | Agregar 2 productos y validar el carrito | Badge = 2, cantidad, nombres y precios |
| `SauceDemoProductsTest` | Agregar 3 productos y validar el carrito | Badge = 3, cantidad, nombres y precios |
| `SauceDemoProductsTest` | Checkout con 2 productos | Carrito + resumen + subtotal + compra exitosa |
| `SauceDemoProductsTest` | Checkout con 3 productos | Carrito + resumen + subtotal + compra exitosa |

Los productos utilizados se definen en `data/ProductoSauceDemo`:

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
   │  ├─ tests/
   │  │  ├─ BaseWebTest.java            # Ciclo de vida y login compartido
   │  │  ├─ SauceDemoWebTest.java       # Flujo base con 1 producto
   │  │  └─ SauceDemoProductsTest.java  # Suite de 2 y 3 productos
   │  └─ utils/
   │     ├─ Assertions.java
   │     ├─ Waits.java
   │     ├─ DatosLogin.java
   │     └─ ProductosAssertions.java    # Validación de nombres y precios
   └─ resources/JsonDatos/
      └─ datoLogin.json                 # Credenciales de prueba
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
# Windows: toda la suite web
gradlew.bat :web:runWebTests

# Linux / macOS
./gradlew :web:runWebTests
```

Solo los casos de 2 y 3 productos:

```bash
gradlew.bat :web:runWebTests --tests com.lucas.barabas.web.tests.SauceDemoProductsTest
```

Un caso puntual:

```bash
gradlew.bat :web:runWebTests --tests "com.lucas.barabas.web.tests.SauceDemoProductsTest.checkoutConTresProductos"
```

Por defecto corre en modo headless (sin interfaz). Para ver el navegador:

```bash
gradlew.bat :web:runWebTests -Dplaywright.headless=false
```

El test se ejecuta de forma aislada: la tarea `build` / `test` del proyecto
principal no lo corre, para no exigir los navegadores en cada compilación.

## Decisiones de implementación

- `BaseWebTest` centraliza el ciclo de vida de Playwright y el login para que
  cada suite solo describa su caso de negocio.
- `ProductoSauceDemo` centraliza nombres y precios esperados, evitando strings
  duplicados en los tests.
- `ProductosAssertions` valida cantidad, nombres y precios tanto en el carrito
  como en el resumen del checkout.
- El `sleep` fijo de 6 segundos del proyecto original se reemplazó por la
  aserción de URL del inventario, que espera automáticamente la navegación.
- Las credenciales se leen de `datoLogin.json` (en el proyecto TypeScript el
  archivo existía pero el test usaba valores hardcodeados).
