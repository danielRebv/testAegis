@empresas_express @caja_inversiones @saldos
@plan:248381
@suite:321381
Feature: Portal Express - Bice Inversiones - Caja de Inversiones - Saldos
  @TestCase=284883
  @tagADO=inversiones
  @tc:284883
  Scenario Outline: Validar cliente con multiples o unica cuenta caja inversion
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Saldos" del submenu "Caja de inversiones" del menu "BICE Inversiones"
    Then valido pantalla saldo caja inversiones
    And valido modal quieres saber mas de la caja de inversiones
    And valido que cliente posee "<cuentaCaja>" cuenta caja inversion
    Examples:
      | rut        | password | empresa                                  | cuentaCaja |
      | 0066870197 | 5678     | INVERSIONES PORTOSEGURO SPA              | multiples  |
      | 0093364619 | 5678     | COMERCIAL E INV WILLIAM HADDAD Y CIA LTD | unica      |
