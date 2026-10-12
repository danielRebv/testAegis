@empresas_express @transferencias
@plan:248381
@suite:266620
Feature: Consultar transferencia a terceros

  @TestCase=309900
  @tagADO=transferencias
  @tc:309900
  Scenario Outline: Visualizar el monto con dos decimales en el detalle de la transferencia a cuenta bice
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And valido pagina principal del portal
    And ingreso a la opcion "Consultar" del submenu "En moneda extranjera" del menu "Transferencias"
    And abro el detalle de la transferencia en moneda extranjera
    Then valido que el monto de transferencia tenga dos decimales
    Examples:
      | rut        | password |
      | 0059262041 | 5678     |

  @TestCase=351907
    @tagADO=transferencias
  @tc:351907
  Scenario Outline: Validar visualización de TABs en panel consultar MX
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And valido pagina principal del portal
    And ingreso a la opcion "Consultar" del submenu "En moneda extranjera" del menu "Transferencias"
    Then valido que tab ultimas transferencias aparecen correctamente
    And valido que tab firmas pendientes aparecen correctamente
    Examples:
      | rut       | password |
      | 160827378 | Bice2027     |