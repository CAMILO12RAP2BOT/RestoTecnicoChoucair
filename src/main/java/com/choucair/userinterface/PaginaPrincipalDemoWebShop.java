package com.choucair.userinterface;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;


public class PaginaPrincipalDemoWebShop extends PageObject {
    public static final Target LINK_REGISTRAR = (Target.the("Link para registrar una cuenta nueva").located(By.linkText("Register")));

    public static final Target LINK_INICIO_SESION = (Target.the("Link para iniciar sesion").located(By.linkText("Log in")));

    public static final Target LINK_LIBROS = (Target.the("Link para productos tipo libros").located(By.linkText("Books")));

    public static final Target LINK_COMPUTADORAS = (Target.the("Link para productos tipo computadoras").located(By.partialLinkText("Computers")));
    public static final Target LINK_COMPUTADORAS_ESCRITORIO = (Target.the("Link para productos tipo computadoras de escritorio").located(By.partialLinkText("Desktops")));
    public static final Target LINK_COMPUTADORAS_PORTATIL = (Target.the("Link para productos tipo computadoras portatiles").located(By.partialLinkText("Notebooks")));
    public static final Target LINK_COMPUTADORAS_ACCESORIOS = (Target.the("Link para productos tipo accesorios de comptadoras").located(By.partialLinkText("Accessories")));

    public static final Target LINK_ELECTRONICOS = (Target.the("Link para productos tipo electronicos").located(By.partialLinkText("Electronics")));
    public static final Target LINK_ELECTRONICOS_CAMARAS = (Target.the("Link para productos tipo electronicos camaras").located(By.partialLinkText("Camera, photo")));
    public static final Target LINK_ELECTRONICOS_CELULARES = (Target.the("Link para productos tipo electronicos celulares").located(By.partialLinkText("Cell phones")));

    public static final Target LINK_VESTIMENTA = (Target.the("Link para productos tipo vestimenta").located(By.partialLinkText("Apparel & Shoes")));

    public static final Target LINK_DESCARGAS_DIGITALES = (Target.the("Link para productos tipo descargas digitales").located(By.partialLinkText("Digital downloads")));

    public static final Target LINK_JOYAS = (Target.the("Link para productos tipo joyas").located(By.partialLinkText("Jewelry")));

    public static final Target LINK_TARJETAS_REGALO = (Target.the("Link para productos tipo tarjetas regalo").located(By.partialLinkText("Gift Cards")));

    public static final Target LINK_CARRITO = (Target.the("Link para ir al carrito de compra").located(By.partialLinkText("Shopping cart")));

}
