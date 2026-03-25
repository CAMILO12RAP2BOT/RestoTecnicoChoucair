package com.choucair.userinterface;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class PaginaDireccionDemoWebShop extends PageObject {
    public static final Target CAMPO_COMPANIA = (Target.the("Compania").located(By.id("BillingNewAddress_Company")));
    public static final Target SELECT_PAIS = (Target.the("Pais").located(By.id("BillingNewAddress_CountryId")));
    public static final Target CAMPO_CIUDAD = (Target.the("Ciudad").located(By.id("BillingNewAddress_City")));
    public static final Target CAMPO_DIRECCION1 = (Target.the("Direccion 1").located(By.id("BillingNewAddress_Address1")));
    public static final Target CAMPO_DIRECCION2 = (Target.the("Direccion 2").located(By.id("BillingNewAddress_Address2")));
    public static final Target CAMPO_CODIGO_POSTAL = (Target.the("Codigo Postal").located(By.id("BillingNewAddress_ZipPostalCode")));
    public static final Target CAMPO_TELEFONO = (Target.the("Telefono").located(By.id("BillingNewAddress_PhoneNumber")));
    public static final Target CAMPO_FAX = (Target.the("Fax").located(By.id("BillingNewAddress_FaxNumber")));
    public static final Target BOTON_CONTINUAR = (Target.the("Boton Continuar").located(By.xpath("//*[@id=\"billing-buttons-container\"]/input")));

}
