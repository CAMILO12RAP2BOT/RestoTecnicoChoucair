package com.choucair.models;

import com.github.javafaker.Faker;

public class Direccion {

    private String compania;
    private String pais;
    private String ciudad;
    private String direccion1;
    private String direccion2;
    private String codigoPostal;
    private String numeroTelefonico;
    private String numeroFax;

    Faker faker = new Faker();

    public Direccion(String compania, String pais, String ciudad) {
        this.compania = compania;
        this.pais = pais;
        this.ciudad = ciudad;
        this.direccion1 = faker.address().streetAddress();
        this.direccion2 = faker.address().streetAddress();
        this.codigoPostal = faker.address().zipCode();
        this.numeroTelefonico = faker.numerify("##########");
        this.numeroFax = faker.numerify("##########");
    }

    public String getCompania() {
        return compania;
    }

    public String getPais() {
        return pais;
    }

    public String getCiudad() {
        return ciudad;
    }

    public String getDireccion1() {
        return direccion1;
    }

    public String getDireccion2() {
        return direccion2;
    }

    public String getCodigoPostal() {
        return codigoPostal;
    }

    public String getNumeroTelefonico() {
        return numeroTelefonico;
    }

    public String getNumeroFax() {
        return numeroFax;
    }
}
