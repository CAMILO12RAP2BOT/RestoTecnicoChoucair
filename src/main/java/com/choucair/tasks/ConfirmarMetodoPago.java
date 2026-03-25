package com.choucair.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import org.awaitility.Awaitility;

import java.util.concurrent.TimeUnit;

import static com.choucair.userinterface.PaginaMetodoPagoDemoWebShop.BOTON_CONTINUAR;
import static com.choucair.userinterface.PaginaMetodoPagoDemoWebShop.RADIO_METODO_PAGO;

public class ConfirmarMetodoPago implements Task {
    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(RADIO_METODO_PAGO),
                Click.on(BOTON_CONTINUAR)
        );
        Awaitility.await().pollDelay(1, TimeUnit.SECONDS).until(() -> true);
    }

    public static ConfirmarMetodoPago confirmarMetodoPago() {
        return Tasks.instrumented(ConfirmarMetodoPago.class);
    }
}
