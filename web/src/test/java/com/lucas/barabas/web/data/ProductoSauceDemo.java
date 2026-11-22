package com.lucas.barabas.web.data;

/**
 * Productos disponibles en SauceDemo con su precio de referencia.
 * Los precios se usan para validar el contenido del carrito y del resumen de compra.
 */
public enum ProductoSauceDemo {

    MOCHILA("Sauce Labs Backpack", "29.99"),
    LUZ_BICICLETA("Sauce Labs Bike Light", "9.99"),
    CAMISETA("Sauce Labs Bolt T-Shirt", "15.99"),
    CHAQUETA("Sauce Labs Fleece Jacket", "49.99"),
    MONO("Sauce Labs Onesie", "7.99"),
    CAMISETA_ROJA("Test.allTheThings() T-Shirt (Red)", "15.99");

    private final String nombre;
    private final String precio;

    ProductoSauceDemo(String nombre, String precio) {
        this.nombre = nombre;
        this.precio = precio;
    }

    public String nombre() {
        return nombre;
    }

    public String precio() {
        return precio;
    }

    /**
     * Busca un producto por el nombre visible en SauceDemo.
     */
    public static ProductoSauceDemo porNombre(String nombre) {
        for (ProductoSauceDemo producto : values()) {
            if (producto.nombre.equalsIgnoreCase(nombre.trim())) {
                return producto;
            }
        }
        throw new IllegalArgumentException("Producto no soportado: " + nombre);
    }
}
