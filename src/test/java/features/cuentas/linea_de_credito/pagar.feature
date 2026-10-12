@empresas_express @linea_de_credito @pagar
@plan:248381
@suite:321005
Feature: Pagar Linea de Credito

  @TestCase=351897
  @tagADO=cuentas
  @tc:351897
  Scenario Outline: Pantalla de pago – Ingreso monto manual invalido
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    When ingreso a la opcion "Pagar" del submenu "Línea de crédito" del menu "Cuentas"
    And selecciono una cuenta cargo para pago "<cuentaCargo>"
    And selecciono una linea de credito para pago "<lineaCredito>"
    And selecciono la opcion otro monto
    And ingreso el monto de pago "<monto>"
    And selecciono el boton "Pagar"
    Then valido mensaje de error monto pago "<mensajeError>"
    Then valido que el boton pagar se encuentre deshabilitado
    Examples:
      | rut       | password | lineaCredito | cuentaCargo | monto     | mensajeError                         |
      | 160827378 | Bice2027 | 12001365213  | 01-36521-5  | 0         | Por favor, ingresa el monto a pagar  |
      | 160827378 | Bice2027 | 12001365213  | 01-36521-5  |           | Por favor, ingresa el monto a pagar  |
      | 160827378 | Bice2027 | 12001365213  | 01-36521-5  | 999999999 | El monto excede el límite permitido. |

  @TestCase=351898
  @tagADO=cuentas
  @tc:351898
  Scenario Outline: Pantalla de pago – Ingreso monto manual valido
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    When ingreso a la opcion "Pagar" del submenu "Línea de crédito" del menu "Cuentas"
    And selecciono una cuenta cargo para pago "<cuentaCargo>"
    And selecciono una linea de credito para pago "<lineaCredito>"
    And selecciono la opcion otro monto
    And ingreso el monto de pago "<monto>"
    And selecciono el boton "Pagar"
    Then valido que el boton pagar se encuentre habilitado
    Examples:
      | rut       | password | lineaCredito | cuentaCargo | monto |
      | 160827378 | Bice2027 | 12001365213  | 01-36521-5  | 100   |

  @TestCase=351899
  @tagADO=cuentas
  @tc:351899
  Scenario Outline: Pantalla de pago – Carga exitosa de pantalla de pago
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    When ingreso a la opcion "Pagar" del submenu "Línea de crédito" del menu "Cuentas"
    Then valido que aparece la seccion pago correctamente
    Examples:
      | rut       | password |
      | 160827378 | Bice2027 |

  @TestCase=351900
  @tagADO=cuentas
  @tc:351900
  Scenario Outline: Pantalla de pago – Confirmar pago
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    When ingreso a la opcion "Pagar" del submenu "Línea de crédito" del menu "Cuentas"
    And selecciono una cuenta cargo para pago "<cuentaCargo>"
    And selecciono una linea de credito para pago "<lineaCredito>"
    And selecciono la opcion otro monto
    And ingreso el monto de pago "<monto>"
    And selecciono el boton "Pagar"
    And valido que el boton pagar se encuentre habilitado
    And selecciono el boton "Pagar"
    Then valido el mensaje de pago exitoso
    Examples:
      | rut       | password | lineaCredito | cuentaCargo | monto |
      | 160827378 | Bice2027 | 12001389376  | 01-36521-5  | 100   |

  @TestCase=351901
  @tagADO=cuentas
  @tc:351901
  Scenario Outline: Pantalla de pago – No seleccionar cuenta cargo
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    When ingreso a la opcion "Pagar" del submenu "Línea de crédito" del menu "Cuentas"
    And selecciono opcion vacia en cuenta cargo
    Then valido mensaje de error campo obligatorio "<mensajeError>"
    Examples:
      | rut       | password | mensajeError                         |
      | 160827378 | Bice2027 | Por favor, elige una cuenta de cargo |

  @TestCase=351902
  @tagADO=cuentas
  @tc:351902
  Scenario Outline: Pantalla de pago – No seleccionar línea de crédito
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    When ingreso a la opcion "Pagar" del submenu "Línea de crédito" del menu "Cuentas"
    And selecciono una cuenta cargo para pago "<cuentaCargo>"
    And selecciono opcion vacia en linea credito
    Then valido mensaje de error campo obligatorio "<mensajeError>"
    Examples:
      | rut       | password | mensajeError                          | cuentaCargo |
      | 160827378 | Bice2027 | Por favor, elige una línea de crédito | 01-36521-5  |

  @TestCase=351903
  @tagADO=cuentas
  @tc:351903
  Scenario Outline: Pantalla de pago – Visualizar multiples cuentas y saldo cuenta de cargo seleccionada
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    When ingreso a la opcion "Pagar" del submenu "Línea de crédito" del menu "Cuentas"
    And despliego las cuenta cargo
    And valido que muestre mas de una cuenta cargo
    And selecciono una cuenta cargo para pago "<cuentaCargo>"
    Then valido monto total disponible de cuenta cargo
    Examples:
      | rut       | password | cuentaCargo |
      | 160827378 | Bice2027 | 01-36521-5  |

  @TestCase=351904
  @tagADO=cuentas
  @tc:351904
  Scenario Outline: Pantalla de pago – Mostrar funcionamiento de dropdown linea de credito
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    When ingreso a la opcion "Pagar" del submenu "Línea de crédito" del menu "Cuentas"
    And valido que la linea de credito este deshabilitada
    And selecciono una cuenta cargo para pago "<cuentaCargo>"
    And despliego las lineas de credito
    Then valido que muestre mas de una linea de credito
    Examples:
      | rut       | password | cuentaCargo |
      | 160827378 | Bice2027 | 01-36521-5  |

  @TestCase=351905
  @tagADO=cuentas
  @tc:351905
  Scenario Outline: Pantalla de pago – Selección monto total utilizado
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    When ingreso a la opcion "Pagar" del submenu "Línea de crédito" del menu "Cuentas"
    And selecciono una cuenta cargo para pago "<cuentaCargo>"
    And selecciono una linea de credito para pago "<lineaCredito>"
    And selecciono la opcion monto total
    Then valido que el monto total sea igual al cupo utilizado
    Examples:
      | rut       | password | lineaCredito | cuentaCargo |
      | 160827378 | Bice2027 | 12001389376  | 01-36521-5  |

  @TestCase=351906
  @tagADO=cuentas
  @tc:351906
  Scenario Outline: Pantalla de pago – Selección monto total utilizado
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    When ingreso a la opcion "Pagar" del submenu "Línea de crédito" del menu "Cuentas"
    And selecciono una cuenta cargo para pago "<cuentaCargo>"
    And selecciono una linea de credito para pago "<lineaCredito>"
    Then valido que se muestre los montos de la linea de credito
    Examples:
      | rut       | password | lineaCredito | cuentaCargo |
      | 160827378 | Bice2027 | 12001365213  | 01-36521-5  |
