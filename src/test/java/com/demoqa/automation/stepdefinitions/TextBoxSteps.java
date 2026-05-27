package com.demoqa.automation.stepdefinitions;
import com.demoqa.automation.questions.*;
import com.demoqa.automation.tasks.AbrirPaginaTextBoxTask;
import com.demoqa.automation.tasks.ClickSubmitTask;
import com.demoqa.automation.tasks.LlenarFormularioTask;
import com.demoqa.automation.ui.PaginaTextBox;
import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
/*import io.cucumber.java.es.*;*/
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.questions.Visibility;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.is;

public class TextBoxSteps {


    // Este método se ejecuta ANTES de cada escenario (@Before = hook de Cucumber)
    // Sirve para preparar el entorno de ejecución del patrón Screenplay

    @Before   //Antes (// Se ejecuta antes de cada escenario (configuración inicial))
    public void configurarEscenario() {

        // OnStage representa el "escenario" donde actúan los actores (usuarios)
        // Aquí inicializamos ese escenario con un conjunto de actores (OnlineCast)

        // OnlineCast = implementación por defecto que gestiona actores en memoria
        // Es obligatorio para usar Screenplay, porque sin esto no hay actor activo

        OnStage.setTheStage(new OnlineCast());  //En ecena-preparar el escenario-nuevo elenco en línea
        // Prepara el escenario de pruebas e inicializa los actores que ejecutarán las acciones

    }

    @Given("que el usuario navega a la sección Text Box de DemoQA") //Dado que (Paso inicial del escenario: define el contexto donde inicia la prueba)
    public void navegarATextBox() { //navegar a Text Box
        OnStage.theActorCalled("Usuario-Cliente");  //el actor llamado (Crea o identifica al actor (usuario) que ejecutará las acciones del test)

        OnStage.theActorInTheSpotlight().attemptsTo(
                AbrirPaginaTextBoxTask.enDemoQA()
        );

    }

    @When("la página termina de cargar completamente")  //cuando
    // Paso intermedio: valida que la página haya cargado correctamente
    public void paginaCargada() {
        OnStage.theActorInTheSpotlight().should(  // Indica que el actor (debe) validar una condición

                seeThat(
                        FormularioTextBoxVisibleQuestion.esVisible(),
                        is(true)
                )
        );


    }

    @Then("el título de la sección {string} debe estar visible")  //entonces
    // Paso final: valida que el resultado esperado se cumpla
    public void validarTitulo(String titulo) {
        // Recibe el texto esperado del Gherkin
        OnStage.theActorInTheSpotlight().should(   // Obtiene el actor activo que realiza la validación
                seeThat(    //  verifier Indica que se debe verificar una condición
                        TituloTextBoxCorrectoQuestion.valor(),
                        is(titulo) // Valida que el texto sea igual al valor esperado
                )
        );

    }

    @And("el formulario con los campos de texto debe ser visible en la pantalla") //Y  (Paso adicional: valida que el formulario esté presente en la página)
    public void validarFormulario() {

        OnStage.theActorInTheSpotlight().should(    // Obtiene el actor activo que realiza la validación
                seeThat(  // Indica que se debe verificar una condición
                        FormularioTextBoxVisibleQuestion.esVisible(),

                        is(true)  //Valida que el elemento sea visible
                )
        );

    }


    @Given("que el usuario se encuentra en la página de Elements de DemoQA")
    public void navegarAElements() {

        OnStage.theActorCalled("Usuario");

        OnStage.theActorInTheSpotlight().attemptsTo(
                AbrirPaginaTextBoxTask.enDemoQA()
        );
    }

    @When("el menú lateral izquierdo esté completamente cargado")
    public void menuCargado() {
        OnStage.theActorInTheSpotlight().should(
                seeThat(
                        MenuLateralVisibleQuestion(),
                        is(true)
                )


        );


    }


    @Then("el botón de la opción {string} debe estar visible")
    public void validarBotonVisible(String opcion) {

        OnStage.theActorInTheSpotlight().should(
                seeThat(
                        CheckBoxVisibleQuestion.esVisible(),
                        is(true)
                )
        );
    }

    @And("la opción {string} debe estar disponible para hacer clic")
    public void validarClick(String opcion) {

        OnStage.theActorInTheSpotlight().should(
                seeThat(
                        CheckBoxHabilitadoQuestion.estaDisponible(),
                        is(true)
                )
        );
    }

    @Given("que el usuario visualiza el formulario de Text Box")
    public void visualizarFormulario() {

        OnStage.theActorCalled("Usuario");
        OnStage.theActorInTheSpotlight().attemptsTo(
                AbrirPaginaTextBoxTask.enDemoQA()
        );
    }

    @When("revisa los campos de entrada de datos")
    public void revisarCampos() {

        OnStage.theActorInTheSpotlight().should(
                seeThat(
                        CampoEmailVisibleQuestion.esVisible(),
                        is(true)
                )
        );
    }
@Then("el campo con el placeholder {string} debe estar visible")
    public void validarPlaceholder (String placeholder) {
        OnStage.theActorInTheSpotlight().should(
                seeThat(
                        PlaceholderEmailCorrectoQuestion.valor(),
                        is(placeholder)
                )
        );

    }

@And("el input de Email debe permitir que el usuario haga clic en él")

    public void validarClickInput ()  {
        OnStage.theActorInTheSpotlight().should(
                seeThat(
                        CampoEmailHabilitadoQuestion.estaDisponible(),
                        is(true)
                )

        );


}

@Given("que el usuario se encuentra al final del formulario de Text Box")
    public void usuarioAlFinalDelFormulario () {
        OnStage.theActorCalled("Usuario") ;
        OnStage.theActorInTheSpotlight().attemptsTo(
                AbrirPaginaTextBoxTask.enDemoQA()
        );
}

@When("el formulario se despliega en su totalidad")
    public void formmmmularioDesplegado () {
        OnStage.theActorInTheSpotlight().should(
                seeThat(
                        FormularioTextBoxVisibleQuestion.esVisible(),
                        is(true)

                )

        );
}
@Then("el botón azul {string} debe estar visible en la parte inferior")
    public void botonVisible (String texto) {
        OnStage.theActorInTheSpotlight().should(
                seeThat(
                        BotonSubmitVisibleQuestion.esVisible(),
                        is(true)
                )
        );
}

@And("el botón {string} debe estar habilitado y ser clicable")
    public void botonClickable (String texto) {
    texto="Wilson";
        OnStage.theActorInTheSpotlight().should(
                seeThat(
                        BotonSubmitHabilitadoQuestion.estaDisponible(),
                        is(true)

                )
        );
}
@Given("que el usuario ha completado los campos del formulario Text Box")
    public void completarFormulario () {

        OnStage.theActorCalled("Usuario");
        OnStage.theActorInTheSpotlight().attemptsTo(
                AbrirPaginaTextBoxTask.enDemoQA()

                LlenarFormularioTask.conDatos(
                        "Wilson",
                        "wmiguel2009@hotmail.co",
                        "Quito",
                        "Ecuador"
                )


        );
}

@When("el usuario hace clic en el botón {string}")
    public void clickSubmit (String boton) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                ClickSubmitTask.enFormulario()

        );
}
@Then("una caja de texto con el resumen de los datos debe volverse visible")
    public void validarResultado () {
        OnStage.theActorInTheSpotlight().should(
                seeThat(
                        ResultadoVisibleQuestion.esVisible(),
                        is(true)
                )

        );
}

}

