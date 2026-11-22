#language: es
Característica: Carrito de compras de SauceDemo
  Como cliente de SauceDemo
  Quiero agregar productos al carrito
  Para validar el flujo de compra

  Antecedentes:
    Dado que ingreso a SauceDemo con credenciales válidas

  @web @smoke @carrito
  Escenario: Agregar 1 producto y hacer checkout
    Cuando agrego los siguientes productos al carrito:
      | Sauce Labs Backpack |
    Entonces el badge del carrito muestra 1 producto
    Cuando voy al carrito
    Entonces el carrito contiene 1 producto
    Y el carrito contiene los productos agregados
    Cuando completo el checkout con datos válidos
    Y finalizo la compra
    Entonces veo el mensaje de compra exitosa

  @web @carrito @dos-productos
  Escenario: Agregar 2 productos y validar el carrito
    Cuando agrego los siguientes productos al carrito:
      | Sauce Labs Backpack   |
      | Sauce Labs Bike Light |
    Entonces el badge del carrito muestra 2 productos
    Cuando voy al carrito
    Entonces el carrito contiene 2 productos
    Y el carrito contiene los productos agregados

  @web @carrito @tres-productos
  Escenario: Agregar 3 productos y validar el carrito
    Cuando agrego los siguientes productos al carrito:
      | Sauce Labs Backpack    |
      | Sauce Labs Bike Light  |
      | Sauce Labs Bolt T-Shirt |
    Entonces el badge del carrito muestra 3 productos
    Cuando voy al carrito
    Entonces el carrito contiene 3 productos
    Y el carrito contiene los productos agregados

  @web @checkout @dos-productos
  Escenario: Checkout con 2 productos
    Cuando agrego los siguientes productos al carrito:
      | Sauce Labs Backpack   |
      | Sauce Labs Bike Light |
    Y voy al carrito
    Entonces el carrito contiene 2 productos
    Y el carrito contiene los productos agregados
    Cuando completo el checkout con datos válidos
    Entonces el resumen del checkout contiene los productos agregados
    Y el resumen del checkout muestra el subtotal correcto
    Cuando finalizo la compra
    Entonces veo el mensaje de compra exitosa

  @web @checkout @tres-productos
  Escenario: Checkout con 3 productos
    Cuando agrego los siguientes productos al carrito:
      | Sauce Labs Backpack    |
      | Sauce Labs Bike Light  |
      | Sauce Labs Bolt T-Shirt |
    Y voy al carrito
    Entonces el carrito contiene 3 productos
    Y el carrito contiene los productos agregados
    Cuando completo el checkout con datos válidos
    Entonces el resumen del checkout contiene los productos agregados
    Y el resumen del checkout muestra el subtotal correcto
    Cuando finalizo la compra
    Entonces veo el mensaje de compra exitosa
