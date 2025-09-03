package com.jqueryui.auto.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import org.openqa.selenium.By;

import static net.serenitybdd.screenplay.abilities.BrowseTheWeb.as;

public class FechaMostrada implements Question<String> {

    public static FechaMostrada enCampo() {
        return new FechaMostrada();
    }

    @Override
    public String answeredBy(Actor actor) {
        return as(actor).find(By.id("datepicker")).getValue();
    }
}
