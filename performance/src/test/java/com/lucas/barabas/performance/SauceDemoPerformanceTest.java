package com.lucas.barabas.performance;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static us.abstracta.jmeter.javadsl.JmeterDsl.httpDefaults;
import static us.abstracta.jmeter.javadsl.JmeterDsl.htmlReporter;
import static us.abstracta.jmeter.javadsl.JmeterDsl.httpSampler;
import static us.abstracta.jmeter.javadsl.JmeterDsl.jtlWriter;
import static us.abstracta.jmeter.javadsl.JmeterDsl.responseAssertion;
import static us.abstracta.jmeter.javadsl.JmeterDsl.testPlan;
import static us.abstracta.jmeter.javadsl.JmeterDsl.threadGroup;

import java.io.IOException;
import java.time.Duration;
import org.junit.jupiter.api.Test;
import us.abstracta.jmeter.javadsl.core.TestPlanStats;

/**
 * Test de performance HTTP de SauceDemo usando JMeter Java DSL.
 *
 * Simula la carga inicial de la pagina principal y la descarga de sus recursos
 * estaticos (JavaScript, CSS, iconos, etc.) desde varios usuarios concurrentes.
 */
public class SauceDemoPerformanceTest {

    private static final String BASE_URL = System.getProperty(
            "saucedemo.url", "https://www.saucedemo.com/");
    private static final int THREADS = Integer.parseInt(
            System.getProperty("perf.threads", "5"));
    private static final int ITERATIONS = Integer.parseInt(
            System.getProperty("perf.iterations", "5"));
    private static final Duration MAX_P95 = Duration.ofMillis(Long.parseLong(
            System.getProperty("perf.maxP95Ms", "5000")));

    @Test
    public void cargaInicialDeSauceDemo() throws IOException {
        TestPlanStats stats = testPlan(
                httpDefaults()
                        .connectionTimeout(Duration.ofSeconds(10))
                        .responseTimeout(Duration.ofSeconds(30)),
                threadGroup("Usuarios SauceDemo", THREADS, ITERATIONS,
                        httpSampler("SauceDemo - Pagina principal", BASE_URL)
                                .downloadEmbeddedResourcesNotMatching(
                                        "https://fonts\\.(googleapis|gstatic)\\.com/.*")
                                .children(
                                        responseAssertion()
                                                .containsSubstrings("<title>Swag Labs</title>")
                                )
                ),
                jtlWriter("build/jmeter-results"),
                htmlReporter("build/reports/jmeter")
        ).run();

        System.out.printf(
                "SauceDemo performance -> muestras: %d, errores: %d, promedio: %d ms, p95: %d ms, p99: %d ms%n",
                stats.overall().samplesCount(),
                stats.overall().errorsCount(),
                stats.overall().sampleTime().mean().toMillis(),
                stats.overall().sampleTime().perc95().toMillis(),
                stats.overall().sampleTime().perc99().toMillis());

        assertEquals(0, stats.overall().errorsCount(),
                "El test de performance no debe registrar errores HTTP ni de respuesta");
        assertTrue(stats.overall().sampleTime().perc95().compareTo(MAX_P95) <= 0,
                "El percentil 95 (" + stats.overall().sampleTime().perc95().toMillis()
                        + " ms) supera el limite configurado de " + MAX_P95.toMillis() + " ms");
    }
}
