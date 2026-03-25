package com.choucair.models;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;
import java.io.IOException;


public class Sesion {

    private String correo;
    private String contrasenia;

    public Sesion() {
        String rutaArchivo = "src/test/resources/usuario_registrado.json";
        File archivo = new File(rutaArchivo);
        ObjectMapper mapper = new ObjectMapper();
        mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
        try {
        Sesion datos = mapper.readValue(archivo, Sesion.class);
        this.correo = datos.getCorreo();
        this.contrasenia = datos.getContrasenia();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public String getCorreo() {
        return correo;
    }

    public String getContrasenia() {
        return contrasenia;
    }
}
