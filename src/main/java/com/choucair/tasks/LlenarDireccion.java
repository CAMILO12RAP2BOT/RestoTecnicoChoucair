package com.choucair.tasks;

import com.choucair.models.Direccion;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.SelectFromOptions;
import org.awaitility.Awaitility;

import java.util.concurrent.TimeUnit;

import static com.choucair.userinterface.PaginaDireccionDemoWebShop.BOTON_CONTINUAR;
import static com.choucair.userinterface.PaginaDireccionDemoWebShop.CAMPO_CIUDAD;
import static com.choucair.userinterface.PaginaDireccionDemoWebShop.CAMPO_CODIGO_POSTAL;
import static com.choucair.userinterface.PaginaDireccionDemoWebShop.CAMPO_COMPANIA;
import static com.choucair.userinterface.PaginaDireccionDemoWebShop.CAMPO_DIRECCION1;
import static com.choucair.userinterface.PaginaDireccionDemoWebShop.CAMPO_DIRECCION2;
import static com.choucair.userinterface.PaginaDireccionDemoWebShop.CAMPO_FAX;
import static com.choucair.userinterface.PaginaDireccionDemoWebShop.CAMPO_TELEFONO;
import static com.choucair.userinterface.PaginaDireccionDemoWebShop.SELECT_PAIS;

public class LlenarDireccion implements Task {

    private final Direccion direccion;

    public LlenarDireccion(Direccion direccion) {
        this.direccion = direccion;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Enter.theValue(direccion.getCompania()).into(CAMPO_COMPANIA),
                SelectFromOptions.byVisibleText(direccion.getPais()).from(SELECT_PAIS),
                Enter.theValue(direccion.getCiudad()).into(CAMPO_CIUDAD),
                Enter.theValue(direccion.getDireccion1()).into(CAMPO_DIRECCION1),
                Enter.theValue(direccion.getDireccion2()).into(CAMPO_DIRECCION2),
                Enter.theValue(direccion.getCodigoPostal()).into(CAMPO_CODIGO_POSTAL),
                Enter.theValue(direccion.getNumeroTelefonico()).into(CAMPO_TELEFONO),
                Enter.theValue(direccion.getNumeroFax()).into(CAMPO_FAX),
                Click.on(BOTON_CONTINUAR)

        );
        Awaitility.await().pollDelay(1, TimeUnit.SECONDS).until(() -> true);
    }

    public static LlenarDireccion llenarDireccion(Direccion direccion){
        return Tasks.instrumented(LlenarDireccion.class, direccion);
    }
}
