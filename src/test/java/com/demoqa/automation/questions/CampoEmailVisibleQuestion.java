package com.demoqa.automation.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import com.demoqa.automation.ui.PaginaTextBox;

public class CampoEmailVisibleQuestion implements Question<Boolean> {

    @Override
    public Boolean answeredBy(Actor actor) {
        return PaginaTextBox.INPUT_EMAIL
                .resolveFor(actor)
                .isVisible();
    }

    public static CampoEmailVisibleQuestion esVisible() {
        return new CampoEmailVisibleQuestion();
    }
}
