package com.jqueryui.auto.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import org.openqa.selenium.By;

import static net.serenitybdd.screenplay.abilities.BrowseTheWeb.as;

public class CampoEditable implements Question<Boolean> {

    @Override
    public Boolean answeredBy(Actor actor) {
        String atributo = as(actor).find(By.id("datepicker")).getAttribute("readonly");
        return atributo != null; // si tiene readonly → no editable
    }

    public static CampoEditable estaBloqueado() {
        return new CampoEditable();
    }
}
