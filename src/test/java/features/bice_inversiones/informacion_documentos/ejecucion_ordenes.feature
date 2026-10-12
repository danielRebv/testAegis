@portal_empresas_express @ejecucion_ordenes @inversiones
@plan:248381
@suite:321377
Feature: Portal Empresas Express - Bice Inversiones - Informacion Documentos - Ejecucion de Ordenes sobre acciones

  @TestCase=307075
  @tagADO=inversiones
  @tc:307075
  Scenario Outline: EJECUCION ORDENES - Ingresar con cliente que solo tiene facultades como operador
    Given valido operador "<facultadOperador>" y "<idContrato>" de apoderado "<rutApoderado>" con empresa "<rutEmpresa>" en ms faculties investment
    When ingreso al portal empresas
    And inicio sesion con rut "<rutApoderado>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Ejecución de órdenes sobre acciones" del menu "BICE Inversiones"
    Then valido pantalla ejecucion de ordenes sobre acciones
    Examples:
      | facultadOperador | idContrato | rutApoderado | password | rutEmpresa | empresa               |
      | 095              | 166        | 0072762487   | 5678     | 0782914405 | INVERSIONES MARDOS SA |
      | 094              | 167        | 0072762487   | 5678     | 0782914405 | INVERSIONES MARDOS SA |
      | 094              | 164        | 0072762487   | 5678     | 0782914405 | INVERSIONES MARDOS SA |
