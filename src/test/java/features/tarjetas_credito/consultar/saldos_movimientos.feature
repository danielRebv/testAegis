@portal_empresas @tarjetas_de_credito @salos_y_movimientos
@plan:248381
@suite:340334
Feature: Tarjeta de credito - consultar - Saldos y movimientos

  @TestCase=336933
  @tagADO=tarjetas_credito
  @tc:336933
  Scenario Outline: Tarjeta Credito - Validar lista desplegable con 4 tarjetas
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<pass>"
    And selecciono la empresa "<empresa>"
    And redirijo a la URL "https://bankingqa.bice.cl/tarjetas-credito"
    And valido pantalla saldos y movimientos de tarjeta de credito
    Then visualizo que al tener mas de cuatro tarjetas se genera un desplegable
    Examples:
      | rut        | pass | empresa              |
      | 0066149218 | 5678 | Inmobiliaria Cvv S A |

  @TestCase=336935
  @tagADO=tarjetas_credito
  @tc:336935
  Scenario Outline: Tarjeta Credito - Validar estado de tarjeta bloqueada
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<pass>"
    And selecciono la empresa "<empresa>"
    And redirijo a la URL "https://bankingqa.bice.cl/tarjetas-credito"
    And valido pantalla saldos y movimientos de tarjeta de credito
    And selecciono primera tarjeta bloqueada en saldos y movimientos tarjeta de credito
    Then visualizo que la tarjeta esta bloqueada en saldos y movimientos tarjeta de credito
    Examples:
      | rut        | pass | empresa                          |
      | 0066149218 | 5678 | Consensus Building Institute Inc |

  @TestCase=336936
  @tagADO=tarjetas_credito
  @tc:336936
  Scenario Outline: Tarjeta Credito - Validar mensaje cliente sin tarjetas de credito
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<pass>"
    And selecciono la empresa "<empresa>"
    And redirijo a la URL "https://bankingqa.bice.cl/tarjetas-credito"
    And valido pantalla saldos y movimientos de tarjeta de credito
    Then valido mensaje "<mensaje>" en saldos y movimientos tarjeta de credito
    Examples:
      | rut      | pass | empresa                             | mensaje                           |
      | 66149218 | 5678 | Desarrollo Inmobiliario Napoleon Sa | Aún no tienes tarjetas de crédito |

  @TestCase=340384
  @tagADO=tarjetas_credito
  @tc:340384
  Scenario Outline: Tarjeta Credito - Validar mensaje en tarjeta de credito sin movimientos
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<pass>"
    And selecciono la empresa "<empresa>"
    And redirijo a la URL "https://bankingqa.bice.cl/tarjetas-credito"
    And valido pantalla saldos y movimientos de tarjeta de credito
    And selecciono primera tarjeta activa en saldos y movimientos tarjeta de credito
    And visualizo saldos nacional e internacional en tarjeta de credito
    And selecciono pestana de transacciones con tarjeta de credito "Nacional"
    And selecciono pestana de movimientos "no facturados" con tarjeta de credito
    Then valido mensaje "<mensaje>" en saldos y movimientos tarjeta de credito
    Examples:
      | rut        | pass | empresa                          | mensaje                                            |
      | 0066149218 | 5678 | Consensus Building Institute Inc | Aún no tienes movimientos en tu tarjeta de crédito |

  @TestCase=340385
  @tagADO=tarjetas_credito
  @tc:340385
  Scenario Outline: Tarjeta Credito - Validar cargos y abonos movimientos facturados
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<pass>"
    And selecciono la empresa "<empresa>"
    And redirijo a la URL "https://bankingqa.bice.cl/tarjetas-credito"
    And valido pantalla saldos y movimientos de tarjeta de credito
    And selecciono pestana de transacciones con tarjeta de credito "Internacional"
    And selecciono pestana de movimientos "facturados" con tarjeta de credito
    Then visualizo cargo y abonos realizados con tarjeta de credito
    Examples:
      | rut        | pass | empresa                          |
      | 0066149218 | 5678 | Consensus Building Institute Inc |

  @TestCase=NEW
  @tagADO=tarjetas_credito
  Scenario Outline: Tarjeta Credito - Validar movimientos tarjeta
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<pass>"
    And selecciono la empresa "<empresa>"
    And redirijo a la URL "https://bankingqa.bice.cl/tarjetas-credito"
    And valido pantalla saldos y movimientos de tarjeta de credito
    And selecciono primera tarjeta activa en saldos y movimientos tarjeta de credito
    And selecciono pestana de transacciones con tarjeta de credito "Nacional"
    And selecciono pestana de movimientos "facturados" con tarjeta de credito
    And visualizo cargo y abonos realizados con tarjeta de credito
    And presiono monto y valido orden descendente de columna en movimientos tarjeta de credito
    And presiono fecha y valido orden ascendente de columna en movimientos tarjeta de credito
    And valido filtro por tipo de movimiento "Abonos" en tarjeta de credito
    And busco movimientos por la descripcion "impuesto" y valido la busqueda
    And valido descarga de pdf movimientos de tarjeta de credito

    Examples:
      | rut        | pass | empresa                          |
      | 0066149218 | 5678 | Consensus Building Institute Inc |

  @TestCase=349957
  @tagADO=tarjetas_credito
  @tc:349957
  Scenario Outline: Tarjeta Credito - Acceso a saldos y movimientos segun permisos
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<pass>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Saldos y movimientos" del submenu "Consultar" del menu "Tarjetas de crédito"
    Then valido respuesta de acceso "Saldos y movimientos de Tarjeta de Crédito" en saldos y movimientos de tarjeta de credito
    Examples:
      | rut      | pass    | empresa                                 |
      | 71283690 | 9876Tc@ | Ases E Inv Fernando Andres Contardo Diaz |
