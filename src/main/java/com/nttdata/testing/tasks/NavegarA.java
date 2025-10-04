package com.nttdata.testing.tasks;

import com.nttdata.testing.pages.HomePage;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Open;

public class NavegarA {

    public static Performable home(){
        return Task.where("navega a la pagina de home",
                        Open.browserOn().the(HomePage.class));
 }
}
