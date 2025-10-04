package com.nttdata.testing.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import org.openqa.selenium.Alert;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AlertQuestion implements Question<String> {

    public static AlertQuestion textoMessage(){
        return new AlertQuestion();
    }

    @Override
    public String answeredBy(Actor actor) {
        WebDriverWait wait = new WebDriverWait(BrowseTheWeb
                .as(actor)
                .getDriver(), Duration.ofSeconds(30));
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        return alert.getText();
    }
}
