package com.choucair.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import org.awaitility.Awaitility;

import java.util.concurrent.TimeUnit;

import static com.choucair.userinterface.PaginaConfirmarOrdenDemoWebShop.BOTON_CONTINUAR;

public class ConfirmarOrden implements Task {
    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(BOTON_CONTINUAR)
        );
        Awaitility.await().pollDelay(1, TimeUnit.SECONDS).until(() -> true);
    }

    public static ConfirmarOrden confirmarOrden() {
        return Tasks.instrumented(ConfirmarOrden.class);
    }
}
