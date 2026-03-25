package com.choucair.userinterface;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class PaginaCompraResultadoDemoWebShop extends PageObject {

    public static final Target MENSAJE_COMPRA_EXITOSO = (Target.the("Mensaje exitoso de compra").located(By.xpath("/html/body/div[4]/div[1]/div[4]/div/div/div[2]/div/div[1]/strong")));

}
