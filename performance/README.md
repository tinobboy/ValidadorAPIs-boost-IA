# Tests de Performance — JMeter Java DSL

Módulo del proyecto **ValidadorAPIs** que integra pruebas de performance con
**JMeter** a través de [jmeter-java-dsl](https://github.com/abstracta/jmeter-java-dsl),
manteniendo el mismo enfoque de configuración Gradle y Java 17 que los módulos
API, Web y Desktop.

## Test incluido

`SauceDemoPerformanceTest` ejecuta un test de carga HTTP contra la página
principal de SauceDemo (`https://www.saucedemo.com/`):

- Simula varios usuarios concurrentes mediante un `threadGroup`.
- Descarga la página principal y sus recursos estáticos embebidos (JavaScript,
  CSS, iconos, etc.), excluyendo fuentes de terceros.
- Valida que la respuesta contenga el título `Swag Labs`.
- Registra errores, promedio, p95 y p99.
- Falla si hay errores HTTP/de respuesta o si el p95 supera el límite
  configurado (5 segundos por defecto).

> Nota: SauceDemo es una SPA cuyo login se resuelve en el navegador (sin un
> endpoint HTTP de autenticación). Por eso el test de performance cubre la carga
> de la página y sus recursos; el flujo funcional de login y compra está cubierto
> por el módulo [`web/`](../web/README.md).

## Ejecución

```bash
# Windows: ejecutar con valores por defecto (5 usuarios x 5 iteraciones)
gradlew.bat :performance:runPerformanceTests

# Linux / macOS
./gradlew :performance:runPerformanceTests
```

Parámetros configurables por propiedades del sistema:

```bash
# 10 usuarios concurrentes, 20 iteraciones cada uno, p95 maximo 3 segundos
gradlew.bat :performance:runPerformanceTests -Dperf.threads=10 -Dperf.iterations=20 -Dperf.maxP95Ms=3000

# Otro entorno o URL
gradlew.bat :performance:runPerformanceTests -Dsaucedemo.url=https://www.saucedemo.com/
```

## Resultados

Cada ejecución genera:

- Resultados JTL: `performance/build/jmeter-results/`
- Reporte HTML de JMeter: `performance/build/reports/jmeter/<fecha-hora-uuid>/index.html`
- Reporte estándar de Gradle: `performance/build/reports/tests/runPerformanceTests/index.html`

La tarea `test` del módulo está deshabilitada por defecto porque las pruebas de
performance generan carga contra un sitio externo; se ejecutan explícitamente
con `:performance:runPerformanceTests`.
