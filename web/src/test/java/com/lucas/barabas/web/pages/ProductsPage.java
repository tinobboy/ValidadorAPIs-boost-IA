package com.lucas.barabas.web.pages;

import com.lucas.barabas.web.data.ProductoSauceDemo;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

/**
 * Page Object de la grilla de productos de SauceDemo.
 * Equivalente a tests/pageSteps/productsPage.ts del proyecto ValidadorWeb.
 */
public class ProductsPage {

    private final Page page;
    private final Locator addToCartBtn;
    private final Locator shoppingCartIcon;

    public ProductsPage(Page page) {
        this.page = page;
        int indice = ThreadLocalRandom.current().nextInt(1, 7);
        this.addToCartBtn = page.locator(
                String.format("(//button[text() = 'Add to cart'])[%d]", indice));
        this.shoppingCartIcon = page.locator("a[class = \"shopping_cart_link\"]");
    }

    public void addProductToCart() {
        addToCartBtn.click();
    }

    /**
     * Agrega un producto identificado por su nombre.
     */
    public void agregarProducto(ProductoSauceDemo producto) {
        page.locator(".inventory_item", new Page.LocatorOptions().setHasText(producto.nombre()))
                .getByRole(AriaRole.BUTTON, new Locator.GetByRoleOptions().setName("Add to cart"))
                .click();
    }

    /**
     * Agrega una lista de productos al carrito.
     */
    public void agregarProductos(List<ProductoSauceDemo> productos) {
        productos.forEach(this::agregarProducto);
    }

    public void goToCart() {
        shoppingCartIcon.click();
    }
}
