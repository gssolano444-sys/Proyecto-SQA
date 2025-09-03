package com.jqueryui.auto.tasks;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Scroll;
import net.serenitybdd.screenplay.targets.Target;

public class DesplazarPagina {
    public static Performable hastaVisualizar(Target target) {
        return Task.where("{0} desplaza hasta " + target.getName(),
                Scroll.to(target)
        );
    }
}

