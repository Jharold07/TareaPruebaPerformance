package com.nttdata.testing.tasks;

import com.nttdata.testing.pages.LoginPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;

public class LoginUser implements Task {

    private final String username;
    private final String password;

    public LoginUser(String username, String password){
        this.username = username;
        this.password = password;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Enter.theValue(username).into(LoginPage.INP_USERNAME),
                Enter.theValue(password).into(LoginPage.INP_PASSWORD),
                Click.on(LoginPage.BTN_LOGIN)
        );
    }

    public static Performable withData(String username, String password){
        return new LoginUser(username, password);
    }
}
