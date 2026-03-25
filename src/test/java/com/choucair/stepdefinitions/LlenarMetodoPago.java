package com.choucair.stepdefinitions;

import com.choucair.questions.VerificarMensajeCompra;
import com.choucair.questions.VerificarMensajeCreacionCuentaUsuario;
import com.choucair.tasks.ConfirmarMetodoPago;
import com.choucair.tasks.ConfirmarOrden;
import com.choucair.tasks.LlenarDatosPago;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class LlenarMetodoPago {

    @Y("el usuario selecciona el metodo de pago")
    public void elUsuarioSeleccionaElMetodoDePago() {
       theActorInTheSpotlight().attemptsTo(
               ConfirmarMetodoPago.confirmarMetodoPago()
       );
    }

    @Y("el usuario llena los datos de pago")
    public void elUsuarioLlenaLosDatosDePago() {
        theActorInTheSpotlight().attemptsTo(
                LlenarDatosPago.llenarDatosPago()
        );
    }

    @Y("el usuario confirma la orden de compra")
    public void elUsuarioConfirmaLaOrdenDeCompra() {
        theActorInTheSpotlight().attemptsTo(
                ConfirmarOrden.confirmarOrden()
        );
    }

    @Entonces("el usuario debería ver un mensaje de confirmación de compra exitosa el cual es {string}")
    public void elUsuarioDeberiaVerUnMensajeDeConfirmacionDeCompraExitosaElCualEs(String mensaje) {
        theActorInTheSpotlight().should(seeThat(VerificarMensajeCompra.verificarMensajeCompra(mensaje)));
    }
}
