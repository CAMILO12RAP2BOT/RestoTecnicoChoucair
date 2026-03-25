package com.choucair.stepdefinitions;

import com.choucair.interactions.NavegarCategoriaProductos;
import com.choucair.interactions.NavegarInicioSesion;
import com.choucair.tasks.AbrirPaginaPrincipal;
import com.choucair.tasks.IniciarSesion;
import io.cucumber.java.Before;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Y;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class NavegarPaginaInicialStepDefinition {

    @Before
    public void configuracionInicial(){
        OnStage.setTheStage(new OnlineCast());
        OnStage.theActorCalled("Camilo Andres Amaya Granados");
    }

    @Dado("que el usuario está en la página de inicio de Demo Web Shop")
    public void queElUsuarioEstaEnLaPaginaDeInicioDeDemoWebShop() {
        theActorInTheSpotlight().wasAbleTo(AbrirPaginaPrincipal.abrirPaginaPrincipal());
    }

    @Y("el usuario selecciona el tipo de producto a comprar")
    public void elUsuarioSeleccionaElTipoDeProductoAComprar(){
        theActorInTheSpotlight().attemptsTo(NavegarCategoriaProductos.navegarCategoriaProductos());
    }

    @Y("el usuario inicia sesión con su cuenta")
    public void elUsuarioIniciaSesionConSuCuenta() {
        theActorInTheSpotlight().attemptsTo(NavegarInicioSesion.navegarInicioSesion(),
                IniciarSesion.iniciarSesion());
    }
}
