package com.demoqa.automation.stepdefinitions;

import com.demoqa.automation.questions.*;
import com.demoqa.automation.tasks.AbrirPaginaElementsTask;
import com.demoqa.automation.tasks.AbrirPaginaTextBoxTask;
import com.demoqa.automation.tasks.ClickSubmitTask;
import com.demoqa.automation.tasks.LlenarFormularioTask;
import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;

import java.util.concurrent.CompletionStage;

import static org.hamcrest.Matchers.is;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;

public class TextBoxV2Steps {

    @Before
    public void configurarEscenario() {

        OnStage.setTheStage(new OnlineCast());
        OnStage.theActorCalled("Wilson");
    }


    @Given("que el usuario navega a la sección Text Box V2 de DemoQA")
    public void usuarioNavegaATextBox() {

        OnStage.theActorInTheSpotlight().attemptsTo(
                AbrirPaginaTextBoxTask.enDemoQA()
        );
    }
    @When("la página finaliza su carga v2")
    public void laPaginaFinalizaSuCarga() {
        // paso conceptual, sin acción técnica ✅
    }

    @Then("el título Text Box y el formulario principal deben estar visibles v2")
    public void validarPantalla( ) {

        OnStage.theActorInTheSpotlight().should(
                seeThat(
                        TextBoxPageVisibleV2Question.esVisible(),
                        is(true)
                )
        );
    }

    @Given("que el usuario se encuentra en la página Elements de DemoQA v2")
    public void usuarioNavegaaElemets () {
       /* OnStage.theActorCalled("Wilson");*/
        OnStage.theActorInTheSpotlight().attemptsTo(
                AbrirPaginaElementsTask.enDemoQA()
        );

    }
    @When("el menú lateral termina de cargar v2")
    public  void    laPaginaElemewtsSeCasrga() {
        // paso conceptual, sin acción técnica ✅
    }

    @Then("la opción Check Box debe estar visible y disponible para hacer clic v2")
    public void    validarPaginaHacerClic () {
        OnStage.theActorInTheSpotlight().should(
                seeThat(
                        CheckBoxHabilitadoQuestion.estaDisponible(),
                        is(true)

                )
        );

    }
    @Given("que el usuario visualiza el formulario Text Box")
    public  void    usuarioVisualizaFormularioTextBox (){
        OnStage.theActorInTheSpotlight().attemptsTo(
                AbrirPaginaTextBoxTask.enDemoQA()
        ) ;
    }
    @When("inspecciona los campos de ingreso de información")

    public void revisarCamposDeIngresoInformacion () {
        OnStage.theActorInTheSpotlight().should(
                seeThat(
                        FormularioTextBoxVisibleQuestion.esVisible(),
                        is(true)
                )
        );
    }

    @Then("el campo Email con placeholder name@example.com debe estar visible y habilitado para interactuar")
    public void campoEmailListoInteractuar () {
        OnStage.theActorInTheSpotlight().should(
                seeThat(
                        CampoEmailHabilitadoQuestion.estaDisponible(),
                        is(true)
                )
        );

    }
    @Given("que el usuario se encuentra en el formulario Text Box")
    public void usuarioSeEncuentreFormularioTextBox (){
        OnStage.theActorInTheSpotlight().attemptsTo(
                AbrirPaginaTextBoxTask.enDemoQA()
        );
    }
    @When("el formulario se muestra completamente")
    public void formularioVisible () {
        OnStage.theActorInTheSpotlight().should(
                seeThat(
                        FormularioTextBoxVisibleQuestion.esVisible(),
                        is(true)
                )

        );
    }
@Then("el botón Submit debe estar visible y habilitado para hacer clic")
    public void botonSubmitListoClic () {
        OnStage.theActorInTheSpotlight().should(
                seeThat(
                        BotonSubmitHabilitadoQuestion.estaDisponible(),
                        is(true)
                )
        );
}
@Given("que el usuario se encuentra en la página Text Box v2")
    public void usuarioSeEncuentreFormularioTextBoxV2 () {
        OnStage.theActorInTheSpotlight().attemptsTo(
                AbrirPaginaTextBoxTask.enDemoQA()
        );
}
@When("el usuario completa el formulario")
    public void usuarioCompletaFormulario() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                LlenarFormularioTask.conDatos(

                        "Wilson",
                        "wilson@test.com",
                        "Direccion actual Quito",
                        "Direccion permanente Quito"

                )
        );
}

@And("hace clic en el botón Submit")
    public void   clicSubmit (){
        OnStage.theActorInTheSpotlight().attemptsTo(
                ClickSubmitTask.enFormulario()
        );
}

@Then("el contenedor con el resumen de la información ingresada debe mostrarse visible")
    public void contenedorVisible () {
        OnStage.theActorInTheSpotlight().should(
                seeThat(
                        ResultadoVisibleQuestion.esVisible(),
                        is(true)

                )
        );
}

}
