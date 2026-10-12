@portal_empresas @tarjetas_de_credito @cupo_nacional
@plan:248381
@suite:341796
Feature: Tarjeta Credito - Cupo Nacional - Pagar

  @TestCase=340387
  @tagADO=tarjetas_credito
  @tc:340387
  Scenario Outline: Tarjeta Credito - Validacion de esquema de tabla
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<pass>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Pagar" del submenu "Cupo Nacional" del menu "Tarjetas de crédito"
    Then Valido la estructura de tabla de firma

    Examples:
      | rut      | pass | empresa    |
      | 66975525 | 5678 | Crillon Sa |

  @TestCase=349963
  @tagADO=tarjetas_credito
  @tc:349963
  Scenario Outline: Tarjeta Credito - Skeleton de carga del panel de firma
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<pass>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Firmar" del submenu "Cupo nacional" del menu "Tarjetas de crédito"
    Then visualizo skeleton de carga en firma de cupo nacional
    Examples:
      | rut      | pass    | empresa                                  |
      | 71283690 | 9876Tc@ | Ases E Inv Fernando Andres Contardo Diaz |

  @TestCase=349964
  @tagADO=tarjetas_credito
  @tc:349964
  Scenario Outline: Tarjeta Credito - Respuesta con firmas pendientes o vacia del panel de firma
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<pass>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Firmar" del submenu "Cupo nacional" del menu "Tarjetas de crédito"
    Then valido respuesta "<respuesta>" en firma de cupo nacional
    Examples:
      | rut      | pass     | empresa                                  | respuesta             |
      | 71283690 | 9876Tc@  | Ases E Inv Fernando Andres Contardo Diaz | con firmas pendientes |
      | 73434270 | Bice2026 | Macer Sa                                 | sin firmas pendientes |

  @TestCase=349965
  @tagADO=tarjetas_credito
  @tc:349965
  Scenario Outline: Tarjeta Credito - Estado de firma en dos lineas a 1024 por 768
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<pass>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Firmar" del submenu "Cupo nacional" del menu "Tarjetas de crédito"
    Then valido respuesta "con firmas pendientes" en firma de cupo nacional
    When ajusto la resolucion del panel de firma de cupo nacional a 1024 por 768
    Then el estado de operacion del panel de firma de cupo nacional ocupa 2 lineas
    Examples:
      | rut      | pass    | empresa                                  |
      | 71283690 | 9876Tc@ | Ases E Inv Fernando Andres Contardo Diaz |

  @TestCase=349966
  @tagADO=tarjetas_credito
  @tc:349966
  Scenario Outline: Tarjeta Credito - Avanzar en firma y acceder a la ultima pagina 3
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<pass>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Firmar" del submenu "Cupo nacional" del menu "Tarjetas de crédito"
    And avanzo a la siguiente pagina del panel de firma de cupo nacional
    Then accedo a la ultima pagina 3 del panel de firma de cupo nacional
    Examples:
      | rut      | pass    | empresa                                  |
      | 71283690 | 9876Tc@ | Ases E Inv Fernando Andres Contardo Diaz |

  @TestCase=349967
  @tagADO=tarjetas_credito
  @tc:349967
  Scenario Outline: Tarjeta Credito - Mensaje de caducidad al final del panel de firma
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<pass>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Firmar" del submenu "Cupo nacional" del menu "Tarjetas de crédito"
    Then valido respuesta "con firmas pendientes" en firma de cupo nacional
    And visualizo al final del panel de firma de cupo nacional el mensaje "Las operaciones pendientes de firmas caducan posterior a 15 días desde el registro."
    Examples:
      | rut      | pass    | empresa                                  |
      | 71283690 | 9876Tc@ | Ases E Inv Fernando Andres Contardo Diaz |