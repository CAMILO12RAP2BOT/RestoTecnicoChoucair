# language: es
Característica: Crear una cuenta de usuario nueva en la pagina web Demo Web Shop
  Yo como ingeniero de pruebas de automatización
  Quiero crear una cuenta de usuario nueva en la pagina web Demo Web Shop
  Para verificar la funcionalidad de creación de cuentas de usuario

  @crearCuenta
  Escenario: Crear una cuenta de usuario nueva
    Dado que el usuario está en la página de inicio de Demo Web Shop
    Y hace clic en el enlace de registarse
    Cuando el usuario ingresa su género, nombre, apellido, correo electrónico, contrasenia y confirma la contrasenia
    Entonces el usuario vera el mensaje "Your registration completed"
