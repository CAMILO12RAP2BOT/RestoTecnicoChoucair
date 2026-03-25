package com.choucair.tasks;

import net.serenitybdd.core.pages.WebElementFacade;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Scroll;
import org.awaitility.Awaitility;

import java.util.List;
import java.util.concurrent.TimeUnit;

import static com.choucair.userinterface.PaginaProductoDemoWebShop.BOTON_AÑADIR_PRODUCTO;

public class LlenarCarritoCompra implements Task {
    @Override
    public <T extends Actor> void performAs(T actor) {
        List<WebElementFacade> botonesDisponibles = BOTON_AÑADIR_PRODUCTO.resolveAllFor(actor);
        for (WebElementFacade boton : botonesDisponibles) {
            actor.attemptsTo(
                    Scroll.to(boton),
                    Click.on(boton)
            );
            Awaitility.await().pollDelay(1, TimeUnit.SECONDS).until(() -> true);
        }
    }

    public static LlenarCarritoCompra llenarCarritoCompra() {
        return Tasks.instrumented(LlenarCarritoCompra.class);
    }
}
