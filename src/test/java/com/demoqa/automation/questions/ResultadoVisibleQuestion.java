package com.demoqa.automation.questions;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import com.demoqa.automation.ui.PaginaTextBox;

public class ResultadoVisibleQuestion implements Question<Boolean> {

    @Override
    public Boolean answeredBy(Actor actor) {
        return PaginaTextBox.RESULTADO
                .resolveFor(actor)
                .isVisible();
    }

    public static ResultadoVisibleQuestion esVisible() {
        return new ResultadoVisibleQuestion();
    }
}
