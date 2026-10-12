@portal_empresas_express @consultar @movimientos
@plan:248381
@suite:339693
Feature: Portal Empresas Express - Bice Inversiones - Resumen de inversiones - Movimientos titulos

  @TestCase=284884
  @tagADO=inversiones
  @tc:284884
  Scenario Outline: Validacion opcion de movimientos titulo y descarga de archivos
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Movimientos" del submenu "Resumen de inversiones" del menu "BICE Inversiones"
    And selecciono la cuenta de inversion numero "<cuenta>"
    And selecciono el filtro de anio "<anio>" y mes "<mes>"
    Then valido el resultado de movimientos con descarga de PDF con titulo "Comprobante de Solicitud de Aporte" o tabla vacia
    Examples:
      | rut        | password | empresa               | cuenta | anio | mes     |
      | 0047741327 | 5678     | INMOBILIARIA CANTERAS | 1      | 2026 | Marzo   |
      | 0047741327 | 5678     | INMOBILIARIA CANTERAS | 2      | 2023 | Febrero |

  @TestCase=284885
  @tagADO=inversiones
  @tc:284885
  #Se realizo un mock para validar las otras cuentas bloqueada, filtros funcionan sin inconvenientes#
  Scenario Outline: Validacion de filtros por instrumento en tabla Movimientos de Titulo
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Movimientos" del submenu "Resumen de inversiones" del menu "BICE Inversiones"
    And seleciono en la tabla el desplegable instrumento
    And selecciono checkbox "<instrumento>"
    And selecciono boton aplicar filtros
    And se valida que la tabla muestre la lista filtrada "<instrumento>"
    And seleciono en la tabla el desplegable instrumento
    Then selecciono limpiar filtros
    Examples:
      | rut        | password | empresa               | instrumento                  |
      | 0047741327 | 5678     | INMOBILIARIA CANTERAS | Acc Mundo Sus Clasica        |
      | 0047741327 | 5678     | INMOBILIARIA CANTERAS | Liquidez Pesos Inversionista |
      | 0047741327 | 5678     | INMOBILIARIA CANTERAS | Renta Uf Clasica             |
      | 0047741327 | 5678     | INMOBILIARIA CANTERAS | Liquidez Pesos Clasica       |

  @TestCase=284886
  @tagADO=inversiones
  @tc:284886
  Scenario Outline: Validacion de paginador y cantidad de hojas en tabla Movimientos de Titulo
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Movimientos" del submenu "Resumen de inversiones" del menu "BICE Inversiones"
    And selecciono la página "<numero>" de la tabla
    And valido que la página activa sea la "<numero>"
    Then cambio la cantidad de filas por página a "<filas>"
    Examples:
      | rut        | password | empresa                          | filas | numero |
      | 0072762487 | 5678     | AGRICOLA Y ASESORIAS VP LIMITADA | 10    | 2      |
      | 0072762487 | 5678     | AGRICOLA Y ASESORIAS VP LIMITADA | 15    | 3      |
      | 0072762487 | 5678     | AGRICOLA Y ASESORIAS VP LIMITADA | 20    | 4      |

  @TestCase=284887
  @tagADO=inversiones
  @tc:284887
  Scenario Outline: Validacion de movimientos de caja selectores paginador y cambio de paginas por fila Dolares o Pesos
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Movimientos" del submenu "Resumen de inversiones" del menu "BICE Inversiones"
    And selecciono la pestana movimientos de caja
    And selecciono la moneda en movimientos de caja Pesos "<monedas>"
    And selecciono la página "<numero>" de la tabla
    And valido que la página activa sea la "<numero>"
    Then cambio la cantidad de filas por página a "<filas>"
    Examples:
      | rut        | password | empresa                          | filas | numero | monedas |
      | 0072762487 | 5678     | AGRICOLA Y ASESORIAS VP LIMITADA | 10    | 2      | Dólares |
      | 0072762487 | 5678     | AGRICOLA Y ASESORIAS VP LIMITADA | 15    | 1      | Dólares |
      | 0072762487 | 5678     | AGRICOLA Y ASESORIAS VP LIMITADA | 20    | 1      | Dólares |
      | 0072762487 | 5678     | AGRICOLA Y ASESORIAS VP LIMITADA | 10    | 2      | Pesos   |
      | 0072762487 | 5678     | AGRICOLA Y ASESORIAS VP LIMITADA | 15    | 2      | Pesos   |
      | 0072762487 | 5678     | AGRICOLA Y ASESORIAS VP LIMITADA | 20    | 1      | Pesos   |

  @TestCase=284888
  @tagADO=inversiones
  @tc:284888
  Scenario Outline: Validacion de filtros por categoria en tabla Movimientos de caja en Dolares o Pesos
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Movimientos" del submenu "Resumen de inversiones" del menu "BICE Inversiones"
    And selecciono la pestana movimientos de caja
    And selecciono la moneda en movimientos de caja Pesos "<monedas>"
    And seleciono en la tabla el desplegable categoria
    And selecciono checkbox "<categoria>"
    And selecciono boton aplicar filtros
    And seleciono en la tabla el desplegable categoria
    Then selecciono limpiar filtros
    Examples:
      | rut        | password | empresa                          | monedas | categoria |
      | 0072762487 | 5678     | AGRICOLA Y ASESORIAS VP LIMITADA | Pesos   | Abono     |
      | 0072762487 | 5678     | AGRICOLA Y ASESORIAS VP LIMITADA | Pesos   | Cargo     |
      | 0072762487 | 5678     | AGRICOLA Y ASESORIAS VP LIMITADA | Dólares | Abono     |
      | 0072762487 | 5678     | AGRICOLA Y ASESORIAS VP LIMITADA | Dólares | Cargo     |

  @TestCase=284889
  @tagADO=inversiones
  @tc:284889
  Scenario Outline: Validacion de movimientos de Caja no tienes habilitada la seccion
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Movimientos" del submenu "Resumen de inversiones" del menu "BICE Inversiones"
    And validamos el mensaje aun no tienes habilitada la seccion
    And seleccionamos boton con nombre ir a inicio
    Then valido redireccion al inicio
    Examples:
      | rut        | password | empresa             |
      | 0072762487 | 5678     | COMERCIAL A P S S A |

  @TestCase=284890
  @tagADO=inversiones
  @tc:284890
  Scenario Outline: Validacion de movimientos Caja tabla columna monto Pesos o Dolares
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Movimientos" del submenu "Resumen de inversiones" del menu "BICE Inversiones"
    And selecciono la pestana movimientos de caja
    And selecciono la cuenta de inversion numero "<cuenta>"
    And selecciono el filtro de anio "<anio>" y mes "<mes>"
    And selecciono la moneda en movimientos de caja Pesos "<monedas>"
    And seleciono columna  monto clickeable de menor a mayor
    Then valido el resultado de movimientos de caja monto Dolares o Pesos
    Examples:
      | rut        | password | empresa                          | cuenta | anio | mes   | monedas |
      | 0072762487 | 5678     | AGRICOLA Y ASESORIAS VP LIMITADA | 1      | 2026 | Marzo | Dólares |
      | 0072762487 | 5678     | AGRICOLA Y ASESORIAS VP LIMITADA | 1      | 2026 | Marzo | Pesos   |

  @TestCase=284891
  @tagADO=inversiones
  @tc:284891
  Scenario Outline: Validacion operaciones en proceso descarga de PDF y validar tabla vacia
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Movimientos" del submenu "Resumen de inversiones" del menu "BICE Inversiones"
    And selecciono la pestana operaciones en proceso
    And selecciono la cuenta de inversion numero "<cuenta>"
    Then valido el resultado de movimientos con descarga de PDF con titulo "Comprobante de Solicitud de Aporte" o tabla vacia
    Examples:
      | rut        | password | empresa               | cuenta |
      | 0072762487 | 5678     | INVERSIONES MARDOS SA | 1      |
      | 0072762487 | 5678     | INVERSIONES MARDOS SA | 2      |

  @TestCase=284892
  @tagADO=inversiones
  @tc:284892
  Scenario Outline: Validacion de operaciones en proceso selectores paginador y cambio de paginas por fila
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Movimientos" del submenu "Resumen de inversiones" del menu "BICE Inversiones"
    And selecciono la pestana operaciones en proceso
    And selecciono la página "<numero>" de la tabla
    And valido que la página activa sea la "<numero>"
    Then cambio la cantidad de filas por página a "<filas>"
    Examples:
      | rut        | password | empresa               | filas | numero |
      | 0072762487 | 5678     | INVERSIONES MARDOS SA | 10    | 2      |
      | 0072762487 | 5678     | INVERSIONES MARDOS SA | 15    | 3      |
      | 0072762487 | 5678     | INVERSIONES MARDOS SA | 20    | 5      |

  @TestCase=325881
  @tagADO=inversiones
  @tc:325881
  Scenario Outline: Movimientos - Visualizar mensaje de cliente sin movimientos de caja en todos los productos base
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Movimientos" del submenu "Resumen de inversiones" del menu "BICE Inversiones"
    When selecciono la pestana movimientos de caja
    Then selecciono el tab "Cuenta de inversión" y valido mensaje "No registramos movimientos de caja"
    And selecciono el tab "Cuenta BIA" y valido mensaje "No registramos movimientos de caja"
    And selecciono el tab "Administración de activos" y valido mensaje "No registramos movimientos de caja"
    And selecciono el tab "APV" y valido mensaje "No registramos movimientos de caja"
    Examples:
      | rut        | password | empresa               |
      | 0072762487 | Bice01.! | Inversiones Mardos Sa |

  @TestCase=325882
  @tagADO=inversiones
  @tc:325882
  Scenario Outline: Movimientos - Visualizar mensaje de cliente sin operaciones en proceso en todos los productos base
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Movimientos" del submenu "Resumen de inversiones" del menu "BICE Inversiones"
    And selecciono la pestana operaciones en proceso
    Then selecciono el tab "Cuenta de inversión" y valido mensaje "No hay operaciones en proceso"
    And selecciono el tab "Cuenta BIA" y valido mensaje "No hay operaciones en proceso"
    And selecciono el tab "Administración de activos" y valido mensaje "No hay operaciones en proceso"
    And selecciono el tab "APV" y valido mensaje "No hay operaciones en proceso"
    Examples:
      | rut        | password | empresa               |
      | 0072762487 | Bice01.! | Inversiones Mardos Sa |
