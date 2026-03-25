package com.choucair.userinterface;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class PaginaRegistroResultadoDemoWebShop {
    public static final Target MENSAJE_REGISTRO_EXITOSO = (Target.the("Mensaje exitoso de creacion de cuenta").located(By.className("result")));

}
