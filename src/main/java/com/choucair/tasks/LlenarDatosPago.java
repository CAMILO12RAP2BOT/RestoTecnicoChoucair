package com.choucair.tasks;

import com.choucair.models.Pago;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.SelectFromOptions;
import org.awaitility.Awaitility;

import java.util.concurrent.TimeUnit;

import static com.choucair.userinterface.PaginaDatosPagoDemoWebShop.ANIO_TARJETA;
import static com.choucair.userinterface.PaginaDatosPagoDemoWebShop.BOTON_CONTINUAR;
import static com.choucair.userinterface.PaginaDatosPagoDemoWebShop.CVV_TARJETA;
import static com.choucair.userinterface.PaginaDatosPagoDemoWebShop.DUENIO_TARJETA;
import static com.choucair.userinterface.PaginaDatosPagoDemoWebShop.MES_TARJETA;
import static com.choucair.userinterface.PaginaDatosPagoDemoWebShop.NUMERO_TARJETA;
import static com.choucair.userinterface.PaginaDatosPagoDemoWebShop.SELECT_FRANQUISIA;

public class LlenarDatosPago implements Task {

    @Override
    public <T extends Actor> void performAs(T actor) {
        Pago pago = new Pago();
        actor.attemptsTo(
                SelectFromOptions.byVisibleText(pago.getFranquisia()).from(SELECT_FRANQUISIA),
                Enter.theValue(pago.getNombre()).into(DUENIO_TARJETA),
                Enter.theValue(pago.getNumero()).into(NUMERO_TARJETA),
                SelectFromOptions.byVisibleText(pago.getMes()).from(MES_TARJETA),
                SelectFromOptions.byVisibleText(pago.getAnio()).from(ANIO_TARJETA),
                Enter.theValue(pago.getCvv()).into(CVV_TARJETA),
                Click.on(BOTON_CONTINUAR)
        );
        Awaitility.await().pollDelay(1, TimeUnit.SECONDS).until(() -> true);
    }

    public static LlenarDatosPago llenarDatosPago() {
        return Tasks.instrumented(LlenarDatosPago.class);
    }
}
