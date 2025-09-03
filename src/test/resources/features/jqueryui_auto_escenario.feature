# language: es

@Escenario1
Característica:Reserva de una cita seleccionando una fecha en el calendario
  Antecedentes:
    Dado que me encuentro en la pagina principal de JQuery Datepicker
  Escenario: Seleccionar una fecha en el calendario
    Dado que me encuentro en la página principal de JQuery Datepicker
    Y cambio al iframe donde se encuentra el calendario
    Cuando doy clic en el campo de selección de fecha
    Y selecciono el día 15 del mes actual
    Entonces verifico que la fecha seleccionada aparece en el campo de texto

  @Escenario2
  Escenario: Seleccionar una fecha en el calendario de un mes distinto
    Dado que me encuentro en la página principal de JQuery Datepicker
    Y cambio al iframe donde se encuentra el calendario
    Cuando doy clic en el campo de selección de fecha
    Y navego hasta el próximo mes
    Y selecciono el día 10 del mes próximo
    Entonces verifico que la fecha seleccionada aparece en el campo de texto


  @Escenario3
  Escenario: Intentar escribir manualmente en el campo del calendario
    Dado que me encuentro en la página principal de JQuery Datepicker
    Cuando intento ingresar una fecha manualmente en el campo de texto
    Entonces verifico que no se permita la edición manual y solo es posible seleccionar una fecha desde el calendario




