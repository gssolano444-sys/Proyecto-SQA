package com.jqueryui.auto.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import org.openqa.selenium.By;

public class DiaActual implements Task {

    private final int dia;

    public DiaActual(int dia) {
        this.dia = dia;
    }

    public static Performable enCalendario(int dia) {
        return Tasks.instrumented(DiaActual.class, dia);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(By.xpath("//a[text()='" + dia + "']"))
        );
    }
}
