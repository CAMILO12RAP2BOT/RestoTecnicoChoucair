package com.choucair.interactions;

import com.choucair.models.Producto;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;

import static com.choucair.userinterface.PaginaPrincipalDemoWebShop.LINK_COMPUTADORAS;
import static com.choucair.userinterface.PaginaPrincipalDemoWebShop.LINK_COMPUTADORAS_ACCESORIOS;
import static com.choucair.userinterface.PaginaPrincipalDemoWebShop.LINK_COMPUTADORAS_ESCRITORIO;
import static com.choucair.userinterface.PaginaPrincipalDemoWebShop.LINK_COMPUTADORAS_PORTATIL;
import static com.choucair.userinterface.PaginaPrincipalDemoWebShop.LINK_DESCARGAS_DIGITALES;
import static com.choucair.userinterface.PaginaPrincipalDemoWebShop.LINK_ELECTRONICOS;
import static com.choucair.userinterface.PaginaPrincipalDemoWebShop.LINK_ELECTRONICOS_CAMARAS;
import static com.choucair.userinterface.PaginaPrincipalDemoWebShop.LINK_ELECTRONICOS_CELULARES;
import static com.choucair.userinterface.PaginaPrincipalDemoWebShop.LINK_JOYAS;
import static com.choucair.userinterface.PaginaPrincipalDemoWebShop.LINK_LIBROS;
import static com.choucair.userinterface.PaginaPrincipalDemoWebShop.LINK_TARJETAS_REGALO;
import static com.choucair.userinterface.PaginaPrincipalDemoWebShop.LINK_VESTIMENTA;

public class NavegarCategoriaProductos implements Interaction {

    Producto producto = new Producto();
    @Override
    public <T extends Actor> void performAs(T actor) {
        System.out.printf("El producto a comprar es de la categoria: %s y subcategoria: %s", producto.getCategoria(), producto.getSubcategoria());
        switch (producto.getCategoria()){
            case "Books":
                actor.attemptsTo(
                        Click.on(LINK_LIBROS)
                );
                break;
            case "Computers":
                actor.attemptsTo(
                        Click.on(LINK_COMPUTADORAS)
                );
                switch (producto.getSubcategoria()){
                    case "Desktops":
                        actor.attemptsTo(
                                Click.on(LINK_COMPUTADORAS_ESCRITORIO)
                        );
                        break;
                    case "Notebooks":
                        actor.attemptsTo(
                                Click.on(LINK_COMPUTADORAS_PORTATIL)
                        );
                        break;
                    case "Accessories":
                        actor.attemptsTo(
                                Click.on(LINK_COMPUTADORAS_ACCESORIOS)
                        );
                        break;
                }
                break;
            case "Electronics":
                actor.attemptsTo(
                        Click.on(LINK_ELECTRONICOS)
                );
                switch (producto.getSubcategoria()){
                    case "Camera, photo":
                        actor.attemptsTo(
                                Click.on(LINK_ELECTRONICOS_CAMARAS)
                        );
                        break;
                    case "Cell phones":
                        actor.attemptsTo(
                                Click.on(LINK_ELECTRONICOS_CELULARES)
                        );
                        break;
                }
                break;
            case "Apparel & Shoes":
                actor.attemptsTo(
                        Click.on(LINK_VESTIMENTA)
                );
                break;
            case "Digital downloads":
                actor.attemptsTo(
                        Click.on(LINK_DESCARGAS_DIGITALES)
                );
                break;
            case "Jewelry":
                actor.attemptsTo(
                        Click.on(LINK_JOYAS)
                );
                break;
            case "Gift Cards":
                actor.attemptsTo(
                        Click.on(LINK_TARJETAS_REGALO)
                );
                break;
        }
    }
    public static NavegarCategoriaProductos navegarCategoriaProductos() {
        return Tasks.instrumented(NavegarCategoriaProductos.class);
    }
}
