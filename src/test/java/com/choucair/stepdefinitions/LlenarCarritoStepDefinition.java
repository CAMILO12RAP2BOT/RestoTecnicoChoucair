package com.choucair.stepdefinitions;

import com.choucair.tasks.LlenarCarritoCompra;
import io.cucumber.java.es.Y;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class LlenarCarritoStepDefinition {

    @Y("el usuario agrega los productos al carrito de compras")
    public void elUsuarioAgregaLosProductosAlCarritoDeCompras(){
        theActorInTheSpotlight().attemptsTo(LlenarCarritoCompra.llenarCarritoCompra());
    }
}
