package com.demoqa.automation.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Open;

public class AbrirPaginaElementsTask implements Task {

    public static AbrirPaginaElementsTask enDemoQA() {
        return Tasks.instrumented(AbrirPaginaElementsTask.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        actor.attemptsTo(
                Open.url("https://demoqa.com/elements")
        );
    }
}
