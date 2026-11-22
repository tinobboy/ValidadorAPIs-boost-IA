package com.lucas.barabas.web.tests;

import com.lucas.barabas.web.data.ProductoSauceDemo;
import com.lucas.barabas.web.pages.CartPage;
import com.lucas.barabas.web.pages.CheckoutPage;
import com.lucas.barabas.web.pages.ProductsPage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

/**
 * Suite de pruebas de SauceDemo centrada en agregar 2 y 3 productos.
 *
 * Casos cubiertos:
 * - Agregar 2 productos y validar badge, cantidad, nombres y precios del carrito.
 * - Agregar 3 productos y validar badge, cantidad, nombres y precios del carrito.
 * - Checkout completo con 2 productos, validando el resumen y el subtotal.
 * - Checkout completo con 3 productos, validando el resumen y el subtotal.
 *
 * Ejecutar solo esta suite:
 * ./gradlew :web:runWebTests --tests com.lucas.barabas.web.tests.SauceDemoProductsTest
 */
public class SauceDemoProductsTest extends BaseWebTest {

    private static final List<ProductoSauceDemo> DOS_PRODUCTOS = List.of(
            ProductoSauceDemo.MOCHILA,
            ProductoSauceDemo.LUZ_BICICLETA);

    private static final List<ProductoSauceDemo> TRES_PRODUCTOS = List.of(
            ProductoSauceDemo.MOCHILA,
            ProductoSauceDemo.LUZ_BICICLETA,
            ProductoSauceDemo.CAMISETA);

    @Test
    @DisplayName("Agregar 2 productos y validar el carrito")
    void agregarDosProductosYValidarCarrito() {
        iniciarSesion();

        ProductsPage productsPage = new ProductsPage(page);
        CartPage cartPage = new CartPage(page);

        productsPage.agregarProductos(DOS_PRODUCTOS);
        cartPage.validarBadge(2);

        productsPage.goToCart();

        cartPage.validarCantidadProductos(2);
        cartPage.validarProductos(DOS_PRODUCTOS);
    }

    @Test
    @DisplayName("Agregar 3 productos y validar el carrito")
    void agregarTresProductosYValidarCarrito() {
        iniciarSesion();

        ProductsPage productsPage = new ProductsPage(page);
        CartPage cartPage = new CartPage(page);

        productsPage.agregarProductos(TRES_PRODUCTOS);
        cartPage.validarBadge(3);

        productsPage.goToCart();

        cartPage.validarCantidadProductos(3);
        cartPage.validarProductos(TRES_PRODUCTOS);
    }

    @Test
    @DisplayName("Checkout con 2 productos")
    void checkoutConDosProductos() {
        iniciarSesion();

        ProductsPage productsPage = new ProductsPage(page);
        CartPage cartPage = new CartPage(page);
        CheckoutPage checkoutPage = new CheckoutPage(page);

        productsPage.agregarProductos(DOS_PRODUCTOS);
        cartPage.validarBadge(2);

        productsPage.goToCart();
        cartPage.validarCantidadProductos(2);
        cartPage.validarProductos(DOS_PRODUCTOS);

        checkoutPage.checkOut();
        checkoutPage.fillInformationForm();
        checkoutPage.validarResumenProductos(DOS_PRODUCTOS);
        checkoutPage.validarSubtotal(DOS_PRODUCTOS);
        checkoutPage.finishCheckOut();
        checkoutPage.validateSuccessMessage();
    }

    @Test
    @DisplayName("Checkout con 3 productos")
    void checkoutConTresProductos() {
        iniciarSesion();

        ProductsPage productsPage = new ProductsPage(page);
        CartPage cartPage = new CartPage(page);
        CheckoutPage checkoutPage = new CheckoutPage(page);

        productsPage.agregarProductos(TRES_PRODUCTOS);
        cartPage.validarBadge(3);

        productsPage.goToCart();
        cartPage.validarCantidadProductos(3);
        cartPage.validarProductos(TRES_PRODUCTOS);

        checkoutPage.checkOut();
        checkoutPage.fillInformationForm();
        checkoutPage.validarResumenProductos(TRES_PRODUCTOS);
        checkoutPage.validarSubtotal(TRES_PRODUCTOS);
        checkoutPage.finishCheckOut();
        checkoutPage.validateSuccessMessage();
    }
}
