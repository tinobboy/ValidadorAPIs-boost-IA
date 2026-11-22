package com.lucas.barabas.web.pages;

import com.lucas.barabas.web.data.ProductoSauceDemo;
import com.lucas.barabas.web.utils.ProductosAssertions;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

import java.util.List;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

/**
 * Page Object del proceso de checkout de SauceDemo.
 * Equivalente a tests/pageSteps/checkoutPage.ts del proyecto ValidadorWeb.
 */
public class CheckoutPage {

    private final Page page;
    private final Locator checkOutBtn;
    private final Locator firstName;
    private final Locator lastName;
    private final Locator zipCode;
    private final Locator continueBtn;
    private final Locator finishBtn;
    private final Locator completeOrderMessage;

    public CheckoutPage(Page page) {
        this.page = page;
        this.checkOutBtn = page.getByRole(AriaRole.BUTTON,
                new Page.GetByRoleOptions().setName("Checkout"));
        this.firstName = page.getByPlaceholder("First Name");
        this.lastName = page.getByPlaceholder("Last Name");
        this.zipCode = page.getByPlaceholder("Zip/Postal Code");
        this.continueBtn = page.getByRole(AriaRole.BUTTON,
                new Page.GetByRoleOptions().setName("Continue"));
        this.finishBtn = page.getByRole(AriaRole.BUTTON,
                new Page.GetByRoleOptions().setName("Finish"));
        this.completeOrderMessage = page.locator(".complete-header");
    }

    public void checkOut() {
        checkOutBtn.click();
    }

    public void fillInformationForm() {
        firstName.fill("asdad");
        lastName.fill("asdasd");
        zipCode.fill("123");
        continueBtn.click();
    }

    /**
     * Valida los productos mostrados en el resumen del checkout (antes de finalizar).
     */
    public void validarResumenProductos(List<ProductoSauceDemo> productos) {
        ProductosAssertions.validar(page.locator(".cart_item"), productos);
    }

    /**
     * Valida el subtotal del resumen de compra contra la suma de precios.
     */
    public void validarSubtotal(List<ProductoSauceDemo> productos) {
        double total = productos.stream()
                .mapToDouble(producto -> Double.parseDouble(producto.precio()))
                .sum();
        assertThat(page.locator(".summary_subtotal_label"))
                .hasText("Item total: $" + String.format(java.util.Locale.US, "%.2f", total));
    }

    public void finishCheckOut() {
        finishBtn.click();
    }

    public void validateSuccessMessage() {
        assertThat(completeOrderMessage).isVisible();
    }
}
