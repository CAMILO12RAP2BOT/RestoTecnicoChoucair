package com.choucair.stepdefinitions;

import com.choucair.models.Direccion;
import com.choucair.tasks.ConfirmarDireccion;
import com.choucair.tasks.ConfirmarEnvio;
import com.choucair.tasks.LlenarDireccion;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.es.Cuando;

import java.util.List;
import java.util.Map;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class LlenarDatosCarritoCompra {

    @Cuando("el usuario ingresa la dirección de envío")
    public void elUsuarioIngresaLaDireccionDeEnvio(DataTable datosTabla) {
        List<Map<String, String>> datos = datosTabla.asMaps(String.class, String.class);
        Direccion direccion = new Direccion(
                datos.get(0).get("compania"),
                datos.get(0).get("pais"),
                datos.get(0).get("ciudad")
        );
        theActorInTheSpotlight().attemptsTo(LlenarDireccion.llenarDireccion(direccion),
                ConfirmarDireccion.confirmarDireccion(),
                ConfirmarEnvio.confirmarEnvio());
    }
}
