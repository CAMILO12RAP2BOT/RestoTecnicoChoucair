package com.choucair.tasks;

import com.choucair.userinterface.UrlPaginaPrincipalDemoWebShop;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Open;

public class AbrirPaginaPrincipal implements  Task{

    private UrlPaginaPrincipalDemoWebShop urlPaginaPrincipal;

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.wasAbleTo(Open.browserOn(urlPaginaPrincipal));
    }

    public static AbrirPaginaPrincipal abrirPaginaPrincipal() {
        return Tasks.instrumented(AbrirPaginaPrincipal.class);
    }
}
