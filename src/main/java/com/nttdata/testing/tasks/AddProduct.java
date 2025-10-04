package com.nttdata.testing.tasks;

import com.nttdata.testing.pages.ProductoPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;

public class AddProduct implements Task {
    public AddProduct(){}
    public static Performable newProduct(){
        return new AddProduct();
    }
    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(Click.on(ProductoPage.LNK_PRODUCTO),Click.on(ProductoPage.BTN_ADD_PRODUCT)
        );
    }
}
