package com.choucair.stepdefinitions;

import com.choucair.interactions.NavegarCarritoCompra;
import com.choucair.tasks.ConfirmarCarritoCompra;
import io.cucumber.java.es.Y;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class NavegarCarritoCompraStepDefinition {

    @Y("el usuario va a el carro de compra")
    public void elUsuarioVaAElCarroDeCompra() {
        theActorInTheSpotlight().attemptsTo(NavegarCarritoCompra.navegarCarritoCompra());
    }

    @Y("el usuario procede a la compra")
    public void elUsuarioProcedeALaCompra() {
        theActorInTheSpotlight().attemptsTo(ConfirmarCarritoCompra.confirmarCarritoCompra());
    }
}
