package com.nttdata.testing.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.targets.Target;

public class LoginQuestion implements Question<String> {

    private final Target item;

    public LoginQuestion(Target item){
        this.item = item;
    }

    public static LoginQuestion visibleEn(Target item){
        return new LoginQuestion(item);
    }

    @Override
    public String answeredBy(Actor actor) {
        return Text
                .of(item)
                .answeredBy(actor);
    }
}
