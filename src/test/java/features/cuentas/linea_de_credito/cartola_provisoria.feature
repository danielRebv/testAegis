@empresas_express @linea_de_credito @cartola_provisoria
@plan:248381
@suite:321002
Feature: Cartola provisoria de Linea de Credito

  @TestCase=259940
  @tagADO=cuentas
  @tc:259940
  Scenario Outline: Cartola Provisoria – mostrar cupo restante junto a cada movimiento
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    When ingreso a la opcion "Cartola provisoria" del submenu "Línea de crédito" del menu "Cuentas"
    And se cargan los movimientos de la cartola provisoria
    Then valido que a cada movimiento se muestra el Saldo posterior a ese movimiento
    Examples:
      | rut        | password | empresa                              |
      | 0069663974 | 5678     | LARRAIN VIAL S A CORREDORA DE BOLSA  |
      | 0051695712 | 5678     | PENTA VIDA CIA DE SEGUROS DE VIDA SA |
      | 0160827378 | Bice2027 | ENTERPRISE FINANCIERA SA             |

  @TestCase=259942
  @tagADO=cuentas
  @tc:259942
  Scenario Outline: Cartola Provisoria – Consistencia de orden y paginador (sin saltos)
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    When ingreso a la opcion "Cartola provisoria" del submenu "Línea de crédito" del menu "Cuentas"
    And se cargan los movimientos de la cartola provisoria
    And cambio la visualizacion por pagina a "<visualizacion>" registros
    Then valido que la visualizacion de registros cambie a "<visualizacion>" registros
    Examples:
      | rut        | password | empresa                             | visualizacion |
      | 0069663974 | 5678     | LARRAIN VIAL S A CORREDORA DE BOLSA | 10            |
      | 0069663974 | 5678     | LARRAIN VIAL S A CORREDORA DE BOLSA | 20            |
      | 0069663974 | 5678     | LARRAIN VIAL S A CORREDORA DE BOLSA | 30            |
      | 0069663974 | 5678     | LARRAIN VIAL S A CORREDORA DE BOLSA | 40            |

  @TestCase=235529
  @tagADO=cuentas
  @tc:235529
  Scenario Outline: Validar visualización de opción Consulta cartola provisoria LOC
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    When selecciono la empresa "<empresa>"
    Then ingreso a la opcion "Cartola provisoria" del submenu "Línea de crédito" del menu "Cuentas"
    Examples:
      | rut        | password | empresa                              |
      | 0069663974 | 5678     | LARRAIN VIAL S A CORREDORA DE BOLSA  |
      | 0051695712 | 5678     | PENTA VIDA CIA DE SEGUROS DE VIDA SA |
      | 0160827378 | Bice2027 | ENTERPRISE FINANCIERA SA             |

  @TestCase=261260
  @tagADO=cuentas
  @tc:261260
  Scenario Outline: Validar visualización del resumen con todos los campos requeridos - cartola provisoria
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    When ingreso a la opcion "Cartola provisoria" del submenu "Línea de crédito" del menu "Cuentas"
    And se cargan los movimientos de la cartola provisoria
    Then se visualiza el resumen con los campos "Moneda,Saldo inicial,Desde,Hasta,Monto aprobado,Monto utilizado,Total cargos,Total abonos"
    Examples:
      | rut        | password | empresa                              |
      | 0069663974 | 5678     | LARRAIN VIAL S A CORREDORA DE BOLSA  |
      | 0051695712 | 5678     | PENTA VIDA CIA DE SEGUROS DE VIDA SA |
      | 0160827378 | Bice2027 | ENTERPRISE FINANCIERA SA             |

  @TestCase=351890
  @tagADO=cuentas
  @tc:351890
  Scenario Outline: Cartola Provisoria – Paginador con una sola pagina
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    When ingreso a la opcion "Cartola provisoria" del submenu "Línea de crédito" del menu "Cuentas"
    And presiono la pagina actual
    Then valido que el boton pagina anterior este deshabilitado
    And valido que el boton pagina siguiente este deshabilitado
    And valido que la pagina actual sea "1"
    Examples:
      | rut       | password |
      | 160827378 | Bice2027 |

  @TestCase=351891
  @tagADO=cuentas
  @tc:351891
  Scenario Outline: Cartola Provisoria – Paginador con mas de una pagina
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    When ingreso a la opcion "Cartola provisoria" del submenu "Línea de crédito" del menu "Cuentas"
    And selecciono una linea de credito para cartola "<lineaCredito>"
    And selecciono la pagina siguiente en cartola
    And presiono la pagina actual
    And valido que la pagina actual sea "2"
    And selecciono la pagina anterior en cartola
    And presiono la pagina actual
    Then valido que la pagina actual sea "1"
    Examples:
      | rut       | password | lineaCredito |
      | 160827378 | Bice2027 | 12001389376  |

  @TestCase=351892
  @tagADO=cuentas
  @tc:351892
  Scenario Outline: Cartola Provisoria – Funcionamiento filtro filas
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    When ingreso a la opcion "Cartola provisoria" del submenu "Línea de crédito" del menu "Cuentas"
    And selecciono una linea de credito para cartola "<lineaCredito>"
    And valido filtro con cantidad de filas "10"
    And cambio la visualizacion por pagina a "20" registros
    And selecciono la pagina siguiente en cartola
    And valido filtro con cantidad de filas "20"
    And selecciono la pagina anterior en cartola
    Then valido filtro con cantidad de filas "20"
    Examples:
      | rut       | password | lineaCredito |
      | 160827378 | Bice2027 | 12001389376  |

  @TestCase=351893
  @tagADO=cuentas
  @tc:351893
  Scenario Outline: Cartola Provisoria – Formato del número de línea de crédito
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    When ingreso a la opcion "Cartola provisoria" del submenu "Línea de crédito" del menu "Cuentas"
    And selecciono una linea de credito para cartola "<lineaCredito>"
    Then valido que se cierre el dropdown linea de credito
    And valido orden opciones lineas de credito dropdown
    And valido linea de credito vigente "<lineaCredito>"
    Examples:
      | rut       | password | lineaCredito |
      | 160827378 | Bice2027 | 12001389376  |

  @TestCase=351894
  @tagADO=cuentas
  @tc:351894
  Scenario Outline: Cartola Provisoria – Valido descarga movimientos
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    When ingreso a la opcion "Cartola provisoria" del submenu "Línea de crédito" del menu "Cuentas"
    And selecciono la opcion de descarga "<archivo>" de la cartola provisoria
    Then valido modal de preparacion de archivo descarga
    And valido archivo "<archivo>" descargado correctamente en cartola provisoria
    And valido el contenido del "<archivo>" descargado correctamente en cartola provisoria
    Examples:
      | rut       | password | archivo |
      | 160827378 | Bice2027 | pdf     |
      | 160827378 | Bice2027 | xlsx    |

  @TestCase=351895
  @tagADO=cuentas
  @tc:351895
  Scenario Outline: Cartola Provisoria – Validar visualización de tooltips en los campos - cartola provisoria
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    When ingreso a la opcion "Cartola provisoria" del submenu "Línea de crédito" del menu "Cuentas"
    Then valido los tooltips del resumen en cartola provisoria
    Examples:
      | rut       | password |
      | 160827378 | Bice2027 |

  @TestCase=351896
  @tagADO=cuentas
  @tc:351896
  Scenario Outline: Cartola Provisoria – Validar visualización de saldos y fechas con formato correspondiente
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    When ingreso a la opcion "Cartola provisoria" del submenu "Línea de crédito" del menu "Cuentas"
    Then valido los saldos de cartola provisoria con formato correcto
    And valido las fechas de cartola provisoria con formato correcto
    Examples:
      | rut       | password |
      | 160827378 | Bice2027 |

  @TestCase=NEW
  @tagADO=cuentas
  Scenario Outline: Cartola Provisoria – Mantener orden de movimientos al paginar
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    When ingreso a la opcion "Cartola provisoria" del submenu "Línea de crédito" del menu "Cuentas"
    And selecciono una linea de credito para cartola "<lineaCredito>"
    And valido que los movimientos esten ordenados correctamente en cartola provisoria
    And selecciono la pagina siguiente en cartola
    Then valido que los movimientos esten ordenados correctamente en cartola provisoria
    Examples:
      | rut       | password | lineaCredito |
      | 160827378 | Bice2027 | 12001389376  |

  @TestCase=NEW
  @tagADO=cuentas
  Scenario Outline: Cartola Provisoria – Consistencia de saldos al navegar
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    When ingreso a la opcion "Cartola provisoria" del submenu "Línea de crédito" del menu "Cuentas"
    And selecciono una linea de credito para cartola "<lineaCredito>"
    And valido los saldos de cartola provisoria con formato correcto
    And selecciono la pagina siguiente en cartola
    And realizo doble click sobre la pagina actual
    Then valido consistencia de los saldos en cartola provisoria
    And valido los saldos de cartola provisoria con formato correcto
    Examples:
      | rut       | password | lineaCredito |
      | 160827378 | Bice2027 | 12001389376  |

  @TestCase=NEW
  @tagADO=cuentas
  Scenario Outline: Cartola Provisoria – Validar rangos de fechas del periodo
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    When ingreso a la opcion "Cartola provisoria" del submenu "Línea de crédito" del menu "Cuentas"
    Then valido que el rango de fechas sea el correspondiente
    Examples:
      | rut       | password |
      | 160827378 | Bice2027 |
