package com.jqueryui.auto.tasks;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Switch;
import net.serenitybdd.screenplay.targets.Target;

public class CambiarIframe {
    public static Performable aCalendario() {
        return Task.where("{0} cambia al iframe del calendario",
                Switch.toFrame(Targets.IFRAME)
        );
    }
}
