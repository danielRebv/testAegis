@portal_empresas_express @consultar @resumen_mensual
@plan:248381
@suite:340150
Feature: Portal Empresas Express - Bice Inversiones - Consultar - Resumen mensual

  @TestCase=325859
  @tagADO=Inversiones
  @tc:325859
  Scenario Outline: Usuario cambia de Empresa cliente de Banco BICE, a una que no es cliente Banco pero si BICE Inversiones
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Resumen de inversiones" del submenu "Inversiones" del menu "BICE Inversiones"
    Then valido pantalla habilitado en resumen de inversiones
    Examples:
      | rut        | password | empresa                    |
      | 0050823490 | 5678     | NEY KERESTEGIAN Y CIA LTDA |

  @TestCase=325860
  @tagADO=Inversiones
  @tc:325860
  Scenario Outline: Usuario cambia de Empresa cliente de BICE Inversiones, a una que es cliente Banco BICE.
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And ingreso a la opcion "Resumen de inversiones" del submenu "Inversiones" del menu "BICE Inversiones"
    And valido pantalla no habilitado en resumen de inversiones
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Resumen de inversiones" del submenu "Inversiones" del menu "BICE Inversiones"
    Then valido pantalla habilitado en resumen de inversiones
    Examples:
      | rut        | password | empresa                              |
      | 0048476430 | 5678     | FUNDACION KRAUTMACHER ROBERTO Y ELSA |
