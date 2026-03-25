package com.choucair.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

import static com.choucair.userinterface.PaginaRegistroResultadoDemoWebShop.MENSAJE_REGISTRO_EXITOSO;

public class VerificarMensajeCreacionCuentaUsuario implements Question<Boolean> {

    public final String mensajeExitoso;

    public VerificarMensajeCreacionCuentaUsuario(String mensajeExitoso) {
        this.mensajeExitoso = mensajeExitoso;
    }
    @Override
    public Boolean answeredBy(Actor actor) {
        return MENSAJE_REGISTRO_EXITOSO.resolveFor(actor).getText().equals(mensajeExitoso);
    }
    public static VerificarMensajeCreacionCuentaUsuario verificarMensajeCreacionCuentaUsuario(String mensajeExitoso) {
        return new VerificarMensajeCreacionCuentaUsuario(mensajeExitoso);
    }
}
