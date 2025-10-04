package com.nttdata.testing.questions;


import com.nttdata.testing.pages.CarroPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

public class ValidarCarritoVacio implements Question<Boolean> {

    @Override
    public Boolean answeredBy(Actor actor) {
        // Verifica si NO hay productos en el carrito
        return CarroPage.PRODUCT_ROWS.resolveAllFor(actor).isEmpty();
    }

    public static ValidarCarritoVacio esVacio() {
        return new ValidarCarritoVacio();
    }
}