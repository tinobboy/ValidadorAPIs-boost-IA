package com.lucas.barabas.web.tests;

import com.lucas.barabas.web.pages.InventoryPage;
import com.lucas.barabas.web.pages.LoginPage;
import com.lucas.barabas.web.utils.DatosLogin;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;

/**
 * Ciclo de vida compartido por los tests web: Playwright, navegador,
 * contexto y login en SauceDemo.
 */
public abstract class BaseWebTest {

    protected static final String URL_BASE = "https://www.saucedemo.com";
    protected static final String DATOS_LOGIN = "JsonDatos/datoLogin.json";

    private static Playwright playwright;
    private static Browser browser;

    protected BrowserContext context;
    protected Page page;

    @BeforeAll
    static void iniciarNavegador() {
        playwright = Playwright.create();
        boolean headless = Boolean.parseBoolean(System.getProperty("playwright.headless", "true"));
        browser = playwright.chromium().launch(
                new BrowserType.LaunchOptions().setHeadless(headless));
    }

    @AfterAll
    static void cerrarNavegador() {
        if (browser != null) {
            browser.close();
        }
        if (playwright != null) {
            playwright.close();
        }
    }

    @BeforeEach
    void abrirContexto() {
        context = browser.newContext();
        page = context.newPage();
        page.setDefaultTimeout(30_000);
    }

    @AfterEach
    void cerrarContexto() {
        if (context != null) {
            context.close();
        }
    }

    /**
     * Navega a SauceDemo e inicia sesión con los datos de prueba.
     */
    protected void iniciarSesion() {
        DatosLogin datosLogin = DatosLogin.desdeRecurso(DATOS_LOGIN);
        LoginPage loginPage = new LoginPage(page);

        page.navigate(URL_BASE);
        loginPage.validarTitulo();
        loginPage.completarUsuario(datosLogin.usuario());
        loginPage.completarPassword(datosLogin.password());
        loginPage.validarBotonLogin();
        loginPage.clickIngresar();

        new InventoryPage(page).validarUrl();
    }
}
