@portal_empresas @transferencias_a_terceros @registrar
@plan:248381
@suite:267306
Feature: Gestion de beneficiarios

  @TestCase=282915
  @tagADO=tranferencias
  @tc:282915
  Scenario Outline: Navegar a la opcion de transferencias
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    When ingreso a la opcion "Registrar" del submenu "A terceros" del menu "Transferencias"
    Then valido pantalla registrar transferencia a terceros
    Examples:
      | rut        | password |
      | 0131293038 | 5678     |

  @TestCase=282917
  @tagADO=tranferencias
  @tc:282917
  Scenario Outline: Validar beneficiarios existentes en base de datos
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    When ingreso a la opcion "Registrar" del submenu "A terceros" del menu "Transferencias"
    And valido pantalla registrar transferencia a terceros
    Then valido lo beneficiarios disponibles para el rut "<rut>" coinciden con la informacion obtenida desde la BD
    And valido que el resumen del beneficiario "<rutBeneficiario>" coincide con la información obtenida desde la BD
    Examples:
      | rut        | password | rutBeneficiario |
      | 0131293038 | 5678     | 9.922.257-3     |

  @TestCase=282918
  @tagADO=tranferencias
  @tc:282918
  Scenario Outline: Iniciar creacion de un nuevo beneficiario
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    When ingreso a la opcion "Registrar" del submenu "A terceros" del menu "Transferencias"
    And valido pantalla registrar transferencia a terceros
    And presiono boton nuevo beneficiario en registrar transferencia a terceros
    Then visualizo el formulario registrar a nuevo beneficiario
    Examples:
      | rut        | password |
      | 0131293038 | 5678     |

  @TestCase=282919
  @tagADO=tranferencias
  @tc:282919
  Scenario Outline: Bloquear creacion de beneficiario con RUT invalido
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    When ingreso a la opcion "Registrar" del submenu "A terceros" del menu "Transferencias"
    And valido pantalla registrar transferencia a terceros
    And presiono boton nuevo beneficiario en registrar transferencia a terceros
    And ingreso los datos de nuevo beneficiario "<nombre>" "<rutInvalido>" "<banco>" "<tipoCuenta>" "<numeroCuenta>" "<email>"
    And presiono boton de agregar nuevo beneficiario
    And valido el mensaje de error "<mensajeError>" en rut del beneficiario
    Then valido que la creacion del beneficiario fue bloqueada
    Examples:
      | rut        | password | nombre        | rutInvalido | banco      | tipoCuenta       | numeroCuenta | email    | mensajeError                      |
      | 0131293038 | 5678     | Contacto Test | 78236747-5  | Banco BICE | Cuenta Corriente | 732648733    | qa@qa.cl | Por favor, ingresa un RUT válido. |

  @TestCase=282920
  @tagADO=tranferencias
  @tc:282920
  Scenario Outline: Crear un nuevo beneficiario correctamente
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    When ingreso a la opcion "Registrar" del submenu "A terceros" del menu "Transferencias"
    And valido pantalla registrar transferencia a terceros
    And presiono boton nuevo beneficiario en registrar transferencia a terceros
    And ingreso los datos de nuevo beneficiario "<nombre>" "<rutBeneficiario>" "<banco>" "<tipoCuenta>" "<numeroCuenta>" "<email>"
    And presiono boton de agregar nuevo beneficiario
    Then valido que el beneficiario "<nombre>" fue creado exitosamente
    Examples:
      | rut        | password | nombre        | rutBeneficiario | banco | tipoCuenta       | numeroCuenta | email    |
      | 0131293038 | 5678     | Contacto Test | 6359607-8       | BBVA  | Cuenta Corriente | 732648733    | qa@qa.cl |

  @TestCase=282921
  @tagADO=tranferencias
  @tc:282921
  Scenario Outline: Validar campos obligatorios del formulario de nuevo beneficiario
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    When ingreso a la opcion "Registrar" del submenu "A terceros" del menu "Transferencias"
    And valido pantalla registrar transferencia a terceros
    And presiono boton nuevo beneficiario en registrar transferencia a terceros
    And ingreso los datos de nuevo beneficiario "<nombre>" "<rutDestinatario>" "<banco>" "<tipoCuenta>" "<numeroCuenta>" "<email>"
    Then valido que aparece el mensaje de validacion "<mensaje>"
    Examples:
      | rut        | password | nombre        | rutDestinatario | banco      | tipoCuenta       | numeroCuenta | email    | mensaje                                      |
      | 0131293038 | 5678     |               | 6359607-8       | Banco BICE | Cuenta Corriente | 732648733    | qa@qa.cl | Por favor, ingresa un nombre o razón social. |
      | 0131293038 | 5678     | Contacto Test |                 | Banco BICE | Cuenta Corriente | 732648733    | qa@qa.cl | Por favor, ingresa un RUT                    |
      | 0131293038 | 5678     | Contacto Test | 6359607-8       | Banco BICE | Cuenta Corriente |              | qa@qa.cl | Por favor, ingresa un número de cuenta.      |

  @TestCase=282922
  @tagADO=tranferencias
  @tc:282922
  Scenario Outline: Validar que el campo numero de cuenta no acepta letras ni caracteres especiales
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    When ingreso a la opcion "Registrar" del submenu "A terceros" del menu "Transferencias"
    And valido pantalla registrar transferencia a terceros
    And presiono boton nuevo beneficiario en registrar transferencia a terceros
    And ingreso los datos de nuevo beneficiario "<nombre>" "<rutDestinatario>" "<banco>" "<tipoCuenta>" "<numeroCuentaInvalido>" "<email>"
    Then valido que el campo numero de cuenta solo contiene digitos
    Examples:
      | rut        | password | nombre        | rutDestinatario | banco      | tipoCuenta       | numeroCuentaInvalido | email    |
      | 0131293038 | 5678     | Contacto Test | 6359607-8       | Banco BICE | Cuenta Corriente | ABCDEF               | qa@qa.cl |

  @TestCase=282923
  @tagADO=tranferencias
  @tc:282923
  Scenario Outline: Bloquear creacion de beneficiario con email invalido
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    When ingreso a la opcion "Registrar" del submenu "A terceros" del menu "Transferencias"
    And valido pantalla registrar transferencia a terceros
    And presiono boton nuevo beneficiario en registrar transferencia a terceros
    And ingreso los datos de nuevo beneficiario "<nombre>" "<rutDestinatario>" "<banco>" "<tipoCuenta>" "<numeroCuenta>" "<emailInvalido>"
    And valido el mensaje de error "<mensajeError>" en email del beneficiario
    Then valido que el boton agregar beneficiario esta deshabilitado
    Examples:
      | rut        | password | nombre        | rutDestinatario | banco      | tipoCuenta       | numeroCuenta | emailInvalido   | mensajeError                        |
      | 0131293038 | 5678     | Contacto Test | 6359607-8       | Banco BICE | Cuenta Corriente | 732648733    | correo-invalido | Por favor, ingresa un email válido. |
      | 0131293038 | 5678     | Contacto Test | 6359607-8       | Banco BICE | Cuenta Corriente | 732648733    | @sin-usuario    | Por favor, ingresa un email válido. |

  @TestCase=282924
  @tagADO=tranferencias
  @tc:282924
  Scenario Outline: Cerrar formulario de nuevo beneficiario sin guardar
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    When ingreso a la opcion "Registrar" del submenu "A terceros" del menu "Transferencias"
    And valido pantalla registrar transferencia a terceros
    And presiono boton nuevo beneficiario en registrar transferencia a terceros
    And cierro el formulario registrar nuevo beneficiario
    Then valido que el formulario registrar nuevo beneficiario se cerro
    Examples:
      | rut        | password |
      | 0131293038 | 5678     |

  @TestCase=282926
  @tagADO=tranferencias
  @tc:282926
  Scenario Outline: Validar que el boton continuar esta deshabilitado con formulario incompleto
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    When ingreso a la opcion "Registrar" del submenu "A terceros" del menu "Transferencias"
    And valido pantalla registrar transferencia a terceros
    And presiono boton nuevo beneficiario en registrar transferencia a terceros
    Then valido que el boton agregar beneficiario esta deshabilitado
    Examples:
      | rut        | password |
      | 0131293038 | 5678     |

  @TestCase=288974
  @tagADO=tranferencias
  @tc:288974
  #Rut debe tener saldo superior a monto maximo
  Scenario Outline: transferencia a terceros - registrar - flujo saldo insuficiente y monto maximo disponible por beneficiario
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    When ingreso a la opcion "Registrar" del submenu "A terceros" del menu "Transferencias"
    And ingreso email ordenante "prueba@bice.cl" en registrar transferencia terceros
    And selecciono beneficiario "<beneficiario>" en registrar transferencia terceros
    And ingreso monto a transferir "<montoMaximo>" en registrar transferencia terceros
    And valido mensaje de error monto maximo a transferir beneficiario guardado
    And ingresar monto a transferir mayor a saldo en registrar transferencia terceros
    Then validar mensaje de error saldo insuficiente en el monto
    Examples:
      | rut        | password | beneficiario | montoMaximo |
      | 0099786027 | 5678     | ACEPTA S.A.  | 70000000    |

  @TestCase=288975
  @tagADO=tranferencias
  @tc:288975
  Scenario Outline: transferencia a terceros - registrar - flujo positivo destinatario no registrado
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    When ingreso a la opcion "Registrar" del submenu "A terceros" del menu "Transferencias"
    And ingreso email ordenante "<correo>" en registrar transferencia terceros
    And presiono boton nuevo beneficiario en registrar transferencia a terceros
    And ingreso los datos de nuevo beneficiario "<nombre>" "<rutDestinatario>" "<banco>" "<tipoCuenta>" "<numeroCuenta>" "<email>"
    And presiono boton de agregar nuevo beneficiario
    And ingreso monto a transferir "<monto>" en registrar transferencia terceros
    And ingreso mensaje opcional "Prueba QA" en registrar transferencia terceros
    And presionar boton registrar y firmar en registrar transferencia terceros
    Examples:
      | rut      | password | correo               | monto | nombre       | rutDestinatario | banco                    | tipoCuenta       | numeroCuenta | email                |
      | 99786027 | 5678     | automatizacion@qa.cl | 1     | nombrePrueba | 0131293038      | Banco Santander Santiago | Cuenta Corriente | 82663818     | automatizacion@qa.cl |

  @TestCase=288976
  @tagADO=tranferencias
  @tc:288976
  Scenario Outline: transferencia a terceros - registrar - flujo positivo destinatario ya registrado
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    When ingreso a la opcion "Registrar" del submenu "A terceros" del menu "Transferencias"
    And ingreso email ordenante "<correo>" en registrar transferencia terceros
    And selecciono beneficiario "<beneficiario>" en registrar transferencia terceros
    And ingreso monto a transferir "<monto>" en registrar transferencia terceros
    And ingreso mensaje opcional "Prueba QA" en registrar transferencia terceros
    Then presionar boton registrar y firmar en registrar transferencia terceros
    Examples:
      | rut      | password | correo    | beneficiario | monto |
      | 99786027 | 5678     | a@bice.cl | ACEPTA S.A.  | 10000 |

  @TestCase=307483
  @tagADO=tranferencias
  @tc:307483
  Scenario Outline: transferencia a terceros - validar campo monto con error
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    When ingreso a la opcion "Registrar" del submenu "A terceros" del menu "Transferencias"
    And ingreso email ordenante "<correo>" en registrar transferencia terceros
    And selecciono beneficiario "<beneficiario>" en registrar transferencia terceros
    And ingreso monto a transferir "<monto>" en registrar transferencia terceros
    And visualizo el mensaje de error "<mensajeError>" bajo el campo monto
    Then visualizo boton registrar y firmar deshabilitado
    Examples:
      | rut      | password | correo           | beneficiario | monto            | mensajeError                                                      |
      | 99786027 | 5678     | pruebaQa@bice.cl | ACEPTA S.A.  |                  | Por favor, ingresa un monto                                       |
      | 99786027 | 5678     | pruebaQa@bice.cl | ACEPTA S.A.  | 0000             | Por favor, ingresa un monto                                       |
      | 99786027 | 5678     | pruebaQa@bice.cl | ACEPTA S.A.  | a0oOeEsdgjjñ$#%& | Por favor, ingresa un monto                                       |
      | 99786027 | 5678     | pruebaQa@bice.cl | ACEPTA S.A.  | 7.000.001        | Puedes transferir hasta CLP 7.000.000 a un beneficiario guardado. |

  @TestCase=307484
  @tagADO=tranferencias
  @tc:307484
  Scenario Outline: transferencia a terceros - registrar - validar campo monto correcto
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    When ingreso a la opcion "Registrar" del submenu "A terceros" del menu "Transferencias"
    And ingreso email ordenante "<correo>" en registrar transferencia terceros
    And selecciono beneficiario "<beneficiario>" en registrar transferencia terceros
    And ingreso monto a transferir "<monto>" en registrar transferencia terceros
    And visualizo monto en input monto "<montoVisualizado>"
    Then visualizo boton registrar y firmar habilitado
    Examples:
      | rut      | password | correo           | beneficiario | monto     | montoVisualizado |
      | 99786027 | 5678     | pruebaQa@bice.cl | ACEPTA S.A.  | 1         | 1                |
      | 99786027 | 5678     | pruebaQa@bice.cl | ACEPTA S.A.  | 7.000,000 | 7.000.000        |
      | 99786027 | 5678     | pruebaQa@bice.cl | ACEPTA S.A.  | 0080      | 80               |
      | 99786027 | 5678     | pruebaQa@bice.cl | ACEPTA S.A.  | 700.1     | 7.001            |
      | 99786027 | 5678     | pruebaQa@bice.cl | ACEPTA S.A.  | 700,2     | 7.002            |

  @TestCase=336758 @tc:336758
  Scenario Outline: Validar helper o error del correo ordenante y registro deshabilitado - <correo>
    Given ingreso al portal empresas
    And inicio sesion para migracion terceros con rut "99786027" y credencial de entorno "QA_TERCEROS_PASSWORD"
    When ingreso a la opcion "Registrar" del submenu "A terceros" del menu "Transferencias"
    And valido pantalla registrar transferencia a terceros
    And ingreso email ordenante "<correo>" en registrar transferencia terceros
    Then visualizo texto "<mensaje>" bajo el correo ordenante en transferencia terceros
    And visualizo boton registrar y firmar deshabilitado
    Examples:
      | correo               | mensaje                                                                                                   |
      | correo@dominio.cl     | Este email aplicará solo a esta transferencia. Para actualizarlo permanentemente, contacta a tu ejecutivo/a |
      | juan@mail.com        | Este email aplicará solo a esta transferencia. Para actualizarlo permanentemente, contacta a tu ejecutivo/a |
      | juan123@mail.com     | Este email aplicará solo a esta transferencia. Para actualizarlo permanentemente, contacta a tu ejecutivo/a |
      | juan.perez@mail.com  | Este email aplicará solo a esta transferencia. Para actualizarlo permanentemente, contacta a tu ejecutivo/a |
      | juan-perez@mail.com  | Este email aplicará solo a esta transferencia. Para actualizarlo permanentemente, contacta a tu ejecutivo/a |
      | juan_perez@mail.com  | Este email aplicará solo a esta transferencia. Para actualizarlo permanentemente, contacta a tu ejecutivo/a |
      | correo@sub.mail.com  | Este email aplicará solo a esta transferencia. Para actualizarlo permanentemente, contacta a tu ejecutivo/a |
      | correo@mailsystem.cl | Este email aplicará solo a esta transferencia. Para actualizarlo permanentemente, contacta a tu ejecutivo/a |
      | correo@mail123.com   | Este email aplicará solo a esta transferencia. Para actualizarlo permanentemente, contacta a tu ejecutivo/a |
      | mail@correo          | Por favor, ingresa un email válido.                                                                        |
      | mail@correo          | Por favor, ingresa un email válido.                                                                        |
      | a                    | Por favor, ingresa un email válido.                                                                        |
      | mail@                | Por favor, ingresa un email válido.                                                                        |
      | mail@correo.c        | Por favor, ingresa un email válido.                                                                        |
      | .correo@mail.com     | Por favor, ingresa un email válido.                                                                        |
      | correo.@mail.com     | Por favor, ingresa un email válido.                                                                        |
      | co..rreo@mail.com    | Por favor, ingresa un email válido.                                                                        |
      | @mail.com            | Por favor, ingresa un email válido.                                                                        |
      | corre$o@mail.com     | Por favor, ingresa un email válido.                                                                        |
      | correo+test@mail.com | Por favor, ingresa un email válido.                                                                        |
      | correo@-mail.com     | Por favor, ingresa un email válido.                                                                        |
      | correo@mail-.com     | Por favor, ingresa un email válido.                                                                        |
      | correo@mail..com     | Por favor, ingresa un email válido.                                                                        |
      | correo@m$il.com      | Por favor, ingresa un email válido.                                                                        |
      | correo@.com          | Por favor, ingresa un email válido.                                                                        |

  # @blocked_bicepass se excluye por defecto hasta contar con un proveedor/dispositivo BicePass de QA.
  @TestCase=355624 @tc:355624  @blocked_bicepass
  Scenario Outline: Registrar y firmar una transferencia según tipo de apoderado
    Given ingreso al portal empresas
    And inicio sesion para migracion terceros con rut "<rut>" y credencial de entorno "QA_TERCEROS_PASSWORD_APODERADOS"
    And carga correctamente el home banking
    And selecciono la empresa "<empresa>"
    When ingreso a la opcion "Registrar" del submenu "A terceros" del menu "Transferencias"
    And selecciono cuenta de origen en registrar transferencia terceros
    And ingreso email ordenante "a@bice.cl" en registrar transferencia terceros
    And selecciono beneficiario "<beneficiario>" en registrar transferencia terceros
    And ingreso monto a transferir "<monto>" en registrar transferencia terceros
    And ingreso mensaje opcional "comentario opcional" en registrar transferencia terceros
    And presionar boton registrar y firmar en registrar transferencia terceros
    Then visualizo firma de transferencia terceros para beneficiario inscrito "<beneficiario>" y monto "<monto>"
    And autorizo la transferencia terceros con BicePass
    And valido confirmacion de transferencia terceros para usuario "<tipoUsuario>"
    And valido la operacion del comprobante terceros en BD con estado 70 y accion 110
    Examples:
      | rut      | empresa                          | beneficiario             | monto | tipoUsuario   |
      | 4812268K | Soc De Inversiones San Roque Ltda | APABLAZA CRESPILLO ASOC.  | 1     | Monoapoderado |
      | 74699871 | 99.501.840-3                     | prueba qa abril          | 1050  | Firma parcial |

  @TestCase=358303 @tc:358303
  Scenario: Bloquear creación de beneficiario con número de cuenta BICE inválido
    Given ingreso al portal empresas
    And inicio sesion para migracion terceros con rut "0062847549" y credencial de entorno "QA_TERCEROS_PASSWORD_0062847549"
    When ingreso a la opcion "Registrar" del submenu "A terceros" del menu "Transferencias"
    And valido pantalla registrar transferencia a terceros
    And presiono boton nuevo beneficiario en registrar transferencia a terceros
    And ingreso los datos de nuevo beneficiario "Contacto Test" "22909778-4" "Banco BICE" "Cuenta Corriente" "43443334" "qa@qa.cl"
    And presiono boton de agregar nuevo beneficiario
    Then valido el mensaje de error "Por favor, revisa el número de cuenta." en numero de cuenta del beneficiario
    And valido que la creacion del beneficiario fue bloqueada