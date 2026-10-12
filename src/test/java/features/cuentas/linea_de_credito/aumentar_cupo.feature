@empresas_express @linea_de_credito @aumentar_cupo
@plan:248381
@suite:321006
Feature: Aumento de cupo de Linea de Credito

  @TestCase=351885
  @tagADO=cuentas
  @tc:351885
  Scenario Outline: Aumentar Cupo – mostrar montos de linea de credito seleccionada
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    When ingreso a la opcion "Aumentar cupo" del submenu "Línea de crédito" del menu "Cuentas"
    And valido titulo de la seccion aumentar cupo
    And selecciono una linea de credito "<lineaCredito>"
    Then valido que se muestre los montos de la linea de credito
    Examples:
      | rut       | password | lineaCredito |
      | 160827378 | Bice2027 | 12001365213  |

  @TestCase=351886
  @tagADO=cuentas
  @tc:351886
  Scenario Outline: Aumentar Cupo – Validar ingreso de monto válido
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    When ingreso a la opcion "Aumentar cupo" del submenu "Línea de crédito" del menu "Cuentas"
    And selecciono una linea de credito "<lineaCredito>"
    And ingreso el monto a aumentar "<monto>"
    Then valido que el boton solicitar se encuentre habilitado
    Examples:
      | rut       | password | lineaCredito | monto     |
      | 160827378 | Bice2027 | 12001365213  | 100       |
      | 160827378 | Bice2027 | 12001365213  | 999999999 |

  @TestCase=351887
  @tagADO=cuentas
  @tc:351887
  Scenario Outline: Aumentar Cupo – Validar ingreso de monto inválido
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    When ingreso a la opcion "Aumentar cupo" del submenu "Línea de crédito" del menu "Cuentas"
    And selecciono una linea de credito "<lineaCredito>"
    And ingreso el monto a aumentar "<monto>"
    And selecciono el boton "Solicitar"
    Then valido que el boton solicitar se encuentre deshabilitado
    And valido mensaje de error monto aumentar "<mensajeError>"
    Examples:
      | rut       | password | lineaCredito | monto | mensajeError                |
      | 160827378 | Bice2027 | 12001365213  | 0     | Por favor, ingresa un monto |
      | 160827378 | Bice2027 | 12001365213  |       | Por favor, ingresa un monto |

  @TestCase=351888
  @tagADO=cuentas
  @tc:351888
  Scenario Outline: Aumentar Cupo – Validar cambio de monto inválido a válido
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    When ingreso a la opcion "Aumentar cupo" del submenu "Línea de crédito" del menu "Cuentas"
    And selecciono una linea de credito "<lineaCredito>"
    And ingreso el monto a aumentar "<primerMonto>"
    And selecciono el boton "Solicitar"
    And valido que el boton solicitar se encuentre deshabilitado
    And valido mensaje de error monto aumentar "<mensajeError>"
    And ingreso el monto a aumentar "<segundoMonto>"
    Then valido que el boton solicitar se encuentre habilitado
    Examples:
      | rut       | password | lineaCredito | primerMonto | segundoMonto | mensajeError                |
      | 160827378 | Bice2027 | 12001365213  | 0           | 100          | Por favor, ingresa un monto |

  @TestCase=351889
  @tagADO=cuentas
  @tc:351889
  Scenario Outline: Aumentar Cupo – Mostrar seleccion dropdown de multiples lineas
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    When ingreso a la opcion "Aumentar cupo" del submenu "Línea de crédito" del menu "Cuentas"
    Then valido que el cambio de lineas se haga correctamente entre "<lineaCredito>" y "<lineaCredito2>"
    Examples:
      | rut       | password | lineaCredito | lineaCredito2 |
      | 160827378 | Bice2027 | 12001365213  | 12001389376   |

  @TestCase=NEW
  @tagADO=cuentas
  Scenario Outline: Aumentar Cupo – Validar cambio de monto valido a invalido
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    When ingreso a la opcion "Aumentar cupo" del submenu "Línea de crédito" del menu "Cuentas"
    And selecciono una linea de credito "<lineaCredito>"
    And ingreso el monto a aumentar "<primerMonto>"
    And valido que el boton solicitar se encuentre habilitado
    And ingreso el monto a aumentar "<segundoMonto>"
    And selecciono el boton "Solicitar"
    Then valido que el boton solicitar se encuentre deshabilitado
    And valido mensaje de error monto aumentar "<mensajeError>"
    Examples:
      | rut       | password | lineaCredito | primerMonto | segundoMonto | mensajeError                |
      | 160827378 | Bice2027 | 12001365213  | 100         | 0            | Por favor, ingresa un monto |