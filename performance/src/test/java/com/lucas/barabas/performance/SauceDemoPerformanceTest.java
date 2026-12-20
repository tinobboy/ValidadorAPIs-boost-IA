package com.lucas.barabas.performance;

import static us.abstracta.jmeter.javadsl.JmeterDsl.rpsThreadGroup;
import static us.abstracta.jmeter.javadsl.JmeterDsl.threadGroup;

import java.io.IOException;
import java.time.Duration;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import us.abstracta.jmeter.javadsl.core.TestPlanStats;
import us.abstracta.jmeter.javadsl.core.threadgroups.DslDefaultThreadGroup;
import us.abstracta.jmeter.javadsl.core.threadgroups.RpsThreadGroup;

/**
 * Escenarios de performance HTTP de SauceDemo usando JMeter Java DSL.
 *
 * Cada escenario simula la carga inicial de la pagina principal y la descarga
 * de sus recursos estaticos, con una estrategia de carga diferente y
 * parametrizable mediante propiedades del sistema.
 */
public class SauceDemoPerformanceTest {

    @Tag("smoke")
    @Test
    public void smokeCargaInicialDeSauceDemo() throws IOException {
        DslDefaultThreadGroup grupo = threadGroup(
                "Smoke SauceDemo",
                PerformanceConfig.smokeThreads(),
                PerformanceConfig.smokeIterations(),
                SauceDemoPerformanceSupport.paginaPrincipal());

        TestPlanStats stats = SauceDemoPerformanceSupport.ejecutar("smoke", grupo);
        SauceDemoPerformanceSupport.validar("Smoke", stats);
    }

    @Tag("load")
    @Test
    public void cargaInicialDeSauceDemo() throws IOException {
        DslDefaultThreadGroup grupo = threadGroup("Carga escalable SauceDemo")
                .rampTo(
                        PerformanceConfig.loadThreads(),
                        Duration.ofSeconds(PerformanceConfig.loadRampUpSeconds()))
                .holdIterating(PerformanceConfig.loadIterations())
                .children(SauceDemoPerformanceSupport.paginaPrincipal());

        TestPlanStats stats = SauceDemoPerformanceSupport.ejecutar("load", grupo);
        SauceDemoPerformanceSupport.validar("Carga", stats);
    }

    @Tag("stress")
    @Test
    public void rampUpEscalableDeSauceDemo() throws IOException {
        DslDefaultThreadGroup grupo = threadGroup("Ramp-up escalable SauceDemo");
        for (int nivel : PerformanceConfig.stressLevels()) {
            grupo.rampToAndHold(
                    nivel,
                    Duration.ofSeconds(PerformanceConfig.stressRampUpSeconds()),
                    Duration.ofSeconds(PerformanceConfig.stressHoldSeconds()));
        }
        grupo.children(SauceDemoPerformanceSupport.paginaPrincipal());

        TestPlanStats stats = SauceDemoPerformanceSupport.ejecutar("stress", grupo);
        SauceDemoPerformanceSupport.validar("Ramp-up", stats);
    }

    @Tag("throughput")
    @Test
    public void throughputSostenidoDeSauceDemo() throws IOException {
        RpsThreadGroup grupo = rpsThreadGroup("Throughput SauceDemo")
                .maxThreads(PerformanceConfig.throughputMaxThreads())
                .counting(RpsThreadGroup.EventType.ITERATIONS)
                .rampToAndHold(
                        PerformanceConfig.throughputRps(),
                        Duration.ofSeconds(PerformanceConfig.throughputRampUpSeconds()),
                        Duration.ofSeconds(PerformanceConfig.throughputHoldSeconds()))
                .children(SauceDemoPerformanceSupport.paginaPrincipal());

        TestPlanStats stats = SauceDemoPerformanceSupport.ejecutar("throughput", grupo);
        SauceDemoPerformanceSupport.validar("Throughput", stats);
    }
}
