package com.demoqa.automation.questions;

import com.demoqa.automation.ui.PaginaTextBox;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

public class TextBoxPageVisibleV2Question implements Question<Boolean> {

    @Override
    public Boolean answeredBy(Actor actor) {

        boolean tituloVisible = PaginaTextBox.TITULO
                .resolveFor(actor)
                .isVisible();

        boolean formularioVisible = PaginaTextBox.FORMULARIO
                .resolveFor(actor)
                .isVisible();

        return tituloVisible && formularioVisible;
    }

    public static TextBoxPageVisibleV2Question esVisible() {
        return new TextBoxPageVisibleV2Question();
    }
}

