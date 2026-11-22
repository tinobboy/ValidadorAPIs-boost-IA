package com.lucas.barabas.web.utils;

import com.lucas.barabas.web.data.ProductoSauceDemo;
import com.microsoft.playwright.Locator;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Validaciones compartidas para listados de productos (carrito y resumen de checkout).
 */
public final class ProductosAssertions {

    private ProductosAssertions() {
    }

    /**
     * Valida cantidad, nombres y precios de los productos esperados.
     *
     * @param items    locator que representa cada fila de producto
     * @param productos productos esperados, en cualquier orden
     */
    public static void validar(Locator items, List<ProductoSauceDemo> productos) {
        assertThat(items).hasCount(productos.size());

        Map<String, String> esperados = productos.stream()
                .collect(Collectors.toMap(
                        ProductoSauceDemo::nombre,
                        producto -> "$" + producto.precio()));

        Map<String, String> obtenidos = new LinkedHashMap<>();
        for (Locator item : items.all()) {
            obtenidos.put(
                    item.locator(".inventory_item_name").innerText().trim(),
                    item.locator(".inventory_item_price").innerText().trim());
        }

        assertEquals(esperados, obtenidos, "Los productos del listado no coinciden");
    }
}
