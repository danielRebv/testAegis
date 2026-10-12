@empresas_express @transferencias
@plan:248381
@suite:266621
Feature: Transferencias - En moneda extranjera a cuentas BICE - Registrar

  @TestCase=284959
  @TagADO=transferencias
  @tc:284959
  Scenario Outline: Validar pantalla de exito en firma monoapoderado para flujo Bice-Bice
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Registrar" del submenu "En moneda extranjera a cuentas BICE" del menu "Transferencias"
    And valido titulo registro de transferencia en moneda extranjera a cuentas BICE
    And selecciono primera cuenta cargo en registrar transferencia moneda extranjera a cuentas BICE
    And ingreso email ordenante "pruebaqa@pruebaqa.cl" en registrar transferencia moneda extranjera a cuentas BICE
    And presiono y escribo "prueba qa" en Elige un beneficiario seleccionando la primera opcion
    And ingreso monto "1" en registrar transferencia moneda extranjera a cuentas BICE
    And presiono boton registrar y firmar transferencia moneda extranjera a cuentas BICE
    Then valido mensaje BICE Pass
    And valido que al autorizar con BICE pass se visualiza el loading indicador
    Examples:
      | rut        | password | empresa                             |
      | 0069663974 | 5678     | Larrain Vial S A Corredora De Bolsa |

    #No se visualiza menesaje esperado con los datos proporcionados
  @TestCase=307123
  @TagADO=transferencias
  @tc:307123
  Scenario Outline: Validacion antifraude con BioCatch - Registro y firma transaccion bloqueada flujo Bice-Bice
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Registrar" del submenu "En moneda extranjera a cuentas BICE" del menu "Transferencias"
    And valido titulo registro de transferencia en moneda extranjera a cuentas BICE
    And selecciono primera cuenta cargo en registrar transferencia moneda extranjera a cuentas BICE
    And ingreso email ordenante "pruebaqa@pruebaqa.cl" en registrar transferencia moneda extranjera a cuentas BICE
    And presiono y escribo "prueba qa " en Elige un beneficiario seleccionando la primera opcion
    And ingreso monto "1" en registrar transferencia moneda extranjera a cuentas BICE
    And presiono boton registrar y firmar transferencia moneda extranjera a cuentas BICE
    Then valido despliegue mensaje "Cerramos la sesión por seguridad"
    Examples:
      | rut        | password | empresa                             |
      | 0069663974 | 5678     | Larrain Vial S A Corredora De Bolsa |

  @TestCase=307124
  @TagADO=transferencias
  @tc:307124
  Scenario Outline: Validar que el skeleton respete los margenes del contenedor en estado de carga
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Registrar" del submenu "En moneda extranjera a cuentas BICE" del menu "Transferencias"
    And selecciono primera cuenta cargo en registrar transferencia moneda extranjera a cuentas BICE
    Then valido se despliegue el skeleton sin desbordar al contenedor
    Examples:
      | rut        | password | empresa                             |
      | 0069663974 | 5678     | Larrain Vial S A Corredora De Bolsa |

  @TestCase=309883
  @TagADO=transferencias
  @tc:309883
  Scenario Outline: Visualizacion de importacion con todas las filas OK
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Registrar" del submenu "En moneda extranjera a cuentas BICE" del menu "Transferencias"
    And valido titulo registro de transferencia en moneda extranjera a cuentas BICE
    And selecciono la opcion de "Importar archivo" en registrar transferencia moneda extranjera a cuentas BICE
    And adjunto el archivo plano "<archivo>" en registrar transferencia moneda extranjera a cuentas BICE
    And valido la pantalla final con su resultado en registrar transferencia moneda extranjera a cuentas BICE
    And selecciono el boton "Registrar" en registrar transferencia moneda extranjera a cuentas BICE
    Then valido que se muestre el total de registro de transferencia
    Examples:
      | rut        | password | empresa                             | archivo                      |
      | 0069663974 | 5678     | Larrain Vial S A Corredora De Bolsa | EUR-USDTef-mx-69663975 5.txt |

  @TestCase=309884
  @TagADO=transferencias
  @tc:309884
  Scenario Outline: Visualizacion de importacion con ERROR
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Registrar" del submenu "En moneda extranjera a cuentas BICE" del menu "Transferencias"
    And valido titulo registro de transferencia en moneda extranjera a cuentas BICE
    And selecciono la opcion de "Importar archivo" en registrar transferencia moneda extranjera a cuentas BICE
    And adjunto el archivo plano "<archivo>" en registrar transferencia moneda extranjera a cuentas BICE
    Then valido que se levante alerta de filas con mensaje de error a corregir
    Examples:
      | rut        | password | empresa                             | archivo                |
      | 0069663974 | 5678     | Larrain Vial S A Corredora De Bolsa | Tef-mx-con errores.txt |

  #Es dependiente de BICEPASS, para validar su guardado de plantilla
  @TestCase=309901
  @tagADO=transferencias
  @tc:309901
  Scenario Outline: Guardar beneficiario cuando la transferencia se libera exitosamente - flujo bice-bice
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Registrar" del submenu "En moneda extranjera a cuentas BICE" del menu "Transferencias"
    And valido titulo registro de transferencia en moneda extranjera a cuentas BICE
    And selecciono primera cuenta cargo en registrar transferencia moneda extranjera a cuentas BICE
    And ingreso email ordenante "pruebaqa@pruebaqa.cl" en registrar transferencia moneda extranjera a cuentas BICE
    And presiono boton "Nuevo beneficiario" en registrar transferencia moneda extranjera a cuentas BICE
    And ingreso nombre o razon social "<nombreRazonSocial>" en registrar a nuevo beneficiario
    And ingreso rut del beneficiario "<rutBeneficiario>" en registrar a nuevo beneficiario
    And ingreso el numero de cuenta "<cuenta>" en registrar a nuevo beneficiario
    And ingreso email del nuevo beneficiario "pruebaqa@pruebaqa.cl" en registrar a nuevo beneficiario
    And presiono boton "Agregar" en registrar a nuevo beneficiario
    And ingreso monto "1" en registrar transferencia moneda extranjera a cuentas BICE
    And presiono boton registrar y firmar transferencia moneda extranjera a cuentas BICE
    And valido mensaje BICE Pass
    Then valido que al autorizar con BICE pass se visualiza el loading indicador
    Examples:
      | rut        | password | empresa                             | nombreRazonSocial | rutBeneficiario | cuenta     |
      | 0069663974 | 5678     | Larrain Vial S A Corredora De Bolsa | Empresa QA SPA    | 926060007       | 1301010849 |


  @TestCase=309902
  @tagADO=transferencias
  @tc:309902
  #Caso dependiente del Test Case = 309901
  Scenario Outline: Realizar transferencia a beneficiario ya existe previamente - flujo bice-bice
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Registrar" del submenu "En moneda extranjera a cuentas BICE" del menu "Transferencias"
    And valido titulo registro de transferencia en moneda extranjera a cuentas BICE
    And selecciono primera cuenta cargo en registrar transferencia moneda extranjera a cuentas BICE
    And ingreso email ordenante "pruebaqa@pruebaqa.cl" en registrar transferencia moneda extranjera a cuentas BICE
    And presiono boton "Nuevo beneficiario" en registrar transferencia moneda extranjera a cuentas BICE
    And ingreso nombre o razon social "<nombreRazonSocial>" en registrar a nuevo beneficiario
    And ingreso rut del beneficiario "<rutBeneficiario>" en registrar a nuevo beneficiario
    And ingreso el numero de cuenta "<cuenta>" en registrar a nuevo beneficiario
    And ingreso email del nuevo beneficiario "pruebaqa@pruebaqa.cl" en registrar a nuevo beneficiario
    And presiono boton "Agregar" en registrar a nuevo beneficiario
    And valido mensaje de beneficiario ya existente
    Then selecciono el boton "Entendido" en registrar transferencia moneda extranjera a cuentas BICE
    Examples:
      | rut        | password | empresa                             | nombreRazonSocial | rutBeneficiario | cuenta     |
      | 0069663974 | 5678     | Larrain Vial S A Corredora De Bolsa | Empresa QA SPA    | 926060007       | 1301010849 |

  @TestCase=344357
  @tc:344357
  @migration_legacy_mx_bice
  Scenario Outline: Bloquear creación de beneficiario MX BICE con datos inválidos
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And ingreso a la opcion "Registrar" del submenu "En moneda extranjera a cuentas BICE" del menu "Transferencias"
    And valido titulo registro de transferencia en moneda extranjera a cuentas BICE
    And presiono boton "Nuevo beneficiario" en registrar transferencia moneda extranjera a cuentas BICE
    And ingreso nombre o razon social "<nombre>" en registrar a nuevo beneficiario
    And ingreso rut del beneficiario "<rutBeneficiario>" en registrar a nuevo beneficiario
    And ingreso el numero de cuenta "<cuenta>" en registrar a nuevo beneficiario
    And ingreso email del nuevo beneficiario "<email>" en registrar a nuevo beneficiario
    And presiono boton "Agregar" en registrar a nuevo beneficiario
    Then valido mensaje de error de nuevo beneficiario MX BICE "<mensaje>"
    And valido que el boton Agregar de nuevo beneficiario MX BICE esta deshabilitado
    Examples:
      | rut      | password | rutBeneficiario | cuenta      | nombre     | email          | mensaje                                        |
      | 59262041 | 5678     | 995393409       | 1307005421  | pruebaQa   | aabb11.com     | Por favor, ingresa un email válido.             |
      | 59262041 | 5678     | 995393409       | 1307005421  |            | prueba@bice.cl | Por favor, ingresa un nombre o razón social.    |
      | 59262041 | 5678     | 995393409       | 1307005421  | $#%pruebaQa | prueba@bice.cl | Por favor, ingresa un nombre o razón social válido. |
      | 59262041 | 5678     | 9259219591      | 1307005421  | pruebaQa   | prueba@bice.cl | Por favor, ingresa un RUT válido.               |
      | 59262041 | 5678     | 995393409       | asdfgh      | pruebaQa   | prueba@bice.cl | Por favor, ingresa un número de cuenta.         |
      | 59262041 | 5678     | 995393409       | 1           | pruebaQa   | prueba@bice.cl | Por favor, revisa el número de cuenta.          |
      | 59262041 | 5678     |                 |             |            |                | Por favor, ingresa un nombre o razón social.    |
      | 59262041 | 5678     | 995393409       | #%&%)=      | pruebaQa   | prueba@bice.cl | Por favor, ingresa un número de cuenta.         |
      | 59262041 | 5678     | 831624000       | 1301011160  | pruebaQa   | prueba@bice.cl | Por favor, revisa el número de cuenta.          |

  @TestCase=344358
  @tc:344358
  @migration_legacy_mx_bice
  Scenario Outline: Agregar y validar un nuevo beneficiario MX BICE
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And ingreso a la opcion "Registrar" del submenu "En moneda extranjera a cuentas BICE" del menu "Transferencias"
    And valido titulo registro de transferencia en moneda extranjera a cuentas BICE
    And presiono boton "Nuevo beneficiario" en registrar transferencia moneda extranjera a cuentas BICE
    And ingreso nombre o razon social "<nombre>" en registrar a nuevo beneficiario
    And ingreso rut del beneficiario "<rutBeneficiario>" en registrar a nuevo beneficiario
    And ingreso el numero de cuenta "<cuenta>" en registrar a nuevo beneficiario
    And ingreso email del nuevo beneficiario "<email>" en registrar a nuevo beneficiario
    And presiono boton "Agregar" en registrar a nuevo beneficiario
    And selecciono beneficiario MX BICE "<nombre>"
    Then valido datos de beneficiario MX BICE "<nombre>" "<rutBeneficiario>" "<cuenta>" "<email>"
    Examples:
      | rut      | password | rutBeneficiario | cuenta     | nombre          | email          |
      | 59262041 | 5678     | 99.539.340-9    | 1307005421 | pruebaQa        |                |
      | 59262041 | 5678     | 79.532.990-0    | 130001041  | pruebaQa        | prueba@qa.cl   |
      | 59262041 | 5678     | 93.020.000-K    | 130002641  | pruebaQa        | prueba@qa.cl   |
      | 59262041 | 5678     | 80.147.100-5    | 1301007198 | pruebaQa        | prueba@qa.cl   |
      | 59262041 | 5678     | 93.020.000-K    | 130002641  | TECNIGEN S A    | prueba@bice.cl |

  @TestCase=344359
  @tc:344359
  @migration_legacy_mx_bice
  Scenario Outline: Doble clic al agregar beneficiario MX BICE no duplica la creación
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And ingreso a la opcion "Registrar" del submenu "En moneda extranjera a cuentas BICE" del menu "Transferencias"
    And valido titulo registro de transferencia en moneda extranjera a cuentas BICE
    And presiono boton "Nuevo beneficiario" en registrar transferencia moneda extranjera a cuentas BICE
    And ingreso nombre o razon social "<nombre>" en registrar a nuevo beneficiario
    And ingreso rut del beneficiario "<rutBeneficiario>" en registrar a nuevo beneficiario
    And ingreso el numero de cuenta "<cuenta>" en registrar a nuevo beneficiario
    And ingreso email del nuevo beneficiario "<email>" en registrar a nuevo beneficiario
    And hago doble clic en Agregar nuevo beneficiario MX BICE
    And selecciono beneficiario MX BICE "<nombre>"
    Then valido datos de beneficiario MX BICE "<nombre>" "<rutBeneficiario>" "<cuenta>" "<email>"
    And valido que el beneficiario MX BICE "<nombre>" "<rutBeneficiario>" "<cuenta>" "<email>" aparece una sola vez
    Examples:
      | rut      | password | rutBeneficiario | cuenta     | nombre   | email |
      | 59262041 | 5678     | 99.539.340-9    | 1307005421 | pruebaQa |       |

  @TestCase=344360
  @tc:344360
  @migration_legacy_mx_bice
  Scenario Outline: Cerrar el modal de nuevo beneficiario MX BICE sin guardar
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And ingreso a la opcion "Registrar" del submenu "En moneda extranjera a cuentas BICE" del menu "Transferencias"
    And valido titulo registro de transferencia en moneda extranjera a cuentas BICE
    And presiono boton "Nuevo beneficiario" en registrar transferencia moneda extranjera a cuentas BICE
    Then valido que el modal nuevo beneficiario MX BICE esta abierto
    When presiono boton "Volver" en registrar a nuevo beneficiario
    Then valido que el modal nuevo beneficiario MX BICE esta cerrado
    Examples:
      | rut      | password |
      | 59262041 | 5678     |
