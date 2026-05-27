package com.demoqa.automation.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import com.demoqa.automation.ui.PaginaTextBox;

public class BotonSubmitVisibleQuestion implements Question<Boolean> {

    @Override
    public Boolean answeredBy(Actor actor) {
        return PaginaTextBox.BOTON_SUBMIT
                .resolveFor(actor)
                .isVisible();
    }

    public static BotonSubmitVisibleQuestion esVisible() {
        return new BotonSubmitVisibleQuestion();
    }
}