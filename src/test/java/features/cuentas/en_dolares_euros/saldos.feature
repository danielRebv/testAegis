@portal_empresas @en_dolares_euros @saldos
@plan:248381
@suite:263609
Feature: Portal Empresas Express - Cuentas - En Pesos - Saldos

  @TestCase=284921
  @tagADO=cuentas
  @tc:284921
  Scenario Outline: Portal Empresas Express - Login con empresa que posea cta en moneda extranjera EUR and USD
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And valido pagina principal del portal
    And ingreso a la opcion "Saldos" del submenu "En dólares y euros" del menu "Cuentas"
    And consulto el saldo de la cuenta "<cuenta>"
    Then valido que se visualizan los saldos de la cuenta
    Examples:nario
      | rut      | password | cuenta         |
      | 66342271 | 5678     | 071-30-00030-9 |
      | 66342271 | 5678     | 142-07-00037-0 |

  @TestCase=NEW
  @tagADO=cuentas
  Scenario Outline: Verificar exportacion de excel con montos correctos - Cuentas en moneda USD - Saldo
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    When ingreso a la opcion "Saldos" del submenu "<submenu>" del menu "Cuentas"
    And consulto el saldo de la cuenta "<cuenta>"
    Then exporto Excel resumen balance de saldos de mi cuenta
    And valido resumen balance en excel con moneda "USD"
    Examples:
      | rut        | password | empresa                                  | submenu            | cuenta      |
      | 0088874382 | 5678     | SOC COMERCI IMPORT E INDUST SCHMID Y CIA | En dólares y euros | por defecto |
