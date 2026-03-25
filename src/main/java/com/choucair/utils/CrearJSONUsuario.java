package com.choucair.utils;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;

import java.io.File;

public class CrearJSONUsuario {

    public void obtenerJSONUsuario(Object usuario){
        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.enable(SerializationFeature.INDENT_OUTPUT);
        try {
            String rutaArchivo = "src/test/resources/usuario_registrado.json";
            File archivo = new File(rutaArchivo);
            objectMapper.writeValue(archivo, usuario);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
