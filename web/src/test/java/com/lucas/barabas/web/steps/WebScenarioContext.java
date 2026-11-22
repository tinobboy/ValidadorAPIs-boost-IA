package com.lucas.barabas.web.steps;

import com.lucas.barabas.web.data.ProductoSauceDemo;
import com.lucas.barabas.web.utils.PlaywrightManager;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.Page;

import java.util.ArrayList;
import java.util.List;

/**
 * Estado compartido por escenario (inyectado con PicoContainer):
 * página actual y productos agregados.
 */
public class WebScenarioContext {

    private BrowserContext context;
    private Page page;
    private final List<ProductoSauceDemo> productos = new ArrayList<>();

    public void abrir() {
        context = PlaywrightManager.browser().newContext();
        page = context.newPage();
        page.setDefaultTimeout(30_000);
    }

    public void cerrar() {
        if (context != null) {
            context.close();
            context = null;
        }
        productos.clear();
    }

    public Page page() {
        return page;
    }

    public List<ProductoSauceDemo> productos() {
        return productos;
    }

    public void agregarProductos(List<ProductoSauceDemo> nuevos) {
        productos.addAll(nuevos);
    }
}
