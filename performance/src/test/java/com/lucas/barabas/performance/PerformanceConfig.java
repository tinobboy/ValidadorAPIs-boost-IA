package com.lucas.barabas.performance;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

/**
 * Configuracion centralizada de los escenarios de performance.
 *
 * Todos los valores pueden sobreescribirse con propiedades del sistema
 * (-Dpropiedad=valor) al ejecutar las tareas de Gradle.
 */
final class PerformanceConfig {

    private PerformanceConfig() {
    }

    static String baseUrl() {
        return stringProperty("saucedemo.url", "https://www.saucedemo.com/");
    }

    static Duration maxP95() {
        return Duration.ofMillis(longProperty("perf.maxP95Ms", 5000L));
    }

    static int smokeThreads() {
        return positiveIntProperty("perf.smoke.threads", 1);
    }

    static int smokeIterations() {
        return positiveIntProperty("perf.smoke.iterations", 1);
    }

    static int loadThreads() {
        return positiveIntWithFallback("perf.load.threads", "perf.threads", 5);
    }

    static int loadIterations() {
        return positiveIntWithFallback("perf.load.iterations", "perf.iterations", 5);
    }

    static int loadRampUpSeconds() {
        return nonNegativeIntProperty("perf.load.rampUpSeconds", 5);
    }

    static int stressStepThreads() {
        return positiveIntProperty("perf.stress.stepThreads", 5);
    }

    static int stressMaxThreads() {
        return positiveIntProperty("perf.stress.maxThreads", 10);
    }

    static int stressRampUpSeconds() {
        return positiveIntProperty("perf.stress.rampUpSeconds", 2);
    }

    static int stressHoldSeconds() {
        return positiveIntProperty("perf.stress.holdSeconds", 3);
    }

    static List<Integer> stressLevels() {
        int step = stressStepThreads();
        int max = Math.max(step, stressMaxThreads());
        List<Integer> levels = new ArrayList<>();
        for (int threads = step; threads < max; threads += step) {
            levels.add(threads);
        }
        levels.add(max);
        return levels;
    }

    static double throughputRps() {
        return positiveDoubleProperty("perf.throughput.rps", 5.0);
    }

    static int throughputRampUpSeconds() {
        return nonNegativeIntProperty("perf.throughput.rampUpSeconds", 3);
    }

    static int throughputHoldSeconds() {
        return positiveIntProperty("perf.throughput.holdSeconds", 5);
    }

    static int throughputMaxThreads() {
        return positiveIntProperty("perf.throughput.maxThreads", 10);
    }

    private static String stringProperty(String key, String defaultValue) {
        String value = System.getProperty(key);
        return value == null || value.isBlank() ? defaultValue : value.trim();
    }

    private static int positiveIntProperty(String key, int defaultValue) {
        int value = intProperty(key, defaultValue);
        if (value <= 0) {
            throw new IllegalArgumentException(
                    "La propiedad " + key + " debe ser mayor que cero. Valor recibido: " + value);
        }
        return value;
    }

    private static int nonNegativeIntProperty(String key, int defaultValue) {
        int value = intProperty(key, defaultValue);
        if (value < 0) {
            throw new IllegalArgumentException(
                    "La propiedad " + key + " no puede ser negativa. Valor recibido: " + value);
        }
        return value;
    }

    private static int positiveIntWithFallback(String key, String fallbackKey, int defaultValue) {
        String value = System.getProperty(key);
        if (value == null || value.isBlank()) {
            value = System.getProperty(fallbackKey);
        }
        if (value == null || value.isBlank()) {
            return defaultValue;
        }
        int parsed = Integer.parseInt(value.trim());
        if (parsed <= 0) {
            throw new IllegalArgumentException(
                    "La propiedad " + key + " debe ser mayor que cero. Valor recibido: " + parsed);
        }
        return parsed;
    }

    private static int intProperty(String key, int defaultValue) {
        return Integer.parseInt(stringProperty(key, String.valueOf(defaultValue)));
    }

    private static long longProperty(String key, long defaultValue) {
        try {
            return Long.parseLong(stringProperty(key, String.valueOf(defaultValue)));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(
                    "La propiedad " + key + " debe ser un numero entero. Valor recibido: "
                            + System.getProperty(key), e);
        }
    }

    private static double positiveDoubleProperty(String key, double defaultValue) {
        double value;
        try {
            value = Double.parseDouble(stringProperty(key, String.valueOf(defaultValue)));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(
                    "La propiedad " + key + " debe ser un numero decimal. Valor recibido: "
                            + System.getProperty(key), e);
        }
        if (value <= 0) {
            throw new IllegalArgumentException(
                    "La propiedad " + key + " debe ser mayor que cero. Valor recibido: " + value);
        }
        return value;
    }
}
