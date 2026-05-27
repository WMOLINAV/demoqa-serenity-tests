package com.demoqa.automation.tasks;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import com.demoqa.automation.ui.PaginaTextBox;

public class ClickSubmitTask implements Task {

    @Override
    public <T extends Actor> void performAs(T actor) {

        actor.attemptsTo(
                Click.on(PaginaTextBox.BOTON_SUBMIT)
        );
    }

    public static ClickSubmitTask enFormulario() {
        return Tasks.instrumented(ClickSubmitTask.class);
    }
}
