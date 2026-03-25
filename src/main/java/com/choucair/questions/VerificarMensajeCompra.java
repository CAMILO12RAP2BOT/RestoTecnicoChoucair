package com.choucair.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

import static com.choucair.userinterface.PaginaCompraResultadoDemoWebShop.MENSAJE_COMPRA_EXITOSO;

public class VerificarMensajeCompra implements Question<Boolean> {
    public final String mensajeExitoso;

    public VerificarMensajeCompra(String mensajeExitoso) {
        this.mensajeExitoso = mensajeExitoso;
    }

    @Override
    public Boolean answeredBy(Actor actor) {
        return MENSAJE_COMPRA_EXITOSO.resolveFor(actor).getText().equals(mensajeExitoso);
    }

    public static VerificarMensajeCompra verificarMensajeCompra(String mensajeExitoso) {
        return new VerificarMensajeCompra(mensajeExitoso);
    }
}
