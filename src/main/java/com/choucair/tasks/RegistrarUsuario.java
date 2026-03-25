package com.choucair.tasks;

import com.choucair.models.Usuario;
import com.choucair.utils.CrearJSONUsuario;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;

import static com.choucair.userinterface.PaginaRegistroDemoWebShop.BOTON_REGISTRAR;
import static com.choucair.userinterface.PaginaRegistroDemoWebShop.CAMPO_APELLIDO;
import static com.choucair.userinterface.PaginaRegistroDemoWebShop.CAMPO_CONFIRMACION_CONTRASENIA;
import static com.choucair.userinterface.PaginaRegistroDemoWebShop.CAMPO_CONTRASENIA;
import static com.choucair.userinterface.PaginaRegistroDemoWebShop.CAMPO_CORREO;
import static com.choucair.userinterface.PaginaRegistroDemoWebShop.CAMPO_NOMBRE;
import static com.choucair.userinterface.PaginaRegistroDemoWebShop.RADIO_GENERO_FEMENINO;
import static com.choucair.userinterface.PaginaRegistroDemoWebShop.RADIO_GENERO_MASCULINO;

public class RegistrarUsuario implements Task {

    Usuario usuario = new Usuario();
    @Override
    public <T extends Actor> void performAs(T actor) {
        if (usuario.getGenero().equals("Male")){
            actor.attemptsTo(
                    Click.on(RADIO_GENERO_MASCULINO),
                    Enter.theValue(usuario.getNombre()).into(CAMPO_NOMBRE),
                    Enter.theValue(usuario.getApellido()).into(CAMPO_APELLIDO),
                    Enter.theValue(usuario.getCorreo()).into(CAMPO_CORREO),
                    Enter.theValue(usuario.getContrasenia()).into(CAMPO_CONTRASENIA),
                    Enter.theValue(usuario.getContrasenia()).into(CAMPO_CONFIRMACION_CONTRASENIA),
                    Click.on(BOTON_REGISTRAR)
            );
        } else {
            actor.attemptsTo(
                    Click.on(RADIO_GENERO_FEMENINO),
                    Enter.theValue(usuario.getNombre()).into(CAMPO_NOMBRE),
                    Enter.theValue(usuario.getApellido()).into(CAMPO_APELLIDO),
                    Enter.theValue(usuario.getCorreo()).into(CAMPO_CORREO),
                    Enter.theValue(usuario.getContrasenia()).into(CAMPO_CONTRASENIA),
                    Enter.theValue(usuario.getContrasenia()).into(CAMPO_CONFIRMACION_CONTRASENIA),
                    Click.on(BOTON_REGISTRAR)
            );
        }
        CrearJSONUsuario crearJSONUsuario = new CrearJSONUsuario();
        crearJSONUsuario.obtenerJSONUsuario(usuario);
    }

    public static RegistrarUsuario registrarUsuario() {
        return Tasks.instrumented(RegistrarUsuario.class);
    }
}
