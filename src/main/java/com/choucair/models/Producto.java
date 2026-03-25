package com.choucair.models;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

public class Producto {

    private String categoria;
    private String subcategoria;

    private static final Map<String, List<String>> OPCIONES = new HashMap<>() {{
        put("Books", Collections.emptyList());
        put("Computers", Arrays.asList("Notebooks"));
    }};

    public Producto() {
        Random random = new Random();
        List<String> LLAVES = new ArrayList<>(OPCIONES.keySet());
        this.categoria = LLAVES.get(random.nextInt(LLAVES.size()));
        List<String> subs = OPCIONES.get(this.categoria);
        if (!subs.isEmpty()) {
            this.subcategoria = subs.get(random.nextInt(subs.size()));
        } else {
            this.subcategoria = "No aplica";
        }
    }

    public String getCategoria() {
        return categoria;
    }

    public String getSubcategoria() {
        return subcategoria;
    }
}
