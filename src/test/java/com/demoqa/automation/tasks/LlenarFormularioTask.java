package com.demoqa.automation.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Enter;
import com.demoqa.automation.ui.PaginaTextBox;

public class LlenarFormularioTask implements Task {

    private final String nombre;
    private final String email;
    private final String direccionActual;
    private final String direccionPermanente;

    public LlenarFormularioTask(String nombre, String email,
                                String direccionActual, String direccionPermanente) {
        this.nombre = nombre;
        this.email = email;
        this.direccionActual = direccionActual;
        this.direccionPermanente = direccionPermanente;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        actor.attemptsTo(

                Enter.theValue(nombre)
                        .into(PaginaTextBox.INPUT_FULL_NAME),

                Enter.theValue(email)
                        .into(PaginaTextBox.INPUT_EMAIL),

                Enter.theValue(direccionActual)
                        .into(PaginaTextBox.INPUT_CURRENT_ADDRESS),

                Enter.theValue(direccionPermanente)
                        .into(PaginaTextBox.INPUT_PERMANENT_ADDRESS)
        );
    }

    public static LlenarFormularioTask conDatos(String nombre, String email,
                                                String direccionActual, String direccionPermanente) {

        return Tasks.instrumented(LlenarFormularioTask.class,
                nombre, email, direccionActual, direccionPermanente);
    }
}