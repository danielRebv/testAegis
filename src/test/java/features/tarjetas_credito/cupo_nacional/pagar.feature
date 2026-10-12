@portal_empresas @tarjetas_de_credito @cupo_nacional @pagar
@plan:248381
@suite:340342
Feature: Tarjeta Credito - Pago Nacional - Pagar

  @TestCase=307101
  @tagADO=tarjetas_credito
  @tc:307101
  Scenario Outline: Tarjeta Credito - Visualizar skeleton hasta la carga exitosa
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<pass>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Pagar" del submenu "Cupo nacional" del menu "Tarjetas de crédito"
    Then visualizo eskeleton en las secciones "Elige la tarjeta a pagar" "Elige un medio de pago" y "Elige cuánto vas a pagar"
    And valido que secciones carguen correctamente
    Examples:
      | rut        | pass | empresa                                  |
      | 0071283690 | 5678 | ASES E INV FERNANDO ANDRES CONTARDO DIAZ |

  @TestCase=307102
  @tagADO=tarjetas_credito
  @tc:307102
  Scenario Outline: Tarjeta Credito - Cambiar tarjeta de credito
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<pass>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Pagar" del submenu "Cupo nacional" del menu "Tarjetas de crédito"
    And visualizo datos en cuenta corriente
    And presiono en Elige una tarjeta
    And visualizo las opciones de tarjeta en orden alfabetico
    Then valido que muestra el numero ofuscado detallando solo los ultimos 4 digitos
    And valido que al seleccionar cuenta "<nroCuenta>" los datos en la cuenta corriente no se haya modificado
    And valido que al seleccionar otra cuenta "<nroCuentaDos>" los datos en la cuenta corriente no se haya modificado
    Examples:
      | rut        | pass | empresa                                  | nroCuenta | nroCuentaDos |
      | 0071283690 | 5678 | ASES E INV FERNANDO ANDRES CONTARDO DIAZ | 0250      | 0269         |

  @TestCase=307103
  @tagADO=tarjetas_credito
  @tc:307103
  Scenario Outline: Tarjeta Credito - Seleccionar tarjeta de credito
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<pass>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Pagar" del submenu "Cupo nacional" del menu "Tarjetas de crédito"
    And selecciono tarjeta de credito "<nroCuenta>"
    Then valido despliegue de cupo utilizado, cupo disponible, cupo total
    And valido carga de "fechas de facturacion y vencimiento - pago automatico - valor del total facuturado y el monto minimo"
    Examples:
      | rut        | pass | empresa                                  | nroCuenta |
      | 0071283690 | 5678 | ASES E INV FERNANDO ANDRES CONTARDO DIAZ | 0250      |

  @TestCase=307104
  @tagADO=tarjetas_credito
  @tc:307104
  Scenario Outline: Tarjeta Credito - Validar tarjeta sin PAC ni sobregiro
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<pass>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Pagar" del submenu "Cupo nacional" del menu "Tarjetas de crédito"
    And visualizo boton pagar deshabilitado
    And selecciono tarjeta de credito "<nroCuenta>"
    And selecciono "Otro monto" en la seccion Elige cuanto vas a pagar
    And ingreso otro monto valido sin usar sobregiro "10000"
    Then valido que el boton Pagar se habilita
    And valido que no aaprece mensaje informativo en la parte superior
    And valido que al presionar boton pagar aparece un spinner en el boton
    Examples:
      | rut        | pass | empresa                                  | nroCuenta |
      | 0071283690 | 5678 | ASES E INV FERNANDO ANDRES CONTARDO DIAZ | 0250      |

  @TestCase=307105
  @tagADO=tarjetas_credito
  @tc:307105
  Scenario Outline: Tarjeta Credito - Selector Monto - Validar Otro monto es mayor al cupo utilizado
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<pass>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Pagar" del submenu "Cupo nacional" del menu "Tarjetas de crédito"
    And selecciono tarjeta de credito "<nroCuenta>"
    And selecciono "Otro monto" en la seccion Elige cuanto vas a pagar
    And ingreso otro monto que sobrepase el monto utilizado
    Then valido que aparezca mensaje de alerta "Ingresa un monto que no exceda el cupo utilizado."
    And visualizo boton pagar deshabilitado
    Examples:
      | rut        | pass | empresa                                  | nroCuenta |
      | 0071283690 | 5678 | ASES E INV FERNANDO ANDRES CONTARDO DIAZ | 0250      |

  @TestCase=307106
  @tagADO=tarjetas_credito
  @tc:307106
  Scenario Outline: Tarjeta Credito - Visualizar selector de TC sin listado desplegado por cliente con una sola TC
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<pass>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Pagar" del submenu "Cupo nacional" del menu "Tarjetas de crédito"
    And visualizo la unica tc del cliente preseleccionada
    Then valido que no se puede desplegar opciones de tarjeta
    Examples:
      | rut        | pass | empresa                      |
      | 0151828604 | 5678 | CONSTRUCTORA GUINDO SANTO SA |

  @TestCase=307107
  @tagADO=tarjetas_credito
  @tc:307107
  Scenario Outline: Tarjeta Credito - Selector Monto - Validar Tarjeta sin PAC
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<pass>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Pagar" del submenu "Cupo nacional" del menu "Tarjetas de crédito"
    And visualizo la unica tc del cliente preseleccionada
    Then valido que no se puede desplegar opciones de tarjeta
    Examples:
      | rut        | pass | empresa                      |
      | 0151828604 | 5678 | CONSTRUCTORA GUINDO SANTO SA |

  @TestCase=309881
  @tagADO=tarjetas_credito
  @tc:309881
  Scenario Outline: Tarjeta Credito - Validar apoderado sin tarjetas disponibles
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<pass>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Pagar" del submenu "Cupo nacional" del menu "Tarjetas de crédito"
    Then valido que se muestre mensaje "Aun no hay contratada una tarjeta de credito"
    Examples:
      | rut        | pass | empresa                                  |
      | 0093513665 | 5678 | BICE INVERSIONES CORREDORES DE BOLSA S A |

  @TestCase=349968
  @tagADO=tarjetas_credito
  @tc:349968
  Scenario Outline: Tarjeta Credito - Acceso a pagar cupo nacional segun permisos
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<pass>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Pagar" del submenu "Cupo nacional" del menu "Tarjetas de crédito"
    Then valido respuesta de acceso "Pagar tarjeta de crédito" en pagar tarjeta de credito
    Examples:
      | rut      | pass    | empresa                                 |
      | 71283690 | 9876Tc@ | Ases E Inv Fernando Andres Contardo Diaz |
