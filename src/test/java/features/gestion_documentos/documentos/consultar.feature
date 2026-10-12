@empresas_express @gestion_documento @documentos @consultar
Feature: Gestion de Documentos - Documentos - Consultar

  @TestCase=NEW
  @tagADO=gestion_documentos
  Scenario Outline: Documentos - Navegacion y numeracion
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    When ingreso a la opcion "Consultar" del submenu "Documentos" del menu "Gestión de documentos"
    And cambio la visualizacion por pagina a "<visualizacion>" registros
    And valido que la visualizacion de documentos cambie a "<visualizacion>" registros
    And selecciono la pagina siguiente en cartola
    And valido que la pagina actual sea "2"
    And selecciono la pagina anterior en cartola
    Then valido que la pagina actual sea "1"

    Examples:
      | rut        | password | visualizacion |
      | 010045002K | Bice2026 | 20            |

  @TestCase=NEW
  @tagADO=gestion_documentos
  Scenario Outline: Documentos - Filtrar con boton en columna Estado sin resultados
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    When ingreso a la opcion "Consultar" del submenu "Documentos" del menu "Gestión de documentos"
    And selecciono el filtro "<filtro>" en documentos
    Then valido mensaje de error "<mensaje>" en la seccion documentos
    Examples:
      | rut        | password | filtro     | mensaje                                                 |
      | 010045002K | Bice2026 | En proceso | No encontramos resultados con los filtros seleccionados |

  @TestCase=NEW
  @tagADO=gestion_documentos
  Scenario Outline: Documentos - Filtrar con boton en columna Estado con resultados
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    When ingreso a la opcion "Consultar" del submenu "Documentos" del menu "Gestión de documentos"
    And selecciono la pagina siguiente en cartola
    And valido que la pagina actual sea "2"
    And selecciono el filtro "<filtro>" en documentos
    And valido que la pagina actual sea "1" en documentos
    Then valido los resultados del filtro "<filtro>" en documentos
    Examples:
      | rut        | password | filtro    |
      | 010045002K | Bice2026 | Con error |

  @TestCase=NEW
  @tagADO=gestion_documentos
  Scenario Outline: Documentos - Visualizar skeleton de carga
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    When ingreso a la opcion "Consultar" del submenu "Documentos" del menu "Gestión de documentos"
    Then valido que la seccion documentos se despliegue correctamente
    Examples:
      | rut        | password |
      | 010045002K | Bice2026 |

  @TestCase=NEW
  @tagADO=gestion_documentos
  Scenario Outline: Documentos - Filtrar rango de fecha sin resultados
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    When ingreso a la opcion "Consultar" del submenu "Documentos" del menu "Gestión de documentos"
    And realizo la busqueda de una fecha sin documentos
    Then valido mensaje de error "<mensaje>" en la seccion documentos
    Examples:
      | rut        | password | mensaje                                                |
      | 010045002K | Bice2026 | No encontramos resultados para el período seleccionado |

  @TestCase=NEW
  @tagADO=gestion_documentos
  Scenario Outline: Documentos - Revisar documento por formato - Documentos
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    When ingreso a la opcion "Consultar" del submenu "Documentos" del menu "Gestión de documentos"
    And realizo la busqueda con "<busqueda>" de documentos
    And ordeno los documentos por formato
    Then valido la correcta visualizacion del archivo pdf
    Examples:
      | rut        | password | busqueda  |
      | 010045002K | Bice2026 | 123123231 |

  @TestCase=NEW
  @tagADO=gestion_documentos
  Scenario Outline: Documentos - Descargar documento por formato pdf
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    When ingreso a la opcion "Consultar" del submenu "Documentos" del menu "Gestión de documentos"
    And realizo la busqueda con "<busqueda>" de documentos
    And ordeno los documentos por formato
    Then valido la correcta descarga del archivo "pdf"
    Examples:
      | rut        | password | busqueda  |
      | 010045002K | Bice2026 | 123123231 |

  @TestCase=NEW
  @tagADO=gestion_documentos
  Scenario Outline: Documentos - Descargar documento por formato xlsx
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    When ingreso a la opcion "Consultar" del submenu "Documentos" del menu "Gestión de documentos"
    Then valido la correcta descarga del archivo "excel"
    Examples:
      | rut        | password |
      | 010045002K | Bice2026 |