package com.nttdata.testing.tasks;

import com.nttdata.testing.pages.RegisterPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;

public class RegisterUser implements Task {

    private final String username;
    private final String password;

    public RegisterUser(String username, String password) {
        this.username = username;
        this.password = password;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Enter.theValue(username).into(RegisterPage.INP_USERNAME),
                Enter.theValue(password).into(RegisterPage.INP_PASSWORD),
                Click.on(RegisterPage.BTN_SIGN_UP)
        );
    }

    public static Performable withData(String username, String password){
        return new RegisterUser(username,password);
    }

}
