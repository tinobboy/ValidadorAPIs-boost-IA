package com.lucas.barabas.web.pages;

import com.lucas.barabas.web.data.ProductoSauceDemo;
import com.lucas.barabas.web.utils.ProductosAssertions;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

import java.util.List;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

/**
 * Page Object de la pantalla del carrito de SauceDemo.
 */
public class CartPage {

    private final Locator items;
    private final Locator badge;

    public CartPage(Page page) {
        this.items = page.locator(".cart_item");
        this.badge = page.locator(".shopping_cart_badge");
    }

    public void validarBadge(int cantidad) {
        assertThat(badge).hasText(String.valueOf(cantidad));
    }

    public void validarCantidadProductos(int cantidad) {
        assertThat(items).hasCount(cantidad);
    }

    public void validarProductos(List<ProductoSauceDemo> productos) {
        ProductosAssertions.validar(items, productos);
    }
}
