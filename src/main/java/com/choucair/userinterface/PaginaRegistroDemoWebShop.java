package com.choucair.userinterface;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class PaginaRegistroDemoWebShop extends PageObject {

    public static final Target RADIO_GENERO_MASCULINO = (Target.the("Radio Genero Hombre").located(By.id("gender-male")));
    public static final Target RADIO_GENERO_FEMENINO = (Target.the("Radio Genero Mujer").located(By.id("gender-female")));

    public static final Target CAMPO_NOMBRE = (Target.the("Campo Nombre").located(By.id("FirstName")));

    public static final Target CAMPO_APELLIDO = (Target.the("Campo Apellido").located(By.id("LastName")));

    public static final Target CAMPO_CORREO = (Target.the("Campo Correo").located(By.id("Email")));

    public static final Target CAMPO_CONTRASENIA = (Target.the("Campo Contraseña").located(By.id("Password")));
    public static final Target CAMPO_CONFIRMACION_CONTRASENIA = (Target.the("Campo Confirmacion Contraseña").located(By.id("ConfirmPassword")));

    public static final Target BOTON_REGISTRAR = (Target.the("Boton Registrar").located(By.id("register-button")));

}
