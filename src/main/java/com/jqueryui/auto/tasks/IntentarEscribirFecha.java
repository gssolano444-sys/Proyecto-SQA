package com.jqueryui.auto.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Enter;

import static com.jqueryui.auto.userinterfaces.DatepickerPage.DATE;
import static net.serenitybdd.screenplay.Tasks.instrumented;

public class IntentarEscribirFecha implements Task {

    private final String fecha;

    public IntentarEscribirFecha(String fecha) {
        this.fecha = fecha;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Enter.theValue(fecha).into(DATE)
        );
    }

    public static IntentarEscribirFecha enCampo(String fecha) {
        return instrumented(IntentarEscribirFecha.class, fecha);
    }
}
