@portal_empresas @transferencias_terceros @firmar
@plan:248381
@suite:267305
Feature: Gestion de registros realizados esperando firma

  @TestCase=NEW
  @tagADO=tranferencias
  Scenario Outline: confirmacion de firma en transferica a terceros
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    When ingreso a la opcion "Firmar" del submenu "A terceros" del menu "Transferencias"
    And presiono boton firmar en ultima transferencia a terceros pendiente de firma
    #Then valido el mensaje de confirmacion de transferencia
    Examples:
      | rut        | password |
      | 0099786027 | 5678     |

  @TestCase=355621 @tc:355621
  Scenario Outline: Tabla de firmas pendientes con datos y estado vacío
    Given ingreso al portal empresas
    And inicio sesion para migracion terceros con rut "58921483" y credencial de entorno "QA_TERCEROS_PASSWORD"
    And selecciono la empresa "<empresa>"
    When ingreso a la opcion "Firmar" del submenu "A terceros" del menu "Transferencias"
    Then visualizo panel de firmas de transferencia terceros
    And valido tabla de firmas terceros para empresa "<caso>"
    Examples:
      | empresa      | caso           |
      | 76.218.204-1 | con pendientes |
      | 96.981.090-5 | sin pendientes |

  @TestCase=355622 @tc:355622
  Scenario Outline: Abrir desde Firmar y comparar todos los datos almacenados - <comentario>
    Given ingreso al portal empresas
    And inicio sesion para migracion terceros con rut "4812268K" y credencial de entorno "QA_TERCEROS_PASSWORD_APODERADOS"
    And selecciono la empresa "SOC DE INVERSIONES SAN ROQUE LTDA"
    And ingreso a la opcion "Firmar" del submenu "A terceros" del menu "Transferencias"
    And visualizo panel de firmas de transferencia terceros
    And guardo las operaciones existentes del panel terceros antes del registro
    When ingreso a la opcion "Registrar" del submenu "A terceros" del menu "Transferencias"
    And selecciono cuenta de origen en registrar transferencia terceros
    And ingreso email ordenante "automatizacionorigen@qa.cl" en registrar transferencia terceros
    And presiono boton nuevo beneficiario en registrar transferencia a terceros
    And ingreso los datos de nuevo beneficiario "<nombre>" "<rutDestinatario>" "<banco>" "<tipoCuenta>" "<numeroCuenta>" "<mail>"
    And presiono boton de agregar nuevo beneficiario
    And ingreso monto a transferir "<monto>" en registrar transferencia terceros
    And ingreso mensaje opcional "<comentario>" en registrar transferencia terceros
    And presionar boton registrar y firmar en registrar transferencia terceros
    And visualizo firma de transferencia terceros con los datos registrados "<monto>" "<nombre>" "<rutDestinatario>" "<banco>" "<tipoCuenta>" "<numeroCuenta>" "<mail>"
    And ingreso a la opcion "Firmar" del submenu "A terceros" del menu "Transferencias"
    And visualizo panel de firmas de transferencia terceros
    And abro la firma de la transferencia terceros recien registrada desde el panel
    Then valido que todos los datos de firma terceros coinciden con el detalle del registro
    Examples:
      | monto | comentario   | nombre                                            | rutDestinatario | banco                    | tipoCuenta       | numeroCuenta | mail                                                                       |
      | 10011 | k minuscula  | k minuscula                                       | 006705170k      | Banco Santander Santiago | Cuenta Corriente | 82663818123  | automatizacion@qa.cl                                                       |
      | 10012 | k mayúscula  | k mayúscula                                       | 006705170K      | Banco Santander Santiago | Cuenta Corriente | 82663818456  | automatizacion@qa.cl                                                       |
      | 10015 | banco bice   | banco bice                                        | 0954530000      | Banco BICE               | Cuenta Corriente | 01311905     | automatizacion@qa.cl                                                       |
      | 10017 | cuenta vista | cuenta vista                                      | 0069663974      | Banco Santander Santiago | Cuenta Vista     | 82663818     | automatizacion@qa.cl                                                       |
      | 10019 | nombre largo | nombre largo hasta ciencuenta caracteres de largo5 | 0069663974      | Banco Santander Santiago | Cuenta Vista     | 82663818     | automatizacion@qa.cl                                                       |
      | 1011  | correo largo | correo largo                                      | 0069663974      | BBVA                     | Cuenta Corriente | 82663818     | aaautomatizacion1hasta100caracteresdelargo1hasta@qa1hasta100caracteresdelargo.cl |

  @TestCase=355623 @tc:355623
  Scenario: Registrar transferencia de bajo valor y anularla desde Firmar
    Given ingreso al portal empresas
    And inicio sesion para migracion terceros con rut "4812268K" y credencial de entorno "QA_TERCEROS_PASSWORD_APODERADOS"
    And selecciono la empresa "SOC DE INVERSIONES SAN ROQUE LTDA"
    And ingreso a la opcion "Firmar" del submenu "A terceros" del menu "Transferencias"
    And visualizo panel de firmas de transferencia terceros
    And guardo las operaciones existentes del panel terceros antes del registro
    When ingreso a la opcion "Registrar" del submenu "A terceros" del menu "Transferencias"
    And selecciono cuenta de origen en registrar transferencia terceros
    And ingreso email ordenante "automatizacionorigen@qa.cl" en registrar transferencia terceros
    And presiono boton nuevo beneficiario en registrar transferencia a terceros
    And ingreso los datos de nuevo beneficiario "k minuscula" "006705170k" "Banco Santander Santiago" "Cuenta Corriente" "82663818123" "automatizacion@qa.cl"
    And presiono boton de agregar nuevo beneficiario
    And ingreso monto a transferir "105" en registrar transferencia terceros
    And ingreso mensaje opcional "k minuscula" en registrar transferencia terceros
    And presionar boton registrar y firmar en registrar transferencia terceros
    And visualizo firma de transferencia terceros con los datos registrados "105" "k minuscula" "006705170k" "Banco Santander Santiago" "Cuenta Corriente" "82663818123" "automatizacion@qa.cl"
    And ingreso a la opcion "Firmar" del submenu "A terceros" del menu "Transferencias"
    And visualizo panel de firmas de transferencia terceros
    And inicio la anulacion de la transferencia terceros recien registrada
    Then visualizo confirmacion de anulacion terceros con el detalle completo "105" "k minuscula" "006705170k" "Banco Santander Santiago" "Cuenta Corriente" "82663818123" "automatizacion@qa.cl" "k minuscula"
    And confirmo la anulacion de la transferencia terceros validada
    And visualizo anulacion exitosa terceros con el detalle completo "105" "k minuscula" "006705170k" "Banco Santander Santiago" "Cuenta Corriente" "82663818123" "automatizacion@qa.cl" "k minuscula"

  @TestCase=NEW
  @tagADO=tranferencias
  Scenario Outline: Validar firmas pendientes
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    When ingreso a la opcion "Firmar" del submenu "A terceros" del menu "Transferencias"
    Then visualizo firmas pendiente en transferencia a terceros
    Examples:
      | rut        | password |
      | 0099786027 | 5678     |