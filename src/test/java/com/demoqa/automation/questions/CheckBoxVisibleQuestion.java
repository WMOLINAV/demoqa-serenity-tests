package com.demoqa.automation.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import com.demoqa.automation.ui.PaginaTextBox;

public class CheckBoxVisibleQuestion implements Question<Boolean> {

    @Override
    public Boolean answeredBy(Actor actor) {
        return PaginaTextBox.OPCION_CHECK_BOX
                .resolveFor(actor)
                .isVisible();
    }

    public static CheckBoxVisibleQuestion esVisible() {
        return new CheckBoxVisibleQuestion();
    }
}