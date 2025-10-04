package com.nttdata.testing.pages;

import net.serenitybdd.core.annotations.findby.By;
import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;

public class RegisterPage extends PageObject {

    public static final Target INP_USERNAME = Target
            .the("Campo de Texto para el username")
            .located(By.id("sign-username"));

    public static final Target INP_PASSWORD = Target
            .the("Campo de Texto para el password")
            .located(By.id("sign-password"));

    public static final Target BTN_SIGN_UP = Target
            .the("Btn para registrar nuevo usuario")
            .located(By.xpath("//*[@id=\"signInModal\"]/div/div/div[3]/button[2]"));

}
