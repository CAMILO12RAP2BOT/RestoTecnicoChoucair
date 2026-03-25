package com.choucair.models;

import com.github.javafaker.Faker;

public class Usuario {

    private String genero;
    private String nombre;
    private String apellido;
    private String correo;
    private String contrasenia;

    Faker faker = new Faker();

    public Usuario() {
        this.genero = faker.demographic().sex();
        this.nombre = faker.name().firstName();
        this.apellido = faker.name().lastName();
        this.correo = "camiloamaya" + faker.internet().emailAddress();
        this.contrasenia = faker.internet().password();
    }

    public String getGenero() {
        return genero;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public String getCorreo() {
        return correo;
    }

    public String getContrasenia() {
        return contrasenia;
    }

}
