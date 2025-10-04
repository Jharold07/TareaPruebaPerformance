package com.nttdata.testing.tasks;

import com.nttdata.testing.pages.CarroPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;

public class CompleteForm implements Task {
    private final String name, country, city,card,month,year;
    public CompleteForm(String name,String country,String city,String card,String month,String year){
        this.name = name;
        this.country = country;
        this.city = city;
        this.card = card;
        this.month = month;
        this.year = year;
    }

    public static Performable CompleteFormWith(String name,String country,String city,String card,String month,String year){
        return new CompleteForm(name, country, city,card,month,year);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Enter.theValue(name).into(CarroPage.INP_NAME),
                Enter.theValue(country).into(CarroPage.INP_COUNTRY),
                Enter.theValue(city).into(CarroPage.INP_CITY),
                Enter.theValue(card).into(CarroPage.INP_CREDIT_CARD),
                Enter.theValue(month).into(CarroPage.INP_MONTH),
                Enter.theValue(year).into(CarroPage.INP_YEAR),
                Click.on(CarroPage.BTN_PURCHASE)
        );
    }
}
