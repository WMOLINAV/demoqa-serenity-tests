package com.demoqa.automation.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import com.demoqa.automation.ui.PaginaTextBox;

public class FormularioTextBoxVisibleQuestion implements Question<Boolean> {

    @Override
    public Boolean answeredBy(Actor actor) {
        return PaginaTextBox.INPUT_FULL_NAME
                .resolveFor(actor)
                .isVisible();
    }

    public static FormularioTextBoxVisibleQuestion esVisible() {
        return new FormularioTextBoxVisibleQuestion();
    }
}
