@portal_empresas @tarjetas_de_credito @consultar @estado_cuenta_nacional
@plan:248381
@suite:340335
Feature: Tarjeta de credito - Consultar - Estado de cuenta nacional

  @TestCase=336932
  @tagADO=tarjetas_credito
  @tc:336932 @deprecado @ignore
  Scenario Outline: Tarjeta de Credito - Validar descarga ultimo estado de cuenta nacional
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<pass>"
    And selecciono la empresa "<empresa>"
    And redirijo a la URL "https://bankingqa.bice.cl/tarjetas-credito/estados-cuenta"
    And valido pantalla estado de cuenta nacional
    And visualizo documento ultimo periodo de facturacion en estado cuenta nacional
    Then descargo archivo ultimo periodo de facturacion en estado cuenta nacional
    Examples:
      | rut        | pass | empresa                          |
      | 0066149218 | 5678 | Consensus Building Institute Inc |

  @TestCase=340382
  @tagADO=tarjetas_credito
  @tc:340382
  Scenario Outline: Tarjeta de Credito - Visualizar ultimo estado de cuenta nacional
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<pass>"
    And selecciono la empresa "<empresa>"
    And redirijo a la URL "https://bankingqa.bice.cl/tarjetas-credito/estados-cuenta"
    Then visualizo documento ultimo periodo de facturacion en estado cuenta nacional
    Examples:
      | rut        | pass | empresa                          |
      | 0066149218 | 5678 | Consensus Building Institute Inc |

  @TestCase=340383
  @tagADO=tarjetas_credito
  @tc:340383
  Scenario Outline: Tarjeta de Credito - Validar mensaje cliente sin estado de cuenta nacional
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<pass>"
    And selecciono la empresa "<empresa>"
    And redirijo a la URL "https://bankingqa.bice.cl/tarjetas-credito/estados-cuenta"
    And valido pantalla estado de cuenta nacional
    Then valido mensaje "<mensaje>" en estado cuenta nacional
    Examples:
      | rut        | pass | empresa              | mensaje                                                  |
      | 0066149218 | 5678 | Inmobiliaria Cvv S A | Aún no tienes estados de cuenta en tu tarjeta de crédito |

  @TestCase=349956
  @tagADO=tarjetas_credito
  @tc:349956
  Scenario Outline: Tarjeta Credito - Acceso a estado de cuenta nacional segun permisos
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<pass>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Estado de cuenta nacional" del submenu "Consultar" del menu "Tarjetas de crédito"
    Then valido respuesta de acceso "Estados de cuenta" en estado de cuenta nacional
    Examples:
      | rut      | pass    | empresa                                 |
      | 71283690 | 9876Tc@ | Ases E Inv Fernando Andres Contardo Diaz |
