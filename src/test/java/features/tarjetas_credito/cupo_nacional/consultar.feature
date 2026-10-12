@portal_empresas @tarjetas_de_credito @cupo_nacional
@plan:248381
@suite:341798
Feature: Tarjeta Credito - Cupo Nacional - Consultar

  @TestCase=340386
  @tagADO=tarjetas_credito
  @tc:340386
  Scenario Outline: Tarjeta Credito - Validacion de esquema de tabla
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<pass>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Consultar" del submenu "Cupo Nacional" del menu "Tarjetas de crédito"
    Then valido la estructura de tabla de consulta
    Examples:
      | rut        | pass | empresa    |
      | 0066975525 | 5678 | Crillon Sa |

  @TestCase=349958
  @tagADO=tarjetas_credito
  @tc:349958
  Scenario Outline: Tarjeta Credito - Skeleton de carga del panel de consulta
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<pass>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Consultar" del submenu "Cupo nacional" del menu "Tarjetas de crédito"
    Then visualizo skeleton de carga en consulta de cupo nacional
    Examples:
      | rut      | pass    | empresa                                  |
      | 71283690 | 9876Tc@ | Ases E Inv Fernando Andres Contardo Diaz |

  @TestCase=349959
  @tagADO=tarjetas_credito
  @tc:349959
  Scenario Outline: Tarjeta Credito - Respuesta con datos o vacia del panel de consulta
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<pass>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Consultar" del submenu "Cupo nacional" del menu "Tarjetas de crédito"
    Then valido respuesta "<respuesta>" en consulta de cupo nacional
    Examples:
      | rut      | pass     | empresa                                  | respuesta |
      | 71283690 | 9876Tc@  | Ases E Inv Fernando Andres Contardo Diaz | con datos |
      | 73434270 | Bice2026 | Macer Sa                                 | sin datos |

  @TestCase=349960
  @tagADO=tarjetas_credito
  @tc:349960
  Scenario Outline: Tarjeta Credito - Filtrar consulta por Pagado y luego Pagado y Anulado
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<pass>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Consultar" del submenu "Cupo nacional" del menu "Tarjetas de crédito"
    And filtro consulta de cupo nacional por estado "Pagado"
    And valido respuesta "<respuesta>" limitada a los estados "Pagado" en consulta de cupo nacional
    And filtro consulta de cupo nacional por estados "Pagado,Anulado"
    Then valido respuesta "<respuesta>" limitada a los estados "Pagado,Anulado" en consulta de cupo nacional

    Examples:
      | rut      | pass    | empresa                                  | respuesta |
      | 71283690 | 9876Tc@ | Ases E Inv Fernando Andres Contardo Diaz | con datos |
      | 86238721 | 5678    | Centro Integral De Odontologia Limitada  | sin datos |

  @TestCase=349961
  @tagADO=tarjetas_credito
  @tc:349961
  Scenario Outline: Tarjeta Credito - Limpiar multiples filtros de estado en consulta
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<pass>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Consultar" del submenu "Cupo nacional" del menu "Tarjetas de crédito"
    And filtro consulta de cupo nacional por estados "Pagado,Anulado"
    And valido respuesta "con datos" limitada a los estados "Pagado,Anulado" en consulta de cupo nacional
    And limpio los filtros de estado en consulta de cupo nacional
    Then valido respuesta "con datos" en consulta de cupo nacional

    Examples:
      | rut      | pass    | empresa                                  |
      | 71283690 | 9876Tc@ | Ases E Inv Fernando Andres Contardo Diaz |

  @TestCase=349962
  @tagADO=tarjetas_credito
  @tc:349962
  Scenario Outline: Tarjeta Credito - Limpiar un filtro de estado y recuperar datos de consulta
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<pass>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Consultar" del submenu "Cupo nacional" del menu "Tarjetas de crédito"
    And filtro consulta de cupo nacional por estado "Pagado"
    And valido respuesta "con datos" limitada a los estados "Pagado" en consulta de cupo nacional
    And limpio los filtros de estado en consulta de cupo nacional
    Then valido respuesta "con datos" en consulta de cupo nacional

    Examples:
      | rut      | pass    | empresa                                  |
      | 71283690 | 9876Tc@ | Ases E Inv Fernando Andres Contardo Diaz |