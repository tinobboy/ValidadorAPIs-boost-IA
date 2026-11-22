package com.lucas.barabas.web.steps;

import com.lucas.barabas.web.pages.InventoryPage;
import com.lucas.barabas.web.pages.LoginPage;
import com.lucas.barabas.web.utils.DatosLogin;
import io.cucumber.java.es.Dado;

/**
 * Steps de inicio de sesión en SauceDemo.
 */
public class LoginSteps {

    private static final String URL_BASE = "https://www.saucedemo.com";
    private static final String DATOS_LOGIN = "JsonDatos/datoLogin.json";

    private final WebScenarioContext context;

    public LoginSteps(WebScenarioContext context) {
        this.context = context;
    }

    @Dado("que ingreso a SauceDemo con credenciales válidas")
    public void queIngresoASauceDemoConCredencialesValidas() {
        DatosLogin datosLogin = DatosLogin.desdeRecurso(DATOS_LOGIN);
        LoginPage loginPage = new LoginPage(context.page());

        context.page().navigate(URL_BASE);
        loginPage.validarTitulo();
        loginPage.completarUsuario(datosLogin.usuario());
        loginPage.completarPassword(datosLogin.password());
        loginPage.validarBotonLogin();
        loginPage.clickIngresar();

        new InventoryPage(context.page()).validarUrl();
    }
}
