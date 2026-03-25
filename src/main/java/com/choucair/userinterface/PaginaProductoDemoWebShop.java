package com.choucair.userinterface;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class PaginaProductoDemoWebShop extends PageObject {

    public static final Target BOTON_AÑADIR_PRODUCTO = (Target.the("Boton Añadir Producto").located(By.className("button-2")));

}
