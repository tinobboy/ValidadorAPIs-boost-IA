package com.lucas.barabas.web.steps;

import com.lucas.barabas.web.pages.CheckoutPage;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;

/**
 * Steps del proceso de checkout y validación final de la compra.
 */
public class CheckoutSteps {

    private final WebScenarioContext context;

    public CheckoutSteps(WebScenarioContext context) {
        this.context = context;
    }

    @Cuando("completo el checkout con datos válidos")
    public void completoElCheckoutConDatosValidos() {
        CheckoutPage checkoutPage = new CheckoutPage(context.page());
        checkoutPage.checkOut();
        checkoutPage.fillInformationForm();
    }

    @Entonces("el resumen del checkout contiene los productos agregados")
    public void elResumenDelCheckoutContieneLosProductosAgregados() {
        new CheckoutPage(context.page()).validarResumenProductos(context.productos());
    }

    @Y("el resumen del checkout muestra el subtotal correcto")
    public void elResumenDelCheckoutMuestraElSubtotalCorrecto() {
        new CheckoutPage(context.page()).validarSubtotal(context.productos());
    }

    @Cuando("finalizo la compra")
    public void finalizoLaCompra() {
        new CheckoutPage(context.page()).finishCheckOut();
    }

    @Entonces("veo el mensaje de compra exitosa")
    public void veoElMensajeDeCompraExitosa() {
        new CheckoutPage(context.page()).validateSuccessMessage();
    }
}
