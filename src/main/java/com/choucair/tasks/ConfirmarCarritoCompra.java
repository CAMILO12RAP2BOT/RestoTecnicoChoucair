package com.choucair.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;

import static com.choucair.userinterface.PaginaCarritoCompraDemoWebShop.BOTON_COMPRAR;
import static com.choucair.userinterface.PaginaCarritoCompraDemoWebShop.CHECKBOX_CONFIRMACION;

public class ConfirmarCarritoCompra implements Task {

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(CHECKBOX_CONFIRMACION),
                Click.on(BOTON_COMPRAR)
        );
    }

    public static ConfirmarCarritoCompra confirmarCarritoCompra() {
        return Tasks.instrumented(ConfirmarCarritoCompra.class);
    }
}
