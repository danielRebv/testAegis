@portal_empresas @transferencias_terceros @consultar
@plan:248381
@suite:267304
Feature: Consultar transferencia a terceros

  @TestCase=309898
  @tagADO=transferencias
  @tc:309898
  Scenario Outline: Visualizar toda la informacion de la transferencia a cuenta bice
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And ingreso a la opcion "Consultar" del submenu "A terceros" del menu "Transferencias"
    Then valido informacion de ultima trasnferencia a terceros
    Examples:
      | rut      | password |
      | 99786027 | 5678     |

  @TestCase=355620 @tc:355620
  Scenario: Registrar transferencia de bajo valor y anularla desde Consultar
    Given ingreso al portal empresas
    And inicio sesion para migracion terceros con rut "4812268K" y credencial de entorno "QA_TERCEROS_PASSWORD_APODERADOS"
    And selecciono la empresa "95.453.000-0"
  # Capturar IDs antes de crear evita actuar sobre transferencias históricas de iguales datos.
    And ingreso a la opcion "Consultar" del submenu "A terceros" del menu "Transferencias"
    And visualizo panel de consulta de transferencia terceros
    And guardo las operaciones existentes del panel terceros antes del registro
    When ingreso a la opcion "Registrar" del submenu "A terceros" del menu "Transferencias"
    And selecciono cuenta de origen en registrar transferencia terceros
    And ingreso email ordenante "automatizacionorigen@qa.cl" en registrar transferencia terceros
    And presiono boton nuevo beneficiario en registrar transferencia a terceros
    And ingreso los datos de nuevo beneficiario "anula tef" "006705170k" "Banco Santander Santiago" "Cuenta Corriente" "82663818123" "automatizacion@qa.cl"
    And presiono boton de agregar nuevo beneficiario
    And ingreso monto a transferir "10011" en registrar transferencia terceros
    And ingreso mensaje opcional "tef anular" en registrar transferencia terceros
    And presionar boton registrar y firmar en registrar transferencia terceros
    And visualizo firma de transferencia terceros con los datos registrados "10011" "anula tef" "006705170k" "Banco Santander Santiago" "Cuenta Corriente" "82663818123" "automatizacion@qa.cl"
    And ingreso a la opcion "Consultar" del submenu "A terceros" del menu "Transferencias"
    And visualizo panel de consulta de transferencia terceros
    And inicio la anulacion de la transferencia terceros recien registrada
    Then visualizo confirmacion de anulacion terceros con el detalle completo "10011" "anula tef" "006705170k" "Banco Santander Santiago" "Cuenta Corriente" "82663818123" "automatizacion@qa.cl" "tef anular"
    And confirmo la anulacion de la transferencia terceros validada
    And visualizo anulacion exitosa terceros con el detalle completo "10011" "anula tef" "006705170k" "Banco Santander Santiago" "Cuenta Corriente" "82663818123" "automatizacion@qa.cl" "tef anular"

  @TestCase=309899
  @tagADO=transferencias
  @tc:309899
  Scenario Outline: Validar que la informacion mostrada coincide con lo registrado a la cuenta bice
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And ingreso a la opcion "Consultar" del submenu "A terceros" del menu "Transferencias"
    Then valido que los datos visualizados coinciden con los datos registrados
    Examples:
      | rut      | password |
      | 99786027 | 5678     |
