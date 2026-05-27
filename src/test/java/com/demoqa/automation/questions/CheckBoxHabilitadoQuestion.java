package com.demoqa.automation.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import com.demoqa.automation.ui.PaginaTextBox;

public class CheckBoxHabilitadoQuestion implements Question<Boolean> {

    @Override
    public Boolean answeredBy(Actor actor) {
        return PaginaTextBox.OPCION_CHECK_BOX
                .resolveFor(actor)
                .isEnabled();
    }

    public static CheckBoxHabilitadoQuestion estaDisponible() {
        return new CheckBoxHabilitadoQuestion();
    }
}
