# Tests de Performance — JMeter Java DSL

Módulo del proyecto **ValidadorAPIs** que integra pruebas de performance con
**JMeter** a través de [jmeter-java-dsl](https://github.com/abstracta/jmeter-java-dsl),
manteniendo el mismo enfoque de configuración Gradle y Java 17 que los módulos
API, Web y Desktop.

Todos los escenarios atacan la página principal de SauceDemo
(`https://www.saucedemo.com/`), descargan sus recursos estáticos embebidos
(JavaScript, CSS, iconos, etc.), excluyen fuentes externas de Google y validan
que la respuesta contenga `<title>Swag Labs</title>`.

> Nota: SauceDemo es una SPA cuyo login se resuelve en el navegador (sin un
> endpoint HTTP de autenticación). Por eso los tests de performance cubren la
> carga de la página y sus recursos; el flujo funcional de login y compra está
> cubierto por el módulo [`web/`](../web/README.md).

## Escenarios incluidos

| Escenario | Tag | Tarea Gradle | Estrategia por defecto |
| --- | --- | --- | --- |
| Smoke | `smoke` | `:performance:runPerformanceSmoke` | 1 usuario × 1 iteración |
| Carga con ramp-up | `load` | `:performance:runPerformanceLoad` | Ramp-up a 5 usuarios en 5 s, luego 5 iteraciones por usuario |
| Escalado progresivo | `stress` | `:performance:runPerformanceStress` | Etapas de 5 y 10 usuarios; cada etapa: ramp-up 2 s + hold 3 s |
| Throughput sostenido | `throughput` | `:performance:runPerformanceThroughput` | 5 iteraciones/s (RPS), ramp-up 3 s, hold 5 s, máximo 10 hilos |

Todos los escenarios:

- Verifican que haya al menos una muestra.
- Fallan si registran errores HTTP o de respuesta.
- Fallan si el percentil 95 supera `perf.maxP95Ms` (5000 ms por defecto).
- Imprimen muestras, errores, promedio, p95, p99, throughput y duración.

## Ejecución

```bash
# Windows: ejecutar todos los escenarios
gradlew.bat :performance:runPerformanceTests

# Linux / macOS
./gradlew :performance:runPerformanceTests
```

Ejecutar un escenario puntual:

```bash
# Windows
gradlew.bat :performance:runPerformanceSmoke
gradlew.bat :performance:runPerformanceLoad
gradlew.bat :performance:runPerformanceStress
gradlew.bat :performance:runPerformanceThroughput

# Linux / macOS
./gradlew :performance:runPerformanceSmoke
./gradlew :performance:runPerformanceLoad
./gradlew :performance:runPerformanceStress
./gradlew :performance:runPerformanceThroughput
```

## Parámetros configurables

Todas las propiedades se pasan con `-Dpropiedad=valor`.

### Comunes

| Propiedad | Valor por defecto | Descripción |
| --- | --- | --- |
| `saucedemo.url` | `https://www.saucedemo.com/` | URL objetivo |
| `perf.maxP95Ms` | `5000` | Umbral máximo del p95 en milisegundos |

### Smoke

| Propiedad | Valor por defecto | Descripción |
| --- | --- | --- |
| `perf.smoke.threads` | `1` | Usuarios concurrentes |
| `perf.smoke.iterations` | `1` | Iteraciones por usuario |

### Carga

| Propiedad | Valor por defecto | Descripción |
| --- | --- | --- |
| `perf.load.threads` | `5` | Usuarios concurrentes |
| `perf.load.iterations` | `5` | Iteraciones por usuario |
| `perf.load.rampUpSeconds` | `5` | Tiempo de ramp-up hasta la cantidad de usuarios |

> Compatibilidad: si no se definen `perf.load.threads` / `perf.load.iterations`,
> se aceptan `perf.threads` / `perf.iterations` como valores anteriores.

### Escalado progresivo (stress)

| Propiedad | Valor por defecto | Descripción |
| --- | --- | --- |
| `perf.stress.stepThreads` | `5` | Incremento de usuarios por etapa |
| `perf.stress.maxThreads` | `10` | Cantidad máxima de usuarios |
| `perf.stress.rampUpSeconds` | `2` | Tiempo de ramp-up de cada etapa |
| `perf.stress.holdSeconds` | `3` | Tiempo de sostenimiento de cada etapa |

Las etapas se generan automáticamente: por ejemplo, con `stepThreads=5` y
`maxThreads=20` se ejecutan etapas de 5, 10, 15 y 20 usuarios.

### Throughput (RPS)

| Propiedad | Valor por defecto | Descripción |
| --- | --- | --- |
| `perf.throughput.rps` | `5` | Iteraciones por segundo objetivo |
| `perf.throughput.rampUpSeconds` | `3` | Tiempo de ramp-up hasta el RPS objetivo |
| `perf.throughput.holdSeconds` | `5` | Tiempo sosteniendo el RPS objetivo |
| `perf.throughput.maxThreads` | `10` | Máximo de hilos que puede crear el generador |

## Ejemplos de escalado

```bash
# Carga: 20 usuarios, 10 iteraciones cada uno, ramp-up de 10 s y p95 máximo de 3 s
gradlew.bat :performance:runPerformanceLoad -Dperf.load.threads=20 -Dperf.load.iterations=10 -Dperf.load.rampUpSeconds=10 -Dperf.maxP95Ms=3000

# Stress: etapas de 5 en 5 hasta 25 usuarios, ramp-up 3 s y hold 4 s por etapa
gradlew.bat :performance:runPerformanceStress -Dperf.stress.stepThreads=5 -Dperf.stress.maxThreads=25 -Dperf.stress.rampUpSeconds=3 -Dperf.stress.holdSeconds=4

# Throughput: 10 iteraciones/s, ramp-up 5 s, hold 10 s, máximo 20 hilos
gradlew.bat :performance:runPerformanceThroughput -Dperf.throughput.rps=10 -Dperf.throughput.rampUpSeconds=5 -Dperf.throughput.holdSeconds=10 -Dperf.throughput.maxThreads=20

# Cambiar la URL objetivo
gradlew.bat :performance:runPerformanceSmoke -Dsaucedemo.url=https://www.saucedemo.com/
```

En Linux/macOS reemplazá `gradlew.bat` por `./gradlew`.

## Resultados

Cada escenario genera sus propias evidencias:

- Resultados JTL: `performance/build/jmeter-results/<escenario>/`
- Reporte HTML de JMeter: `performance/build/reports/jmeter/<escenario>/<fecha-hora-uuid>/index.html`
- Reporte estándar de Gradle: `performance/build/reports/tests/<tarea>/index.html`

La tarea `test` del módulo está deshabilitada por defecto porque las pruebas de
performance generan carga contra un sitio externo; se ejecutan explícitamente
con las tareas `:performance:runPerformance*`.
