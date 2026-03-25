package com.choucair.interactions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;

import static com.choucair.userinterface.PaginaPrincipalDemoWebShop.LINK_INICIO_SESION;

public class NavegarInicioSesion implements Interaction {
    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(Click.on(LINK_INICIO_SESION));
    }
    public static NavegarInicioSesion navegarInicioSesion() {
        return Tasks.instrumented(NavegarInicioSesion.class);
    }
}
