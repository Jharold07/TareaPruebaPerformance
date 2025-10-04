package com.nttdata.testing.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.targets.Target;

public class ValidarCompraQuestion implements Question<String> {
    private final Target item;

    public ValidarCompraQuestion(Target item){
        this.item = item;
    }

    public static ValidarCompraQuestion ObtenerTextoCompra(Target item){
        return new ValidarCompraQuestion(item);
    }

    @Override
    public String answeredBy(Actor actor) {
        return Text
                .of(item)
                .answeredBy(actor);
    }
}
