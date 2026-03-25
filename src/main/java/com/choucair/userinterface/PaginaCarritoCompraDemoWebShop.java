package com.choucair.userinterface;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class PaginaCarritoCompraDemoWebShop extends PageObject {

    public static final Target CHECKBOX_CONFIRMACION = (Target.the("CheckBox Confirmacion Compra").located(By.id("termsofservice")));
    public static final Target BOTON_COMPRAR = (Target.the("Boton Comprar").located(By.id("checkout")));

}
