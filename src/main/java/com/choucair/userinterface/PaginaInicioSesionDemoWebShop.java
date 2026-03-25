package com.choucair.userinterface;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class PaginaInicioSesionDemoWebShop extends PageObject {

    public static final Target CAMPO_CORREO_INICIO_SESION = (Target.the("Campo Correo").located(By.id("Email")));
    public static final Target CAMPO_CONTRASENIA_INICIO_SESION = (Target.the("Campo Contrasenia").located(By.id("Password")));
    public static final Target CHECKBOX_RECUERDAME_INICIO_SESION = (Target.the("CheckBox Recuerdame").located(By.id("RememberMe")));
    public static final Target BOTON_INCIO_SESION = (Target.the("Boton Iniciar Sesion").located(By.className("login-button")));

}
