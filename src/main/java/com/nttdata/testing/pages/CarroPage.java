package com.nttdata.testing.pages;

import net.serenitybdd.core.annotations.findby.By;
import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;

public class CarroPage extends PageObject {


    //ubicar las filas de la tabla de productos
    public static final Target PRODUCT_ROWS = Target.the("filas de productos en el carrito")
            .located(By.cssSelector("#tbodyid > tr"));

    public static final Target BTN_CART = Target
            .the("Boton de carrito de compras")
            .located(By.xpath("//*[@id=\"cartur\"]"));
    public static final Target BTN_PLACE_ORDER = Target
            .the("Boton para Realizar pedido")
            .located(By.xpath("//*[@id=\"page-wrapper\"]/div/div[2]/button"));
    public static final Target INP_NAME = Target
            .the("Input para ingresar el nombre")
            .located(By.xpath("//*[@id=\"name\"]"));
    public static final Target INP_COUNTRY = Target
            .the("Input para ingresar el pais")
            .located(By.id("country"));
    public static final Target INP_CITY = Target
            .the("Input para ingresar la ciudad")
            .located(By.id("city"));

    public static final Target INP_CREDIT_CARD = Target
            .the("Input para ingresar la tarjeta de credito")
            .located(By.id("card"));

    public static final Target INP_MONTH = Target
            .the("Input para ingresar el mes de vencimiento")
            .located(By.id("month"));

    public static final Target INP_YEAR = Target
            .the("Input para ingresar el ano de vencimiento")
            .located(By.id("year"));

    public static final Target BTN_PURCHASE = Target
            .the("Boton para realizar la compra")
            .located(By.xpath("//*[@id=\"orderModal\"]/div/div/div[3]/button[2]"));

    public static final Target TEXT_PURCHASE = Target
            .the("Texto de confirmacion de compra realizada")
            .located(By.xpath("/html/body/div[10]/h2"));
}
