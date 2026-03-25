package com.choucair.userinterface;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class PaginaDatosPagoDemoWebShop extends PageObject {
    public static final Target SELECT_FRANQUISIA = (Target.the("Selector de franquisias").located(By.id("CreditCardType")));
    public static final Target DUENIO_TARJETA = (Target.the("Nombre del dueno de la tarjeta").located(By.id("CardholderName")));
    public static final Target NUMERO_TARJETA = (Target.the("Numero de la tarjeta").located(By.id("CardNumber")));
    public static final Target MES_TARJETA = (Target.the("Selector Mes de expiracion de la tarjeta").located(By.id("ExpireMonth")));
    public static final Target ANIO_TARJETA = (Target.the("Selector Mes de expiracion de la tarjeta").located(By.id("ExpireYear")));
    public static final Target CVV_TARJETA = (Target.the("Codigo seguridad de la tarjeta").located(By.id("CardCode")));
    public static final Target BOTON_CONTINUAR = (Target.the("Boton Continuar").located(By.xpath("//*[@id=\"payment-info-buttons-container\"]/input")));


}
