package com.jqueryui.auto.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Attribute;
import static com.jqueryui.auto.userinterfaces.DatepickerPage.DATE;

public class ValidarCampoBloqueado implements Question<Boolean> {

    @Override
    public Boolean answeredBy(Actor actor) {
        // Verificamos si el campo es readonly
        String atributo = Attribute.of(DATE).named("readonly").answeredBy(actor);
        return atributo != null && atributo.equals("true");
    }

    public static ValidarCampoBloqueado esNoEditable() {
        return new ValidarCampoBloqueado();
    }
}
