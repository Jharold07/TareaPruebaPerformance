package com.nttdata.testing.pages;

import net.serenitybdd.core.annotations.findby.By;
import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;

public class ProductoPage extends PageObject {
    public static final Target LNK_PRODUCTO = Target.the("Link para ir al producto").located(By.xpath("//*[@id=\"tbodyid\"]/div[1]/div/div/h4/a"));
    public static final Target BTN_ADD_PRODUCT = Target.the("Boton para agregar el producto").located(By.xpath("//*[@id=\"tbodyid\"]/div[2]/div/a"));

}
