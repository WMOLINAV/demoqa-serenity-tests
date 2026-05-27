package com.demoqa.automation.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import com.demoqa.automation.ui.PaginaTextBox;

public class PlaceholderEmailCorrectoQuestion implements Question<String> {

    @Override
    public String answeredBy(Actor actor) {
        return PaginaTextBox.INPUT_EMAIL
                .resolveFor(actor)
                .getAttribute("placeholder");
    }

    public static PlaceholderEmailCorrectoQuestion valor() {
        return new PlaceholderEmailCorrectoQuestion();
    }
}