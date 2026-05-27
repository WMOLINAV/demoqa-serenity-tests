
package com.demoqa.automation.questions;

import com.demoqa.automation.ui.PaginaTextBox;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

public class CheckBoxHabilitadoQuestion implements Question<Boolean> {

    public static CheckBoxHabilitadoQuestion estaDisponible() {
        return new CheckBoxHabilitadoQuestion();
    }

    @Override
    public Boolean answeredBy(Actor actor) {

        return PaginaTextBox.OPCION_CHECK_BOX
                .resolveFor(actor)
                .isVisible();
    }
}
