@portal_empresas_express @alto_valor @registrar
@plan:248381
@suite:267293
Feature: Portal Empresas Express - Bice alto valor - Tranferencia LBTR

  ## Falta automatizacion de BICE pass y se deja botón bloqueado de registrar otra transferencia, esto para cuando quisiera realizar esa casuistica##
  @TestCase=284954
  @tagADO=transferencia
  @tc:284954
  Scenario Outline: Validacion registros TF de alto valor para empresas
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And ingreso a la opcion "Registrar" del submenu "De alto valor" del menu "Transferencias"
    And selecciono radio button como va a registrar "<registrar>"
    And selecciono desde la cuenta "<nombre_o_rut>" busca por nombre o RUT tf alto Valor
    And selecciono cual es el metodo de pago "<metodo_pago>" tf alto valor
    And selecciono cuenta de cargo plantilla beneficiario "2" tranferencia de alto valor
    And ingreso monto a transferir en tf alto valor "<monto>"
    And ingreso email de ordenante tf alto valor "<email>"
    And ingreso detalle tef de alto valor "<detalle>"
    And selecciono boton continuar tf alto valor
    And valido que muestre los datos del beneficiario "<nombre_o_rut>"
    And valido monto a tranferir de alto valor LBTR "<monto>"
    And valido que muestre los datos para tranferir "<monto>" y "<detalle>"
    And selecciono boton registrar tf alto valor
    And revisar firmas pendientes tf alto valor
    #And seleccionar boton registrar otra tranferencia
    And selecciono el registro "1" del beneficiario "<beneficiario>" para firmar
    And selecciono botón desplegar informacion registrada
    And valido que el email de aviso sea el del beneficiario "<email_aviso>"
    Then seleccionar boton firmar tf de alto valor
    Examples:
      | rut      | password | registrar | nombre_o_rut   | metodo_pago | detalle   | monto  | email            | beneficiario   | email_aviso           |
      | 59262041 | 5678     | plantilla | 99.541.950-5   | simple      | TF prueba | 100000 | jose@pruebaQA.cl | Profesores SPA | mematuranaqex@bice.cl |
      | 59262041 | 5678     | plantilla | Profesores SPA | simple      | TF prueba | 300000 | jose@pruebaQA.cl | Profesores SPA | mematuranaqex@bice.cl |

  @TestCase=284955
  @tagADO=transferencia
  @tc:284955
  Scenario Outline: Validar  campo Monto al copiar y pegar  con formatos  validos
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And ingreso a la opcion "Registrar" del submenu "De alto valor" del menu "Transferencias"
    And selecciono radio button como va a registrar "<registrar>"
    And selecciono desde la cuenta "<nombre_o_rut>" busca por nombre o RUT tf alto Valor
    And selecciono cual es el metodo de pago "<metodo_pago>" tf alto valor
    And selecciono cuenta de cargo plantilla beneficiario "2" tranferencia de alto valor
    And valido tooltips de puedes copiar y pegar montos
    And ingreso monto a transferir en tf alto valor "<monto>"
    Then valido monto esperado "<monto esperado>" en tf de alto valor
    Examples:
      | rut       | password | registrar | nombre_o_rut | metodo_pago | monto       | monto esperado |
      | 131293038 | 5678     | plantilla | CAMPODONICO  | simple      | $ 4.000.000 | $4.000.000     |
      | 131293038 | 5678     | plantilla | CAMPODONICO  | simple      | 4000000     | $4.000.000     |
      | 131293038 | 5678     | plantilla | CAMPODONICO  | simple      | 4.000.000   | $4.000.000     |
      | 131293038 | 5678     | plantilla | CAMPODONICO  | simple      | 4.000000    | $4.000.000     |
      | 131293038 | 5678     | plantilla | CAMPODONICO  | simple      | 4,000,000   | $4.000.000     |

  @TestCase=284956
  @tagADO=transferencia
  @tc:284956
  Scenario Outline: Validar mejoras de busqueda scroll cuando son mas de 100 respuestas plantilla beneficiarios
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Registrar" del submenu "De alto valor" del menu "Transferencias"
    And selecciono radio button como va a registrar "<registrar>"
    And realiza scroll hasta el final del listado de plantillas visibles
    Then el sistema carga y visualiza el listado completo de plantillas
    Examples:
      | rut       | password | registrar | empresa                                  |
      | 131293038 | 5678     | plantilla | BICE INVERSIONES CORREDORES DE BOLSA S A |

  @TestCase=284957
  @tagADO=transferencia
  @tc:284957
  Scenario Outline: Validar mejoras de busqueda scroll cuando son mas de 100 respuestas en multiples beneficiarios
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And ingreso a la opcion "Registrar" del submenu "De alto valor" del menu "Transferencias"
    And selecciono radio button como va a registrar "<registrar>"
    And selecciono cuenta de cargo para tf de multiples beneficiario "<MBCuentaCargo>"
    And ingreso email de ordenante tf alto valor registro multiple "<emailOrdenante>"
    And realiza scroll hasta el final del listado de plantillas visibles en registro multiple
    Then el sistema carga y visualiza el listado completo de plantillas en registro multiple
    Examples:
      | rut       | password | registrar | MBCuentaCargo | emailOrdenante          |
      | 135567469 | bice01   | multiple  | 01-25146-5    | jose.erices@gmail.com   |
      | 135567469 | bice01   | multiple  | 01-28837-7    | pruebaQA@gmail.com      |
      | 131293038 | 5678     | multiple  | 01-10185-4    | validar.input@gmail.com |

  @TestCase=307108
  @tagADO=transferencia
  @tc:307108
  Scenario Outline: Validar mejoras de busqueda scroll cuando son mas de 100 respuestas en multiples beneficiarios con cambio de empresas
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Registrar" del submenu "De alto valor" del menu "Transferencias"
    And selecciono radio button como va a registrar "<registrar>"
    And selecciono cuenta de cargo para tf de multiples beneficiario "<MBCuentaCargo>"
    And ingreso email de ordenante tf alto valor registro multiple "<emailOrdenante>"
    And realiza scroll hasta el final del listado de plantillas visibles en registro multiple
    Then el sistema carga y visualiza el listado completo de plantillas en registro multiple
    Examples:
      | rut       | password | registrar | MBCuentaCargo | empresa                                  | emailOrdenante        |
      | 131293038 | 5678     | multiple  | 01-00215-5    | BICE INVERSIONES CORREDORES DE BOLSA S A | jose.erices@gmail.com |
      | 135567469 | bice01   | multiple  | 01-25146-5    | A F P CUPRUM S A                         | jose.erices@gmail.com |

  @TestCase=284958
  @tagADO=transferencia
  @tc:284958
  Scenario Outline: Validar importando datos con archivo con ultima linea exitoso con MonoApoderado
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And ingreso a la opcion "Registrar" del submenu "De alto valor" del menu "Transferencias"
    And selecciono radio button como va a registrar "<registrar>"
    And adjunto el archivo plano "<archivo>"
    And selecciono boton de importar TF alto valor "Confirmar"
    Then valido el mensaje "Las transferencias quedaron registradas y pendientes de firmas"
    Examples:
      | rut        | password | registrar | archivo             |
      | 0079861855 | 5678     | importar  | tef_lbtr_TestQA.txt |

  @TestCase=307109
  @tagADO=transferencia
  @tc:307109
  Scenario Outline: TEF - LBTR - Registrar - validar Mejoras de busqueda scroll cuando son mas de 100 respuestas y menos de 999
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And ingreso a la opcion "Registrar" del submenu "De alto valor" del menu "Transferencias"
    And selecciono radio button como va a registrar "<registrar>"
    And realiza scroll hasta el final del listado de plantillas para tf de alto valor
    Then el sistema carga y visualiza el listado completo de plantillas para tf de alto valor
    Examples:
      | rut       | password | registrar |
      | 135567469 | bice01   | plantilla |
      | 60623538  | 5678     | plantilla |

  @TestCase=307110
  @tagADO=transferencia
  @tc:307110
  Scenario Outline: TEF - LBTR - Registrar - Validar  Buscador de plantillas por nombre o Rut
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And ingreso a la opcion "Registrar" del submenu "De alto valor" del menu "Transferencias"
    And selecciono radio button como va a registrar "<registrar>"
    And selecciono desde la cuenta "<nombre_o_rut>" busca por nombre o RUT tf alto Valor
    And selecciono cual es el metodo de pago "<metodo_pago>" tf alto valor
    And selecciono cuenta de cargo plantilla beneficiario "2" tranferencia de alto valor
    And ingreso monto a transferir en tf alto valor "<monto>"
    And ingreso email de ordenante tf alto valor "<email>"
    And ingreso detalle tef de alto valor "<detalle>"
    Then selecciono boton continuar tf alto valor
    Examples:
      | rut      | password | registrar | nombre_o_rut   | metodo_pago | detalle   | monto  | email            |
      | 59262041 | 5678     | plantilla | 99.541.950-5   | simple      | TF prueba | 100000 | jose@pruebaQA.cl |
      | 59262041 | 5678     | plantilla | Profesores SPA | simple      | TF prueba | 300000 | jose@pruebaQA.cl |
      | 59262041 | 5678     | plantilla | Profesores SPA | simple      | TF prueba | 300000 | jose@pruebaQA.cl |
