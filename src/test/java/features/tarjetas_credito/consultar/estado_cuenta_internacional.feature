@portal_empresas @tarjetas_de_credito @consultar @estado_cuenta_internacional
@plan:248381
@suite:340336
Feature: Tarjeta de credito - consultar - Estado de cuenta internacional

  @TestCase=336930
  @tagADO=tarjetas_credito
  @tc:336930 @deprecado @ignore
  Scenario Outline: Tarjeta Credito - verificacion de descarga y abrir archivo de facturado
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<pass>"
    And selecciono la empresa "<empresa>"
    And redirijo a la URL "https://bankingqa.bice.cl/tarjetas-credito/estados-cuenta"
    And valido pantalla estado de cuenta internacional
    And visualizo documento ultimo periodo de facturacion en estado cuenta internacional
    Then descargo archivo ultimo periodo de facturacion en estado cuenta internacional
    Examples:
      | rut        | pass | empresa                          |
      | 0066149218 | 5678 | Consensus Building Institute Inc |

  @TestCase=340381
  @tagADO=tarjetas_credito
  @tc:340381
  Scenario Outline: Tarjeta Credito - Pagina no entontrada o cambiada
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<pass>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Estado de cuenta internacional" del submenu "Consultar" del menu "Tarjetas de crédito"
    Then valido el mensaje de error pagina ya no existe en tarjeta de credito internacional
    Examples:
      | rut        | pass | empresa                          |
      | 0066149218 | 5678 | Consensus Building Institute Inc |

  @TestCase=NEW
  @tagADO=tarjetas_credito
  Scenario Outline: Tarjeta Credito - Validar mensajes cliente sin estado de cuenta
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<pass>"
    And selecciono la empresa "<empresa>"
    And redirijo a la URL "https://bankingqa.bice.cl/tarjetas-credito/estados-cuenta"
    And valido pantalla estado de cuenta internacional
    Then valido mensaje "<mensaje>" en estado cuenta internacional
    Examples:
      | rut        | pass | empresa    | mensaje                                                  |
      | 0066975525 | 5678 | Crillon Sa | Aún no tienes estados de cuenta en tu tarjeta de crédito |

