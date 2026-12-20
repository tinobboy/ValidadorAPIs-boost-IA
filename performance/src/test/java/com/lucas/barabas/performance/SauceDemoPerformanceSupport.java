package com.lucas.barabas.performance;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static us.abstracta.jmeter.javadsl.JmeterDsl.htmlReporter;
import static us.abstracta.jmeter.javadsl.JmeterDsl.httpDefaults;
import static us.abstracta.jmeter.javadsl.JmeterDsl.httpSampler;
import static us.abstracta.jmeter.javadsl.JmeterDsl.jtlWriter;
import static us.abstracta.jmeter.javadsl.JmeterDsl.responseAssertion;
import static us.abstracta.jmeter.javadsl.JmeterDsl.testPlan;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.Locale;
import us.abstracta.jmeter.javadsl.core.TestPlanStats;
import us.abstracta.jmeter.javadsl.core.threadgroups.DslThreadGroup;
import us.abstracta.jmeter.javadsl.http.DslHttpSampler;

/**
 * Elementos compartidos por los escenarios de performance de SauceDemo.
 */
final class SauceDemoPerformanceSupport {

    static final String PAGE_LABEL = "SauceDemo - Pagina principal";

    private SauceDemoPerformanceSupport() {
    }

    static DslHttpSampler paginaPrincipal() {
        return httpSampler(PAGE_LABEL, PerformanceConfig.baseUrl())
                .downloadEmbeddedResourcesNotMatching(
                        "https://fonts\\.(googleapis|gstatic)\\.com/.*")
                .children(
                        responseAssertion()
                                .containsSubstrings("<title>Swag Labs</title>")
                );
    }

    static TestPlanStats ejecutar(String escenario, DslThreadGroup grupo) throws IOException {
        Path resultados = Path.of("build", "jmeter-results", escenario);
        Path reportes = Path.of("build", "reports", "jmeter", escenario);
        Files.createDirectories(resultados);
        Files.createDirectories(reportes);

        return testPlan(
                httpDefaults()
                        .connectionTimeout(Duration.ofSeconds(10))
                        .responseTimeout(Duration.ofSeconds(30)),
                grupo,
                jtlWriter(resultados.toString()),
                htmlReporter(reportes.toString())
        ).run();
    }

    static void validar(String escenario, TestPlanStats stats) {
        Duration maxP95 = PerformanceConfig.maxP95();
        long muestras = stats.overall().samplesCount();
        long errores = stats.overall().errorsCount();
        long promedioMs = stats.overall().sampleTime().mean().toMillis();
        long p95Ms = stats.overall().sampleTime().perc95().toMillis();
        long p99Ms = stats.overall().sampleTime().perc99().toMillis();
        double throughput = stats.overall().samples().perSecond();

        System.out.printf(Locale.ROOT,
                "%s -> muestras: %d, errores: %d, promedio: %d ms, p95: %d ms, "
                        + "p99: %d ms, throughput: %.2f req/s, duracion: %d s%n",
                escenario, muestras, errores, promedioMs, p95Ms, p99Ms,
                throughput, stats.duration().toSeconds());

        assertTrue(muestras > 0, escenario + " debe registrar al menos una muestra");
        assertEquals(0, errores,
                escenario + " no debe registrar errores HTTP ni de respuesta");
        assertTrue(stats.overall().sampleTime().perc95().compareTo(maxP95) <= 0,
                escenario + ": el percentil 95 (" + p95Ms
                        + " ms) supera el limite configurado de " + maxP95.toMillis() + " ms");
    }
}
