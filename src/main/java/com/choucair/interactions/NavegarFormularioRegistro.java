package com.choucair.interactions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;

import static com.choucair.userinterface.PaginaPrincipalDemoWebShop.LINK_REGISTRAR;

public class NavegarFormularioRegistro implements Interaction {

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(Click.on(LINK_REGISTRAR));
    }

    public static NavegarFormularioRegistro navegarFormularioRegistro() {
        return Tasks.instrumented(NavegarFormularioRegistro.class);
    }
}
