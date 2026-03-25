package com.choucair.stepdefinitions;

import com.choucair.questions.VerificarMensajeCreacionCuentaUsuario;
import com.choucair.tasks.RegistrarUsuario;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Entonces;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class LlenarRegistroStepDefinition {

    @Cuando("el usuario ingresa su género, nombre, apellido, correo electrónico, contrasenia y confirma la contrasenia")
    public void elUsuarioIngresaSuGeneroNombreApellidoCorreoElectronicoContraseniaYConfirmaLaContrasenia() {
        theActorInTheSpotlight().attemptsTo(RegistrarUsuario.registrarUsuario());
    }

    @Entonces("el usuario vera el mensaje {string}")
    public void elUsuarioVeraElMensaje(String mensaje) {
        theActorInTheSpotlight().should(seeThat(VerificarMensajeCreacionCuentaUsuario.verificarMensajeCreacionCuentaUsuario(mensaje)));
    }
}
