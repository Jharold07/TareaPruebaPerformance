package com.nttdata.stepDefinitions;

import com.nttdata.testing.pages.HomePage;
import com.nttdata.testing.questions.AlertQuestion;
import com.nttdata.testing.tasks.NavegarA;
import com.nttdata.testing.tasks.RegisterUser;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actions.Click;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static org.hamcrest.Matchers.equalTo;


public class RegisterStepDefinition {


    @Given("el {actor} esta en la pagina de inicio")
    public void elActorEstaEnLaPaginaDeInicio(Actor actor) {
        actor.attemptsTo(NavegarA.home());
    }

    @And("selecciona el boton de registrarse")
    public void seleccionaElBotonDeRegistrarse() {
        theActorInTheSpotlight().attemptsTo(Click.on(HomePage.BTN_SIGN_UP));
    }

    @When("se registra ingresando {string} {string}")
    public void seRegistraIngresando(String username, String password) {
        theActorInTheSpotlight().attemptsTo(RegisterUser.withData(username,password));
    }

    @Then("se realiza el resgistro de manera exitosa")
    public void seRealizaElResgistroDeManeraExitosa() {
        theActorInTheSpotlight().should(seeThat(AlertQuestion.textoMessage(),equalTo("Sign up successful."))
                );
    }
}
