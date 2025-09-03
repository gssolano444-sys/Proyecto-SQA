package com.jqueryui.auto.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import org.openqa.selenium.By;
import net.serenitybdd.screenplay.targets.Target;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class SeleccionarDia implements Task {

    private final int dia;

    public SeleccionarDia(int dia) {
        this.dia = dia;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        Target DIA_CALENDARIO = Target.the("día del calendario")
                .located(By.xpath("//a[text()='" + dia + "']"));

        actor.attemptsTo(
                Click.on(DIA_CALENDARIO)
        );
    }

    public static SeleccionarDia delCalendario(int dia) {
        return instrumented(SeleccionarDia.class, dia);
    }
}
