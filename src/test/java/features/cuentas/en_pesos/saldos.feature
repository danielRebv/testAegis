@portal_empresas @en_pesos @saldos
@plan:248381
@suite:263606
Feature: Portal Empresas Express - Cuentas - En Pesos - Saldos

  @TestCase=284929
  @tagADO=cuentas
  @tc:284929
  Scenario Outline: Portal Empresas Express - Login con empresa que posea cta BIA
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And valido pagina principal del portal
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Saldos" del submenu "En pesos" del menu "Cuentas"
    And consulto el saldo de la cuenta "<cuenta>"
    Then valido que se visualizan los saldos de la cuenta

    Examples:
      | rut        | password | empresa                       | cuenta     |
      | 0106093776 | 5678     | Recabarren Asociados Limitada | 15-00349-9 |

  @TestCase=116537 @ignore @Deprecado
  @tagADO=cuentas
  @tc:116537
  Scenario Outline: Visualizar saldo al ingresar por primera vez - Home Saldo
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    Then valido que se visualice card con el saldo disponible

    Examples:
      | rut        | password |
      | 0088874382 | 5678     |


  @TestCase=NEW
  @tagADO=cuentas
  Scenario Outline: Verificar exportacion de excel con montos correctos - Cuentas en moneda CLP - Saldo
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    When ingreso a la opcion "Saldos" del submenu "<submenu>" del menu "Cuentas"
    And consulto el saldo de la cuenta "<cuenta>"
    Then exporto Excel resumen balance de saldos de mi cuenta
    And valido resumen balance en excel con moneda "CLP"

    Examples:
      | rut        | password | empresa                                  | submenu  | cuenta     |
      | 0088874382 | 5678     | SOC COMERCI IMPORT E INDUST SCHMID Y CIA | En pesos | 01-31154-9 |

  @TestCase=288972
  @tagADO=cuentas
  @tc:288972
  Scenario Outline: Consulta saldo -  solo una cuenta
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    And valido pagina principal del portal
    And selecciono la empresa "<empresa>"
    When ingreso a la opcion "Saldos" del menu "Cuentas"
    Then valido el despliegue de sitio de Consulta de saldo
    Examples:
      | rut       | password | empresa                        |
      | 88874382  | 5678     | Transportes Ultra-schnell Ltda |