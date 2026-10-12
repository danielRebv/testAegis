@portal_empresas_express @consultar @cartolas_mensuales
@plan:248381
@suite:321379
Feature: Portal Empresas Express - Bice Inversiones - Consultar - Cartolas Mensuales

  @TestCase=288949
  @tagADO=inversiones
  @tc:288949
  Scenario Outline: Consultar Cartolas mensuales - Portal banking
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And ingreso a la opcion "Cartolas mensuales" del submenu "Consultar" del menu "BICE Inversiones"
    Then valido pantalla "Cuenta de inversión + APV" en cartolas mensuales
    And valido pantalla "Administración de activos" en cartolas mensuales
    And valido pantalla "Cuenta BIA" en cartolas mensuales
    Examples:
      | rut        | password |
      | 0050823490 | 5678     |
      | 0070137313 | 5678     |
