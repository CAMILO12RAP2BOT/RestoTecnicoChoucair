package com.choucair.userinterface;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class PaginaMetodoPagoDemoWebShop extends PageObject {
    public static final Target RADIO_METODO_PAGO = (Target.the("Metodo Pago").located(By.id("paymentmethod_2")));
    public static final Target BOTON_CONTINUAR = (Target.the("Boton Continuar").located(By.xpath("//*[@id=\"payment-method-buttons-container\"]/input")));
}
