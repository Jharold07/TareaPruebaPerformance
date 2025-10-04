package com.nttdata.stepDefinitions;

import com.nttdata.testing.pages.HomePage;
import com.nttdata.testing.questions.LoginQuestion;
import com.nttdata.testing.tasks.LoginUser;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static org.hamcrest.Matchers.equalTo;

public class LoginStepDefinition {
    @And("selecciona el boton de Login")
    public void seleccionaElBotonDeLogin() {
        theActorInTheSpotlight().attemptsTo(Click.on(HomePage.BTN_SIGN_IN));
    }

    @When("se logea con los datos {string} {string}")
    public void seLogeaConLosDatos(String username, String password) {
        theActorInTheSpotlight().attemptsTo(LoginUser.withData(username, password));
    }

    @Then("se realiza el login de manera exitosa")
    public void seRealizaElLoginDeManeraExitosa() {
        theActorInTheSpotlight().attemptsTo(WaitUntil.the(HomePage.BTN_LOG_OUT,isVisible()).forNoMoreThan(30).seconds());
        theActorInTheSpotlight().should(seeThat(LoginQuestion.visibleEn(HomePage.BTN_LOG_OUT),equalTo("Log out")));
    }
}
