package com.choucair.stepdefinitions;

import com.choucair.interactions.NavegarFormularioRegistro;
import io.cucumber.java.es.Y;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class NavegarPaginaRegistroStepDefinition {

    @Y("hace clic en el enlace de registarse")
    public void haceClicEnElEnlaceDeRegistarse() {
        theActorInTheSpotlight().attemptsTo(NavegarFormularioRegistro.navegarFormularioRegistro());
    }
}
