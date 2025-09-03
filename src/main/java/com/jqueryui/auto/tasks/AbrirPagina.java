package com.jqueryui.auto.tasks;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Open;

public class AbrirPagina {
    public static Performable abrirPagina(String url) {
        return Task.where("{0} abre la página de JQuery Datepicker",
                Open.url(url)
        );
    }
}
