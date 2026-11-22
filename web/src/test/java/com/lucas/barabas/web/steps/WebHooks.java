package com.lucas.barabas.web.steps;

import com.lucas.barabas.web.utils.PlaywrightManager;
import io.cucumber.java.After;
import io.cucumber.java.AfterAll;
import io.cucumber.java.Before;
import io.cucumber.java.BeforeAll;

/**
 * Hooks de Cucumber para el ciclo de vida del navegador.
 * Playwright se inicia una vez y cada escenario usa un contexto aislado.
 */
public class WebHooks {

    private final WebScenarioContext context;

    public WebHooks(WebScenarioContext context) {
        this.context = context;
    }

    @BeforeAll
    public static void iniciarPlaywright() {
        PlaywrightManager.browser();
    }

    @Before("@web")
    public void abrirContexto() {
        context.abrir();
    }

    @After("@web")
    public void cerrarContexto() {
        context.cerrar();
    }

    @AfterAll
    public static void cerrarPlaywright() {
        PlaywrightManager.cerrar();
    }
}
