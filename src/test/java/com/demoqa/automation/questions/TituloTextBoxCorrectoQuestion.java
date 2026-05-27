package com.demoqa.automation.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import com.demoqa.automation.ui.PaginaTextBox;

public class TituloTextBoxCorrectoQuestion implements Question<String> {

    @Override
    public String answeredBy(Actor actor) {
        return Text.of(PaginaTextBox.TITULO).answeredBy(actor);
    }

    public static TituloTextBoxCorrectoQuestion valor() {
        return new TituloTextBoxCorrectoQuestion();
    }
}
