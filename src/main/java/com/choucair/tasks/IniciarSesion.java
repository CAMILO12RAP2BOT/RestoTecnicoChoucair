package com.choucair.tasks;

import com.choucair.models.Sesion;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;

import static com.choucair.userinterface.PaginaInicioSesionDemoWebShop.BOTON_INCIO_SESION;
import static com.choucair.userinterface.PaginaInicioSesionDemoWebShop.CAMPO_CONTRASENIA_INICIO_SESION;
import static com.choucair.userinterface.PaginaInicioSesionDemoWebShop.CAMPO_CORREO_INICIO_SESION;
import static com.choucair.userinterface.PaginaInicioSesionDemoWebShop.CHECKBOX_RECUERDAME_INICIO_SESION;

public class IniciarSesion implements Task {
    Sesion sesion = new Sesion();
    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Enter.theValue(sesion.getCorreo()).into(CAMPO_CORREO_INICIO_SESION),
                Enter.theValue(sesion.getContrasenia()).into(CAMPO_CONTRASENIA_INICIO_SESION),
                Click.on(CHECKBOX_RECUERDAME_INICIO_SESION),
                Click.on(BOTON_INCIO_SESION)
        );
    }

    public static IniciarSesion iniciarSesion(){
        return Tasks.instrumented(IniciarSesion.class);
    }
}
