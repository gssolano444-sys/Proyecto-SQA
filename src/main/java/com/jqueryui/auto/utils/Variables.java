package com.jqueryui.auto.utils;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class Variables {
    public final static Target DATEPICKER = Target.the(
                    "DATEPICKER URL")
            .located(
                    By.xpath("//*[contains(text(),'Datepicker')]")
            );
    public final static Target DATE = Target.the(
            "Calendario")
            .located(
                    By.xpath("//p[contains(text(), 'Date:')]")
            );
    public final static Target IFRAME = Target.the(
                    "Calendario")
            .located(
                    By.xpath("//*[contains(@class, 'demo-frame')]")
            );

}
