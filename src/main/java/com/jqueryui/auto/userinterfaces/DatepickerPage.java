package com.jqueryui.auto.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class DatepickerPage {
    public static final Target DATEPICKER = Target.the("Opción Datepicker")
            .located(By.xpath("//a[text()='Datepicker']"));

    public static final Target IFRAME = Target.the("iframe del calendario")
            .located(By.cssSelector(".demo-frame"));

    public static final Target DATE = Target.the("campo de selección de fecha")
            .located(By.id("datepicker"));

    public static final Target BOTON_SIGUIENTE_MES = Target.the("botón siguiente mes")
            .located(By.cssSelector(".ui-datepicker-next"));
}
