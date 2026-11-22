package com.lucas.barabas.web.utils;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Playwright;

/**
 * Mantiene una única instancia de Playwright y del navegador para toda la
 * ejecución de Cucumber. Cada escenario abre su propio contexto/página.
 */
public final class PlaywrightManager {

    private static Playwright playwright;
    private static Browser browser;

    private PlaywrightManager() {
    }

    public static synchronized Browser browser() {
        if (browser == null) {
            playwright = Playwright.create();
            boolean headless = Boolean.parseBoolean(
                    System.getProperty("playwright.headless", "true"));
            browser = playwright.chromium().launch(
                    new BrowserType.LaunchOptions().setHeadless(headless));
        }
        return browser;
    }

    public static synchronized void cerrar() {
        if (browser != null) {
            browser.close();
            browser = null;
        }
        if (playwright != null) {
            playwright.close();
            playwright = null;
        }
    }
}
