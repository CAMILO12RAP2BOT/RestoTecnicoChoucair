package com.choucair.interactions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;

import static com.choucair.userinterface.PaginaPrincipalDemoWebShop.LINK_CARRITO;

public class NavegarCarritoCompra implements Interaction {

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(LINK_CARRITO)
        );
    }

    public static NavegarCarritoCompra navegarCarritoCompra() {
        return Tasks.instrumented(NavegarCarritoCompra.class);
    }
}
