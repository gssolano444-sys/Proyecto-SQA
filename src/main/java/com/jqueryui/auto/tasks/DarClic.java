package com.jqueryui.auto.tasks;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.targets.Target;

public class DarClic {
    public static Performable eleOpcion(Target target) {
        return Task.where("{0} da clic en " + target.getName(),
                Click.on(target)
        );
    }
}
