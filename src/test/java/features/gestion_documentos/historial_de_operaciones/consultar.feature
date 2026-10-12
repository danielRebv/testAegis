@empresas_express @cuenta @historico_operaciones_express
@plan:248381
@suite:321396
Feature: Histórico de operaciones - Portal Express Empresas

  @TestCase=282293
  @historico_operaciones_express
  @tc:282293
  Scenario Outline: Acceso a movimientos en historico de operaciones en portal express
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    When ingreso a la opcion "Consultar" del submenu "Historial de operaciones" del menu "Gestión de documentos"
    Then valido que se muestran los movimientos en historico de transferencias y pagos
    Examples:
      | rut        | password | empresa                     |
      | 0072557204 | Bice2026 | Servicio Lucas Blandford Sa |

  @TestCase=282294
  @historico_operaciones_express
  @tc:282294
  Scenario Outline: Visualizar historial de movimientos en portal express
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    When ingreso a la opcion "Consultar" del submenu "Historial de operaciones" del menu "Gestión de documentos"
    Then valido que los movimientos contienen fecha documento descripcion y monto
    Examples:
      | rut        | password | empresa                     |
      | 0072557204 | Bice2026 | Servicio Lucas Blandford Sa |

  @TestCase=282295
  @historico_operaciones_express
  @tc:282295
  Scenario Outline: Clasificacion correcta de movimientos TEF en portal express
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    When ingreso a la opcion "Consultar" del submenu "Historial de operaciones" del menu "Gestión de documentos"
    And selecciono fechas desde "01/01/2020" hasta "01/12/2020" en el calendario y presiono boton buscar
    And valido que los movimientos recibidos se clasifican como abonos
    And selecciono fechas desde "01/01/2022" hasta "01/12/2022" en el calendario y presiono boton buscar
    Then valido que los movimientos enviados se clasifican como cargos
    Examples:
      | rut        | password | empresa                     |
      | 0072557204 | Bice2026 | Servicio Lucas Blandford Sa |

  @TestCase=282296
  @historico_operaciones_express
  @tc:282296
  Scenario Outline: Orden del listado de movimientos en portal express
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    When ingreso a la opcion "Consultar" del submenu "Historial de operaciones" del menu "Gestión de documentos"
    And selecciono fechas desde "01/01/2026" hasta "15/09/2026" en el calendario y presiono boton buscar
    Then valido que los movimientos estan ordenados del mas reciente al mas antiguo por fecha registro
    Examples:
      | rut        | password | empresa                     |
      | 0072557204 | Bice2026 | Servicio Lucas Blandford Sa |

  @TestCase=282298
  @historico_movimientos_express_12_meses
  @tc:282298
  Scenario Outline: Consultar movimientos del historico de operaciones por periodo parametrizado en portal express
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    When ingreso a la opcion "Consultar" del submenu "Historial de operaciones" del menu "Gestión de documentos"
    And selecciono periodo "<periodo>" en portal express
    Then valido las transferencias a terceros de la empresa "<empresa>" en el historico de pagos coincidan con la base de datos
    Examples:
      | rut        | password | empresa                     | periodo |
      | 0072557204 | Bice2026 | Servicio Lucas Blandford Sa | 1 año   |
      | 0072557204 | Bice2026 | Servicio Lucas Blandford Sa | 6 meses |
      | 0072557204 | Bice2026 | Servicio Lucas Blandford Sa | 4 meses |
      | 0072557204 | Bice2026 | Servicio Lucas Blandford Sa | 2 meses |
      | 0072557204 | Bice2026 | Servicio Lucas Blandford Sa | 25 días |

  @TestCase=282299
  @historico_movimientos_express_rango
  @tc:282299
  Scenario Outline: Consultar movimientos del historico de operaciones por rango de fechas en portal express
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    When ingreso a la opcion "Consultar" del submenu "Historial de operaciones" del menu "Gestión de documentos"
    And selecciono fechas desde "<fechaDesde>" hasta "<fechaHasta>" en el calendario y presiono boton buscar
    Then valido las transferencias a terceros de la empresa "<empresa>" en el historico de pagos coincidan con la base de datos
    Examples:
      | rut        | password | empresa                     | fechaDesde | fechaHasta |
      | 0072557204 | Bice2026 | Servicio Lucas Blandford Sa | 01/01/2026 | 15/09/2026 |

  @TestCase=NEW
  @tagADO=gestion_documentos
  Scenario Outline: Historial Operaciones - Navegar paginado y selector de cantidad visible
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    When ingreso a la opcion "Consultar" del submenu "Historial de operaciones" del menu "Gestión de documentos"
    And selecciono la fecha "<fechaDesde>" hasta "<fechaHasta>" en documentos
    And cambio la visualizacion por pagina a "<visualizacion>" registros
    And valido que la visualizacion de documentos cambie a "<visualizacion>" registros
    And selecciono la pagina siguiente en cartola
    And valido que la pagina actual sea "2"
    And selecciono la pagina anterior en cartola
    Then valido que la pagina actual sea "1"

    Examples:
      | rut        | password | visualizacion | fechaDesde | fechaHasta | empresa                     |
      | 0072557204 | Bice2026 | 20            | Enero      | Septiembre | Servicio Lucas Blandford Sa |

  @TestCase=NEW
  @tagADO=gestion_documentos
  Scenario Outline: Historial Operaciones - Consultar y descargar detalle de movimiento
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    When ingreso a la opcion "Consultar" del submenu "Historial de operaciones" del menu "Gestión de documentos"
    Then valido detalle del documento al desplegarlo

    Examples:
      | rut        | password | empresa                     |
      | 0072557204 | Bice2026 | Servicio Lucas Blandford Sa |
