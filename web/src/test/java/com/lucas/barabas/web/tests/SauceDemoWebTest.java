package com.lucas.barabas.web.tests;

import com.lucas.barabas.web.pages.CheckoutPage;
import com.lucas.barabas.web.pages.ProductsPage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Test E2E base de SauceDemo migrado del proyecto ValidadorWeb (TypeScript)
 * a Playwright con Java.
 *
 * Ejecutar con: ./gradlew :web:runWebTests
 * Modo con interfaz: ./gradlew :web:runWebTests -Dplaywright.headless=false
 */
public class SauceDemoWebTest extends BaseWebTest {

    @Test
    @DisplayName("Ingresar a la web, agregar un producto y hacer checkout")
    void agregarProductoYHacerCheckout() {
        iniciarSesion();

        ProductsPage productsPage = new ProductsPage(page);
        CheckoutPage checkoutPage = new CheckoutPage(page);

        productsPage.addProductToCart();
        productsPage.goToCart();

        checkoutPage.checkOut();
        checkoutPage.fillInformationForm();
        checkoutPage.finishCheckOut();
        checkoutPage.validateSuccessMessage();
    }
}
