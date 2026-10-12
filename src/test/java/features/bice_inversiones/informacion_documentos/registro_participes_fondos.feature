@empresas_express @informacion_documentos @registro_participes_fondos
@plan:248381
@suite:321375
Feature: Portal Express - Bice Inversiones - Fondos mutuos - Registro de participes en fondos
  @TestCase=284919
  @tagADD=inversiones
  @tc:284919
  Scenario Outline: Consultar registro de participe con un solo mes de movimiento
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Registro de partícipes en fondos" del submenu "Información y documentos" del menu "BICE Inversiones"
    And selecciono "<fondo>" con un solo mes de actividad
    And presiono boton Buscar en registros participes en fondos
    Then valido que se despliega informacion de "Total de cuotas Serie Liquidez" en Cantidad de cuotas a la fecha
    And visualizo que se carga la tabla con el registro de movimiento del mes correspondiente
    And visualizo que se despliega informacion del detalle del folio al seleccionar el registro
    Examples:
      | rut        | password | empresa                    | fondo                     |
      | 0047741327 | 5678     | INMOBILIARIA CANTERAS LTDA | Fondo Mutuo BICE Renta UF |

  @TestCase=284920
  @tagADD=inversiones
  @tc:284920
  Scenario Outline: Consultar registro de participe con meses de movimiento
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Registro de partícipes en fondos" del submenu "Información y documentos" del menu "BICE Inversiones"
    And selecciono "<fondo>" con distintos meses de actividad
    And selecciono el "primer" mes en dropdown Elige un mes
    And presiono boton Buscar en registros participes en fondos
    Then valido que se despliega informacion de "Total de cuotas Serie Liquidez" en Cantidad de cuotas a la fecha
    And visualizo que se carga la tabla con el registro de movimiento del mes correspondiente
    And visualizo que se despliega informacion del detalle del folio al seleccionar el registro
    And Valido que al volver a buscar el "ultimo" mes se despliega movimientos en la tabla
    Examples:
      | rut        | password | empresa                    | fondo                              |
      | 0047741327 | 5678     | INMOBILIARIA CANTERAS LTDA | Fondo Mutuo BICE Renta Corto Plazo |

  @TestCase=288953
  @tagADD=inversiones
  @tc:288953
  Scenario Outline: Sin facultades: acceso denegado
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    When ingreso a la opcion "Registro de partícipes en fondos" del submenu "Información y documentos" del menu "BICE Inversiones"
    Then valido el titulo "Aún no tienes habilitada la inversión en fondos mutuos" en acceso denegado
    And valido el subtitulo "Contacta al administrador de tu empresa para que gestione los permisos necesarios."
    Examples:
      | rut        | password |
      | 0047741327 | 5678     |

  @TestCase=288954
  @tagADD=inversiones
  @tc:288954
  Scenario Outline: Con facultades pero sin movimientos (12 meses)
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    When ingreso a la opcion "Registro de partícipes en fondos" del submenu "Información y documentos" del menu "BICE Inversiones"
    Then valido el titulo "No hiciste movimientos en fondos en los últimos 12 meses" sin movimientos
    And valido el subtitulo "Si aún no estás invirtiendo en fondos, es el momento de planificar tu futuro financiero. Cumple tus objetivos, no los dejes para mañana."
    And valido boton "Ir a inicio"
    Examples:
      | rut        | password | empresa                         |
      | 0070337371 | 5678     | BICE CORREDORES DE SEGUROS LTDA |

  @TestCase=288955
  @tagADD=inversiones
  @tc:288955
  Scenario Outline: Paginacion para mas de 10 movimientos
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    And ingreso a la opcion "Registro de partícipes en fondos" del submenu "Información y documentos" del menu "BICE Inversiones"
    And selecciono "<fondo>" con distintos meses de actividad
    And selecciono el mes "Febrero 2026" en dropdown Elige un mes
    When presiono boton Buscar en registros participes en fondos
    And visualizo que se carga la tabla con el registro de movimiento del mes correspondiente
    Then valido que aparecen botones de paginacion al tener mas de 10 movimientos
    And presiono el boton de paginacion "Siguiente"
    And presiono el boton de paginacion "Anterior"
    Examples:
      | rut        | password | fondo                                      |
      | 0060608814 | 5678     | Fondo Mutuo BICE Liquidez Pesos - Nuevo Qa |

  @TestCase=288956
  @tagADD=inversiones
  @tc:288956
  Scenario Outline: Solo un detalle abierto a la vez
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    And ingreso a la opcion "Registro de partícipes en fondos" del submenu "Información y documentos" del menu "BICE Inversiones"
    And selecciono "<fondo>" con distintos meses de actividad
    And selecciono el mes "<mes>" en dropdown Elige un mes
    When presiono boton Buscar en registros participes en fondos
    And visualizo que se carga la tabla con el registro de movimiento del mes correspondiente
    And presiono el chevron del primer movimiento para desplegar su detalle
    And valido el detalle del movimiento desplegado
    Then presiono el chevron del segundo movimiento para desplegar su detalle
    And valido que se cierra el detalle del "primer" movimiento al abrir el del "segundo"
    Examples:
      | rut        | password | fondo                                      | mes          |
      | 0060608814 | 5678     | Fondo Mutuo BICE Liquidez Pesos - Nuevo Qa | Febrero 2026 |

  @TestCase=288957
  @tagADO=inversiones
  @device:IPAD
  @tc:288957
  Scenario Outline: Regla de hora en resolucion menor a desktop (Mobile)
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And presiono menu para desplegar opciones
    And ingreso a la opcion "Registro de partícipes en fondos" del submenu "Información y documentos" del menu "BICE Inversiones"
    And selecciono "<fondo>" con distintos meses de actividad
    And selecciono el mes "<mes>" en dropdown Elige un mes
    And presiono boton Buscar en registros participes en fondos
    When visualizo campo "Hora" en el resumen del movimiento
    Then presiono boton "Más informacion" del movimiento para validar que hora no se muestra en el detalle del movimiento
    Examples:
      | rut        | password | fondo                                      | mes          |
      | 0060608814 | 5678     | Fondo Mutuo BICE Liquidez Pesos - Nuevo Qa | Febrero 2026 |

  @TestCase=288958
  @tagADD=inversiones
  @tc:288958
  Scenario Outline: Despliegue de detalle en Desktop
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    And ingreso a la opcion "Registro de partícipes en fondos" del submenu "Información y documentos" del menu "BICE Inversiones"
    And selecciono "<fondo>" con distintos meses de actividad
    And selecciono el mes "<mes>" en dropdown Elige un mes
    When presiono boton Buscar en registros participes en fondos
    And visualizo que se carga la tabla con el registro de movimiento del mes correspondiente
    And presiono el chevron del primer movimiento para desplegar su detalle
    And valido el detalle del movimiento desplegado
    Examples:
      | rut        | password | fondo                                      | mes          |
      | 0060608814 | 5678     | Fondo Mutuo BICE Liquidez Pesos - Nuevo Qa | Febrero 2026 |

  @TestCase=288959
  @tagADD=inversiones
  @tc:288959
  Scenario Outline: Cada movimiento tiene chevron para ver detalle
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    And ingreso a la opcion "Registro de partícipes en fondos" del submenu "Información y documentos" del menu "BICE Inversiones"
    And selecciono "<fondo>" con distintos meses de actividad
    And selecciono el mes "<mes>" en dropdown Elige un mes
    When presiono boton Buscar en registros participes en fondos
    And visualizo que se carga la tabla con el registro de movimiento del mes correspondiente
    Then valido que cada movimiento de la tabla tiene un chevron para desplegar su detalle
    Examples:
      | rut        | password | fondo                                      | mes          |
      | 0060608814 | 5678     | Fondo Mutuo BICE Liquidez Pesos - Nuevo Qa | Febrero 2026 |

  @TestCase=288960
  @tagADD=inversiones
  @tc:288960
  Scenario Outline: Ordenar por fecha descendente
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    And ingreso a la opcion "Registro de partícipes en fondos" del submenu "Información y documentos" del menu "BICE Inversiones"
    And selecciono "<fondo>" con distintos meses de actividad
    And selecciono el mes "<mes>" en dropdown Elige un mes
    And presiono boton Buscar en registros participes en fondos
    And visualizo que se carga la tabla con el registro de movimiento del mes correspondiente
    When presiono flecha para ordenar fecha de movimiento en forma descendente
    Then valido que los movimientos se ordenan por fecha del mas reciente al mas antiguo
    Examples:
      | rut        | password | fondo                                      | mes          |
      | 0060608814 | 5678     | Fondo Mutuo BICE Liquidez Pesos - Nuevo Qa | Febrero 2026 |

  @TestCase=288961
  @tagADD=inversiones
  @tc:288961
  Scenario Outline: Ordenar por fecha ascendente
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    And ingreso a la opcion "Registro de partícipes en fondos" del submenu "Información y documentos" del menu "BICE Inversiones"
    And selecciono "<fondo>" con distintos meses de actividad
    And selecciono el mes "<mes>" en dropdown Elige un mes
    When presiono boton Buscar en registros participes en fondos
    And visualizo que se carga la tabla con el registro de movimiento del mes correspondiente
    When presiono flecha para ordenar fecha de movimiento en forma ascendente
    Then valido que los movimientos se ordenan por fecha del mas antiguo al mas reciente
    Examples:
      | rut        | password | fondo                                      | mes          |
      | 0060608814 | 5678     | Fondo Mutuo BICE Liquidez Pesos - Nuevo Qa | Febrero 2026 |

  @TestCase=288962
  @tagADD=inversiones
  @tc:288962
  Scenario Outline: Tabla de movimientos contiene columnas obligatorias
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    And ingreso a la opcion "Registro de partícipes en fondos" del submenu "Información y documentos" del menu "BICE Inversiones"
    And selecciono "<fondo>" con distintos meses de actividad
    And selecciono el mes "<mes>" en dropdown Elige un mes
    When presiono boton Buscar en registros participes en fondos
    And visualizo que se carga la tabla con el registro de movimiento del mes con las columnas obligatorias
    Examples:
      | rut        | password | fondo                                      | mes          |
      | 0060608814 | 5678     | Fondo Mutuo BICE Liquidez Pesos - Nuevo Qa | Febrero 2026 |

  @TestCase=288963
  @tagADD=inversiones
  @tc:288963
  Scenario Outline: Seccion de cuotas contiene Total y series
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    And ingreso a la opcion "Registro de partícipes en fondos" del submenu "Información y documentos" del menu "BICE Inversiones"
    And selecciono "<fondo>" con distintos meses de actividad
    And selecciono el mes "<mes>" en dropdown Elige un mes
    When presiono boton Buscar en registros participes en fondos
    Then valido que se muestra seccion "Cantidad de cuotas a la fecha" con su informacion correspondiente
    And valido las series de cuotas desplegadas en la seccion "Cantidad de cuotas a la fecha"
    Examples:
      | rut        | password | fondo                                      | mes          |
      | 0060608814 | 5678     | Fondo Mutuo BICE Liquidez Pesos - Nuevo Qa | Febrero 2026 |

  @TestCase=288964
  @tagADD=inversiones
  @tc:288964
  Scenario Outline: Busqueda por fondo y mes muestra cuotas y movimientos
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    And ingreso a la opcion "Registro de partícipes en fondos" del submenu "Información y documentos" del menu "BICE Inversiones"
    And selecciono "<fondo>" con distintos meses de actividad
    And selecciono el mes "<mes>" en dropdown Elige un mes
    When presiono boton Buscar en registros participes en fondos
    Then valido que se muestra seccion "Cantidad de cuotas a la fecha" con su informacion correspondiente
    And visualizo que se carga la tabla con el registro de movimiento del mes correspondiente
    Examples:
      | rut        | password | fondo                                      | mes          |
      | 0060608814 | 5678     | Fondo Mutuo BICE Liquidez Pesos - Nuevo Qa | Febrero 2026 |

  @TestCase=288965
  @tagADD=inversiones
  @tc:288965
  Scenario Outline: Navegacion al menu Registro de partícipes en fondo
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    When ingreso a la opcion "Registro de partícipes en fondos" del submenu "Información y documentos" del menu "BICE Inversiones"
    Then valido el titulo "Registro de partícipes en fondos" de registro de participes
    And valido el subtitulo "Revisa tu actividad y participación en fondos mutuos y de inversión. Si no hay registros, es porque no hiciste movimientos en los últimos 12 meses."
    And valido elementos de la pantalla dropdown "Elige un fondo" dropdown "Elige un mes" y boton "Buscar"
    Examples:
      | rut        | password |
      | 0060608814 | 5678     |
