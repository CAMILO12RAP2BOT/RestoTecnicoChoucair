package com.choucair.userinterface;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class PaginaConfirmacionEnvioDemoWebShop extends PageObject {
    public static final Target BOTON_CONTINUAR = (Target.the("Boton Continuar").located(By.xpath("//*[@id=\"shipping-method-buttons-container\"]/input")));

}
