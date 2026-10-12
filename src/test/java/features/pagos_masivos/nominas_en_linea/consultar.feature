@empresas_express @nominas_en_linea @consultar
@plan:248381
@suite:357889
Feature: Pagos Masivos - Nominas en Linea - Consultar

  @TestCase=357914
  @tagADO=pagos_masivos
  @tc:357914
  Scenario Outline: Consultar nominas - Panel de producto para apoderado - visualización de pestanias
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And valido pagina principal del portal
    And ingreso a la opcion "Consultar" del submenu "Nóminas en línea" del menu "Pagos masivos"
    Then visualizo las pestanias "<pestanas>" en nominas en linea

    Examples:
      | rut        | password | pestanas                   |
      | 0051921739 | Bice2026 | Consultar, Firmar, Liberar |
      | 0081161054 | Bice2026 | Consultar, Liberar         |

  @TestCase=357915
  @tagADO=pagos_masivos
  @tc:357915
  Scenario Outline: Consultar nominas - Resumen de nomina al desplegar informacion
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And valido pagina principal del portal
    And ingreso a la opcion "Consultar" del submenu "Nóminas en línea" del menu "Pagos masivos"
    And selecciono el detalle de la primera nomina en linea
    And visualizo el detalle de la nomina en linea
    And presiono boton detalle de registros de una nomina
    Then visualizo los registros de una nomina
    Examples:
      | rut        | password |
      | 0051921739 | Bice2026 |

  @TestCase=357916
  @tagADO=pagos_masivos
  @tc:357916
  Scenario Outline: Anular nomina - Visualizacion y anulacion desde panel de consulta
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Consultar" del submenu "Nóminas en línea" del menu "Pagos masivos"
    And cambio visualizacion por pagina a "100" registros
    And selecciono primer boton anular de una nomina en linea
    And visualizo el modal para anular nomina en linea
    And selecciono el boton "Si, la quiero anular" del modal anular nomina en linea
    Then valido el estado anulada de la nomina en linea
    Examples:
      | rut        | password | empresa                        |
      | 0051921739 | Bice2026 | MARAMBIO SAN MARTIN GUMUCIO SA |

  @TestCase=357917
  @tagADO=pagos_masivos
  @tc:357917
  Scenario Outline: Detalle de registro - filas por paginas 10 - 20 - 50 - 100
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And valido pagina principal del portal
    And ingreso a la opcion "Consultar" del submenu "Nóminas en línea" del menu "Pagos masivos"
    And cambio visualizacion por pagina a "10" registros
    And valido la visualizacion de registros cambie a "10" registros
    And cambio visualizacion por pagina a "20" registros
    And valido la visualizacion de registros cambie a "20" registros
    And cambio visualizacion por pagina a "50" registros
    And valido la visualizacion de registros cambie a "50" registros
    And cambio visualizacion por pagina a "100" registros
    Then valido la visualizacion de registros cambie a "100" registros

    Examples:
      | rut        | password |
      | 0051921739 | Bice2026 |

  @TestCase=357918
  @tagADO=pagos_masivos
  @tc:357918
  Scenario Outline: Detalle de registro - buscar por nombre y numero de cuenta
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And valido pagina principal del portal
    And selecciono la empresa "MARAMBIO SAN MARTIN GUMUCIO SA"
    And ingreso a la opcion "Consultar" del submenu "Nóminas en línea" del menu "Pagos masivos"
    And ingreso el valor "<valorNombre>" en el campo de busqueda
    And visualizo resultados que coincidan con la busqueda realizada "<busquedaNombre>"
    And ingreso el valor "<valorcuenta>" en el campo de busqueda
    Then visualizo resultados que coincidan con la busqueda realizada "<busquedaCuenta>"

    Examples:
      | rut        | password | valorNombre | busquedaNombre | valorcuenta | busquedaCuenta |
      | 0051921739 | Bice2026 | test        | test           | 11001696    | 11001696       |

  @TestCase=357919
  @tagADO=pagos_masivos
  @tc:357919
  Scenario Outline: Detalle de registro - filtro de busqueda sin resultados
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And valido pagina principal del portal
    And selecciono la empresa "MARAMBIO SAN MARTIN GUMUCIO SA"
    And ingreso a la opcion "Consultar" del submenu "Nóminas en línea" del menu "Pagos masivos"
    And selecciono "Revisar registros" de una nomina en estado "Rechazada"
    And ingreso el valor "<valor>" en el campo de busqueda
    Then visualizo mensaje "No se encontraron resultados para" para la consulta realizada "<valor>"
    Examples:
      | rut        | password | valor |
      | 0051921739 | Bice2026 | asdf  |

  @TestCase=357920
  @tagADO=pagos_masivos
  @tc:357920
  Scenario Outline: Consultar nominas - Acceso al panel de nomina
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And valido pagina principal del portal
    And ingreso a la opcion "Consultar" del submenu "Nóminas en línea" del menu "Pagos masivos"
    And valido pantalla principal de consultar nominas en linea
    Then valido que los registros esten ordenados por fecha desde la mas reciente
    Examples:
      | rut        | password |
      | 0051921739 | Bice2026 |

  @TestCase=357921
  @tagADO=pagos_masivos
  @tc:357921
  Scenario Outline: Consultar nominas - Despliegue y filtrado por tipo de nomina Tipo
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And valido pagina principal del portal
    And selecciono la empresa "MARAMBIO SAN MARTIN GUMUCIO SA"
    And ingreso a la opcion "Consultar" del submenu "Nóminas en línea" del menu "Pagos masivos"
    And cambio visualizacion por pagina a "100" registros
    And selecciono el filtro "Tipo" en consultar nominas en linea
    And selecciono el check "<tipo>" del tipo de filtro seleccionado
    And presiono boton aplicar filtros en consultar nominas en linea
    Then valido que los resultados correspondan al tipo "<tipo>"
    Examples:
      | rut        | password | tipo           |
      | 0051921739 | Bice2026 | Remuneraciones |

  @TestCase=357922
  @tagADO=pagos_masivos
  @tc:357922
  Scenario Outline: Consultar nominas - Despliegue y filtrado por estado de nomina Estado
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And valido pagina principal del portal
    And selecciono la empresa "MARAMBIO SAN MARTIN GUMUCIO SA"
    And selecciono el filtro "Estado" en consultar nominas en linea
    And selecciono el check "<estado>" del tipo de filtro seleccionado
    And presiono boton aplicar filtros en consultar nominas en linea
    Then valido que los resultados correspondan al estado "<estado>"
    Examples:
      | rut        | password | estado  |
      | 0051921739 | Bice2026 | Enviada |

  @TestCase=357923
  @tagADO=pagos_masivos
  @tc:357923
  Scenario Outline: Consultar nominas - Panel de producto para usuario
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And valido pagina principal del portal
    And ingreso a la opcion "Consultar" del submenu "Nóminas en línea" del menu "Pagos masivos"
    And visualizo la pestania "Consultar" en nominas en linea
    Then visualizo la pestania "Liberar" en nominas en linea
    Examples:
      | rut        | password |
      | 0051921739 | Bice2026 |

  @TestCase=357924
  @tagADO=pagos_masivos
  @tc:357924
  Scenario Outline: Consultar nominas - No hay nominas disponibles para consultar - firmar - liberar
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And valido pagina principal del portal
    And selecciono la empresa "M S G Arquitectura Y Diseño Ltda"
    And ingreso a la opcion "Consultar" del submenu "Nóminas en línea" del menu "Pagos masivos"
    Then visualizo sin nominas "consultar" en nominas en linea
    And selecciono pestania "Firmar" del modulo nominas en linea
    And visualizo sin nominas "Firmar" en nominas en linea
    And selecciono pestania "Liberar" del modulo nominas en linea
    And visualizo sin nominas "Liberar" en nominas en linea

    Examples:
      | rut        | password |
      | 0057114851 | Bice2026 |

  @TestCase=357925
  @tagADO=pagos_masivos
  @tc:357925
  Scenario Outline: Consultar nominas - Boton para registrar nomina en linea y Callout de horario de funcionamiento
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And valido pagina principal del portal
    And ingreso a la opcion "Consultar" del submenu "Nóminas en línea" del menu "Pagos masivos"
    Then visualizo el boton registrar nomina en linea en nominas en linea
    And visualizo callout horario de funcionamiento
    Examples:
      | rut        | password |
      | 0051921739 | Bice2026 |

  @TestCase=357926
  @tagADO=pagos_masivos
  @tc:357926
  Scenario Outline: Consultar nominas - Navegacion del paginador
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And valido pagina principal del portal
    And selecciono la empresa "MARAMBIO SAN MARTIN GUMUCIO SA"
    And ingreso a la opcion "Consultar" del submenu "Nóminas en línea" del menu "Pagos masivos"
    And selecciono siguiente en el paginador nominas en linea
    And selecciono anterior en el paginador nominas en linea
    And selecciono la ultima pagina en nominas en linea
    And selecciono la primera pagina en nominas en linea
    And selecciono la pagina "2" en el paginador nominas en linea
    Then selecciono la pagina "1" en el paginador nominas en linea
    Examples:
      | rut        | password |
      | 0051921739 | Bice2026 |

  @TestCase=357927
  @tagADO=pagos_masivos
  @tc:357927
  Scenario Outline: Consultar nominas - Tooltip de estados de nomina
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And valido pagina principal del portal
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Consultar" del submenu "Nóminas en línea" del menu "Pagos masivos"
    And selecciono el rango de fechas desde "1 jun 2026" hasta "30 jun 2026" en el calendario
    Then valido mensaje informativo "<msjInformativo>" de la nomina en estado enviada con rechazos
    Examples:
      | rut        | password | empresa                  | msjInformativo                                                  |
      | 0060526907 | Bice2026 | Enterprise Financiera Sa | La nómina fue procesada, pero algunos registros no se abonaron. |

  @TestCase=357928
  @tagADO=pagos_masivos
  @tc:357928
  Scenario Outline: Consultar nominas - Busqueda por rango de fechas valido
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And valido pagina principal del portal
    And selecciono la empresa "MARAMBIO SAN MARTIN GUMUCIO SA"
    And ingreso a la opcion "Consultar" del submenu "Nóminas en línea" del menu "Pagos masivos"
    And selecciono el rango de fechas desde el primer dia del mes hasta hoy en el calendario
    Then valido los resultados desde el primer dia del mes
    Examples:
      | rut        | password |
      | 0051921739 | Bice2026 |

  @TestCase=357929
  @tagADO=pagos_masivos
  @tc:357929
  Scenario Outline: Consultar nomina - filtrar por todos los tipo de filtros
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And valido pagina principal del portal
    And selecciono la empresa "MARAMBIO SAN MARTIN GUMUCIO SA"
    And ingreso a la opcion "Consultar" del submenu "Nóminas en línea" del menu "Pagos masivos"
    And selecciono el rango de fechas desde "<fechaDesde>" hasta "<fechaHasta>" en el calendario
    And selecciono el filtro "Tipo" en consultar nominas en linea
    And selecciono el check "<tipo>" del tipo de filtro seleccionado
    And presiono boton aplicar filtros en consultar nominas en linea
    And selecciono el filtro "Estado" en consultar nominas en linea
    And selecciono el check "<estado>" del tipo de filtro seleccionado
    And presiono boton aplicar filtros en consultar nominas en linea
    And valido que los resultados correspondan al tipo "<tipo>"
    And valido que los resultados correspondan al estado "<estado>"
    Then valido que los resultados se encuentren dentro del rango de fechas desde "<fechaDesde>" hasta "<fechaHasta>"
    Examples:
      | rut        | password | fechaDesde | fechaHasta  | tipo  | estado  |
      | 015626668K | Bice2026 | 3 ago 2026 | 31 ago 2026 | Otros | Anulada |

  @TestCase=357930
  @tagADO=pagos_masivos
  @tc:357930
  Scenario Outline: anular nomina - cancelar anulacion de nomina
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And valido pagina principal del portal
    And ingreso a la opcion "Consultar" del submenu "Nóminas en línea" del menu "Pagos masivos"
    And selecciono primer boton anular de una nomina en linea
    And visualizo el modal para anular nomina en linea
    And selecciono el boton "Volver" del modal anular nomina en linea
    Then valido pantalla principal de consultar nominas en linea
    Examples:
      | rut        | password |
      | 015626668K | Bice2026 |

  @TestCase=357931
  @tagADO=pagos_masivos
  @tc:357931
  Scenario Outline: Consultar nominas - Ordenar nominas por fecha
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And valido pagina principal del portal
    And ingreso a la opcion "Consultar" del submenu "Nóminas en línea" del menu "Pagos masivos"
    And selecciono el orden de fecha en forma descendente
    And valido que los registros esten ordenados por fecha desde la mas reciente
    And selecciono el orden de fecha en forma ascendente
    Then valido que los registros esten ordenados por fecha desde la mas antigua
    Examples:
      | rut        | password |
      | 015626668K | Bice2026 |

  @TestCase=357932
  @tagADO=pagos_masivos
  @tc:357932
  Scenario Outline: Consultar nomina - validar espaciados para estados vacios
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And valido pagina principal del portal
    And ingreso a la opcion "Consultar" del submenu "Nóminas en línea" del menu "Pagos masivos"
    And ingreso el valor "<valor>" en el campo de busqueda
    Then valido espaciado en mensaje de resultado de no encontro nominas
    Examples:
      | rut        | password | valor    |
      | 0051921739 | Bice2026 | noexists |