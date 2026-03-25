package com.choucair.models;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;

public class Pago {

    private String franquisia;
    private String nombre;
    private String numero;
    private String mes;
    private String anio;
    private String cvv;

    public Pago() {
        String rutaArchivo = "src/test/resources/medio_pago.json";
        File archivo = new File(rutaArchivo);
        ObjectMapper mapper = new ObjectMapper();
        mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
        try {
            Pago datos = mapper.readValue(archivo, Pago.class);
            this.franquisia = datos.getFranquisia();
            this.nombre = datos.getNombre();
            this.numero = datos.getNumero();
            this.mes = datos.getMes();
            this.anio = datos.getAnio();
            this.cvv = datos.getCvv();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public String getFranquisia() {
        return franquisia;
    }

    public String getNombre() {
        return nombre;
    }

    public String getNumero() {
        return numero;
    }

    public String getMes() {
        return mes;
    }

    public String getAnio() {
        return anio;
    }

    public String getCvv() {
        return cvv;
    }
}
