package com.nttdata.testing.pages;

import net.serenitybdd.annotations.DefaultUrl;
import net.serenitybdd.core.annotations.findby.By;
import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;

@DefaultUrl("https://www.demoblaze.com/")
public class HomePage extends PageObject {

    public static final Target BTN_SIGN_UP = Target
            .the("Btn para Registrar usuario")
            .located(By.id("signin2"));

    public static final Target BTN_SIGN_IN = Target
            .the("Btn para iniciar sesion")
            .located(By.id("login2"));

    public static final Target BTN_LOG_OUT = Target
            .the("BTN para salir de la sesion")
            .located(By.id("logout2"));
}
