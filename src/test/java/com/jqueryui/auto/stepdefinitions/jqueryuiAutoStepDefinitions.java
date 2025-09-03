package com.jqueryui.auto.stepdefinitions;

import com.jqueryui.auto.questions.CampoEditable;
import com.jqueryui.auto.questions.FechaMostrada;
import com.jqueryui.auto.tasks.*;
import io.cucumber.java.Before;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;
import net.serenitybdd.annotations.Managed;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.thucydides.model.environment.SystemEnvironmentVariables;
import net.thucydides.model.util.EnvironmentVariables;
import org.openqa.selenium.WebDriver;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorCalled;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.is;

public class jqueryuiAutoStepDefinitions {

    String jQueryUiUrl;

    @Managed(uniqueSession = true)
    WebDriver driver;

    @Before
    public void setUp() {
        OnStage.setTheStage(new OnlineCast());
        EnvironmentVariables environmentVariables = SystemEnvironmentVariables.createEnvironmentVariables();
        jQueryUiUrl = environmentVariables.getProperty("env.baseurl");
        theActorCalled("Testing").can(BrowseTheWeb.with(driver));
    }

    // ===== Antecedentes =====
    @Dado("que me encuentro en la pagina principal de JQuery Datepicker")
    public void abrirPaginaPrincipal() {
        theActorInTheSpotlight().wasAbleTo(AbrirPagina.abrirPagina(jQueryUiUrl));
        theActorInTheSpotlight().wasAbleTo(DesplazarPagina.hastaVisualizar(Targets.DATEPICKER));
        theActorInTheSpotlight().wasAbleTo(DarClic.eleOpcion(Targets.DATEPICKER));
    }

    @Dado("que cambio al iframe donde se encuentra el calendario")
    public void cambiarAIframeDelCalendario() {
        theActorInTheSpotlight().wasAbleTo(CambiarIframe.aCalendario());
    }

    // ===== Escenario 1 =====
    @Cuando("doy clic en el campo de seleccion de fecha")
    public void clicEnCampoSeleccionFecha() {
        theActorInTheSpotlight().wasAbleTo(DarClic.eleOpcion(Targets.DATE));
    }

    @Y("que selecciono el dia {int} del mes actual")
    public void seleccionarDiaDelMesActual(Integer dia) {
        theActorInTheSpotlight().wasAbleTo(DiaActual.enCalendario(dia));
    }

    @Entonces("verifico que la fecha seleccionada aparece en el campo de texto")
    public void verificarFechaEnCampo() {
        theActorInTheSpotlight().should(
                seeThat(FechaMostrada.enCampo(), containsString("15"))
        );
    }

    // ===== Escenario 2 =====
    @Cuando("navego hasta el proximo mes")
    public void navegarAlProximoMes() {
        theActorInTheSpotlight().wasAbleTo(NavegarMes.siguiente());
    }

    // ===== Escenario 3 =====
    @Cuando("intento ingresar una fecha manualmente en el campo de texto")
    public void intentoEscribirFechaManual() {
        // En este caso no necesitamos hacer nada, solo validar después
    }

    @Entonces("no se permite la edicion manual y que solo es posible seleccionar una fecha desde el calendario")
    public void validarQueNoPermiteEdicionManual() {
        theActorInTheSpotlight().should(
                seeThat(CampoEditable.estaBloqueado(), is(true))
        );
    }
}
// ===== Escenario 2 =====
@Cuando("navego hasta el proximo mes")
public void navegarAlProximoMes() {
    theActorInTheSpotlight().attemptsTo(NavegarMes.siguiente());
}

@Y("selecciono el dia {int} del mes proximo")
public void seleccionarDiaDelProximoMes(Integer dia) {
    theActorInTheSpotlight().attemptsTo(SeleccionarDia.delCalendario(dia));
}
// ===== Escenario 3 =====
@Cuando("intento ingresar una fecha manualmente en el campo de texto")
public void intentoEscribirFechaManual() {
    theActorInTheSpotlight().attemptsTo(IntentarEscribirFecha.enCampo("10/10/2025"));
}

@Entonces("no se permite la edicion manual y que solo es posible seleccionar una fecha desde el calendario")
public void validarQueNoPermiteEdicionManual() {
    theActorInTheSpotlight().should(
            seeThat("El campo está bloqueado",
                    ValidarCampoBloqueado.esNoEditable(),
                    equalTo(true))
    );
}
