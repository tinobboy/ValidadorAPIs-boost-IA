package com.lucas.barabas.web.steps;

import com.lucas.barabas.web.data.ProductoSauceDemo;
import com.lucas.barabas.web.pages.CartPage;
import com.lucas.barabas.web.pages.ProductsPage;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;

import java.util.List;

/**
 * Steps de selección de productos y validación del carrito.
 */
public class ProductSteps {

    private final WebScenarioContext context;

    public ProductSteps(WebScenarioContext context) {
        this.context = context;
    }

    @Cuando("agrego los siguientes productos al carrito:")
    public void agregoLosSiguientesProductosAlCarrito(List<String> nombres) {
        List<ProductoSauceDemo> productos = nombres.stream()
                .map(ProductoSauceDemo::porNombre)
                .toList();

        context.agregarProductos(productos);
        new ProductsPage(context.page()).agregarProductos(productos);
    }

    @Entonces("el badge del carrito muestra {int} producto(s)")
    public void elBadgeDelCarritoMuestraProductos(int cantidad) {
        new CartPage(context.page()).validarBadge(cantidad);
    }

    @Cuando("voy al carrito")
    public void voyAlCarrito() {
        new ProductsPage(context.page()).goToCart();
    }

    @Entonces("el carrito contiene {int} producto(s)")
    public void elCarritoContieneProductos(int cantidad) {
        new CartPage(context.page()).validarCantidadProductos(cantidad);
    }

    @Y("el carrito contiene los productos agregados")
    public void elCarritoContieneLosProductosAgregados() {
        new CartPage(context.page()).validarProductos(context.productos());
    }
}
