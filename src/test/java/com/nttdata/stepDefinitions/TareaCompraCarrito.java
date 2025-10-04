package com.nttdata.stepDefinitions;

import com.nttdata.testing.pages.CarroPage;
import com.nttdata.testing.pages.HomePage;
import com.nttdata.testing.questions.AddProductQuestion;
import com.nttdata.testing.questions.LoginQuestion;
import com.nttdata.testing.questions.ValidarCompraQuestion;
import com.nttdata.testing.tasks.AddProduct;
import com.nttdata.testing.tasks.CompleteForm;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;
import com.nttdata.testing.questions.ValidarCarritoVacio;


import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static org.hamcrest.Matchers.equalTo;

public class TareaCompraCarrito {
    @And("anade el producto al carrito de compras")
    public void anadeElProductoAlCarritoDeCompras() {
        theActorInTheSpotlight().attemptsTo(WaitUntil.the(HomePage.BTN_LOG_OUT,isVisible()).forNoMoreThan(30).seconds());
        theActorInTheSpotlight().should(seeThat(LoginQuestion.visibleEn(HomePage.BTN_LOG_OUT),equalTo("Log out")));
        theActorInTheSpotlight().attemptsTo(AddProduct.newProduct());
    }

    @And("confirma que el producto fue anadido al carrito de compras")
    public void confirmaQueElProductoFueAnadidoAlCarritoDeCompras() {
        theActorInTheSpotlight().should(seeThat(AddProductQuestion.addProductText(), equalTo("Product added.")));
    }

    @And("selecciona el boton de carrito de compras")
    public void seleccionaElBotonDeCarritoDeCompras() {
        theActorInTheSpotlight().attemptsTo(Click.on(CarroPage.BTN_CART));
    }

    @And("selecciona el boton de place Orden")
    public void seleccionaElBotonDePlaceOrden() {
        theActorInTheSpotlight().attemptsTo(WaitUntil.the(CarroPage.BTN_PLACE_ORDER,isVisible()).forNoMoreThan(30).seconds());
        theActorInTheSpotlight().attemptsTo(Click.on(CarroPage.BTN_PLACE_ORDER));
    }

    @And("completa el formulario de compra {string} {string} {string} {string} {string} {string}")
    public void completaElFormularioDeCompra(String name, String country, String city, String card, String month, String year) {
        theActorInTheSpotlight().attemptsTo(CompleteForm.CompleteFormWith(name,country,city,card,month, year));
    }

    @Then("se realiza la compra de forma exitosa")
    public void seRealizaLaCompraDeFormaExitosa() {
        theActorInTheSpotlight().should(seeThat(ValidarCompraQuestion.ObtenerTextoCompra(CarroPage.TEXT_PURCHASE),equalTo("Thank you for your purchase!")));
    }

    //
    @Then("el sistema muestra que no hay productos en el carrito")
    public void elSistemaMuestraQueNoHayProductosEnElCarrito() {
        theActorInTheSpotlight().should(
                seeThat(ValidarCarritoVacio.esVacio(), equalTo(true))
        );
    }

}
