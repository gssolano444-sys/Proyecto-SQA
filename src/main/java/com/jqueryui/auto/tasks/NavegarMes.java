package com.jqueryui.auto.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import static net.serenitybdd.screenplay.Tasks.instrumented;
import static com.jqueryui.auto.userinterfaces.DatepickerPage.*;

public class NavegarMes implements Task {

    @Override
    public <T extends Actor> void performAs(T actor) {
        // Click en el botón "Next" del calendario
        actor.attemptsTo(
                Click.on(BOTON_SIGUIENTE_MES)
        );
    }

    public static NavegarMes siguiente() {
        return instrumented(NavegarMes.class);
    }
}
