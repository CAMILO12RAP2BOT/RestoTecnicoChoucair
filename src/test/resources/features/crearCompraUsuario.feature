# language: es
Característica: Crear una compra de usuario en la pagina web Demo Web Shop
  Yo como ingeniero de pruebas de automatización
  Quiero crear una compra de usuario en la pagina web Demo Web Shop
  Para verificar la funcionalidad de compra de usuario

  @crearCompra
  Escenario: Crear una compra de usuario
    Dado que el usuario está en la página de inicio de Demo Web Shop
    Y el usuario inicia sesión con su cuenta
    Y el usuario selecciona el tipo de producto a comprar
    Y el usuario agrega los productos al carrito de compras
    Y el usuario va a el carro de compra
    Y el usuario procede a la compra
    Cuando el usuario ingresa la dirección de envío
      | compania         | pais     | ciudad |
      | Choucair Testing | Colombia | Bogota D.C.|
    Y el usuario selecciona el metodo de pago
    Y el usuario llena los datos de pago
    Y el usuario confirma la orden de compra
    Entonces el usuario debería ver un mensaje de confirmación de compra exitosa el cual es "Your order has been successfully processed!"
