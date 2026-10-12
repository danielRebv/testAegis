@empresas_express @nominas_en_linea @registrar
Feature: Pagos Masivos - Nominas en Linea - Registrar

  @TestCase=284943
  @tagADO=pagos_masivos
  @deprecado @ignore
  Scenario Outline: REGISTRAR NOMINAS EN LINEA - Tipos de nomina con formato bice actual
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And ingreso a la opcion "Registrar" del submenu "Nóminas en línea" del menu "Pagos masivos"
    And valido pantalla principal de registro nominas en linea
    And selecciono primera cuenta origen en datos de origen
    And ingreso mail "user@autqa.cl" en datos de origen
    And ingreso tipo nomina "<tipoNomina>" en datos de la nomina
    And ingreso formato archivo "<formatoArchivo>" en datos de la nomina
    And ingreso nombre de nomina "Automated Test" en datos de la nomina
    And cargo archivo de nomina "<archivo>" en paso cargar archivo
    And presiono boton continuar en paso cargar archivo
    And valido contenido de las columnas en paso revisar nomina
    And presiono firmar en otro momento en paso revisar nomina
    Then valido registro de nomina completado
    Examples:
      | rut        | password | tipoNomina     | formatoArchivo        | archivo            |
      | 0072758374 | 5678     | REMUNERACIONES | Portal Clásico        | REMUNERACIONES.csv |
      | 0072758374 | 5678     | DIVIDENDOS     | Portal Clásico        | DIVIDENDOS.csv     |
      | 0072758374 | 5678     | PROVEEDORES    | Portal Clásico        | PROVEEDORES.csv    |
      | 0072758374 | 5678     | OTROS          | Portal Clásico        | OTROS.csv          |
      | 0072758374 | 5678     | OTROS          | Nuevo Portal Empresas | nomina-buena.txt   |

  @TestCase=284944
  @tagADO=pagos_masivos
  @deprecado @ignore
  Scenario Outline: REGISTRAR NOMINAS EN LINEA - Delegado - validar que usuario no visualice el boton firmar
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And ingreso a la opcion "Registrar" del submenu "Nóminas en línea" del menu "Pagos masivos"
    And valido pantalla principal de registro nominas en linea
    And ingreso cuenta origen "<ctaOrigen>" en datos de origen
    And ingreso mail "<email>" en datos de origen
    And ingreso tipo nomina "<tipoNomina>" en datos de la nomina
    And ingreso formato archivo "<formatoArchivo>" en datos de la nomina
    And ingreso nombre de nomina "<nombreNomina>" en datos de la nomina
    And cargo archivo de nomina "<archivo>" en paso cargar archivo
    And presiono boton continuar en paso cargar archivo
    And valido contenido de las columnas en paso revisar nomina
    And valido que no se muetre boton firmar
    And presiono boton continuar en paso revisar nomina
    Then valido registro de nomina completado
    Examples:
      | rut        | password | ctaOrigen  | email         | tipoNomina | formatoArchivo | nombreNomina   | archivo          |
      | 0081161054 | 5678     | 11-00169-6 | user@autqa.cl | OTROS      | Portal Clásico | Automated Test | nomina-buena.txt |

  @TestCase=284945
  @tagADO=pagos_masivos
  @deprecado @ignore
  Scenario Outline: REGISTRAR NOMINAS EN LINEA - Redireccionamiento al completar registro
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And ingreso a la opcion "Registrar" del submenu "Nóminas en línea" del menu "Pagos masivos"
    And valido pantalla principal de registro nominas en linea
    And selecciono primera cuenta origen en datos de origen
    And ingreso mail "user@autqa.cl" en datos de origen
    And ingreso tipo nomina "<tipoNomina>" en datos de la nomina
    And ingreso formato archivo "<formatoArchivo>" en datos de la nomina
    And ingreso nombre de nomina "Automated Test" en datos de la nomina
    And cargo archivo de nomina "<archivo>" en paso cargar archivo
    And presiono boton continuar en paso cargar archivo
    And valido contenido de las columnas en paso revisar nomina
    And presiono firmar en otro momento en paso revisar nomina
    And valido registro de nomina completado
    Then presiono boton "<btnRedirigir>" y valido que me pantalla
    Examples:
      | rut        | password | tipoNomina | formatoArchivo | archivo   | btnRedirigir          |
      | 0072758374 | 5678     | OTROS      | Portal Clásico | OTROS.csv | ir a nominas en linea |
      | 0072758374 | 5678     | OTROS      | Portal Clásico | OTROS.csv | registrar otra nomina |

  @TestCase=309865
  @tagADO=pagos_masivos
  @deprecado @ignore
  Scenario Outline: REGISTRAR NOMINAS EN LINEA - Validacion de boton continuar deshabilitado
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And ingreso a la opcion "Registrar" del submenu "Nóminas en línea" del menu "Pagos masivos"
    And valido pantalla principal de registro nominas en linea
    And selecciono primera cuenta origen en datos de origen
    And ingreso mail "user@autqa.cl" en datos de origen
    And ingreso tipo nomina "<tipoNomina>" en datos de la nomina
    And ingreso formato archivo "<formatoArchivo>" en datos de la nomina
    And ingreso nombre de nomina "Automated Test" en datos de la nomina
    And valido boton continuar se encuentra deshabilitado
    Then valido que al cargar archivo de nomina "<archivo>" boton continuar se habilita
    Examples:
      | rut        | password | tipoNomina | formatoArchivo | archivo   |
      | 0072758374 | 5678     | OTROS      | Portal Clásico | OTROS.csv |

  @TestCase=309866
  @tagADO=pagos_masivos
  @deprecado @ignore
  Scenario Outline: REGISTRAR NOMINAS EN LINEA - Cliente con unica cuenta de cargo perfilada
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And ingreso a la opcion "Registrar" del submenu "Nóminas en línea" del menu "Pagos masivos"
    And valido pantalla principal de registro nominas en linea
    And presiono en mostrar detalle
    Then valido que se despliega informacion en detalle de saldo
    Examples:
      | rut        | password |
      | 0072758374 | 5678     |

  @TestCase=309867
  @tagADO=pagos_masivos
  @deprecado @ignore
  Scenario Outline: REGISTRAR NOMINAS EN LINEA - Cliente con varias cuentas de cargo perfilada
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Registrar" del submenu "Nóminas en línea" del menu "Pagos masivos"
    And valido pantalla principal de registro nominas en linea
    And ingreso cuenta origen "<ctaOrigen>" en datos de origen
    And presiono en mostrar detalle
    Then valido que se despliega informacion en detalle de saldo
    Examples:
      | rut        | password | empresa           | ctaOrigen  |
      | 0072322681 | 5678     | A F P HABITAT S A | 01-28836-9 |

  @TestCase=309868
  @tagADO=pagos_masivos
  @deprecado @ignore
  Scenario Outline: REGISTRAR NOMINAS EN LINEA - Validacion email ordenante
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And ingreso a la opcion "Registrar" del submenu "Nóminas en línea" del menu "Pagos masivos"
    And valido pantalla principal de registro nominas en linea
    And selecciono primera cuenta origen en datos de origen
    And ingreso email ordenante no valido " "
    And visualizo mensaje de advertencia de "mail ordenante"
    And ingreso email ordenante no valido "qa"
    And visualizo mensaje de advertencia de "mail ordenante"
    And ingreso email ordenante no valido "qa@bice"
    And visualizo mensaje de advertencia de "mail ordenante"
    Then valido que al ingresar email valido "autqa@bice.cl" desaparece mensaje advertencia
    Examples:
      | rut        | password |
      | 0081161054 | Bice2026 |

  @TestCase=309869
  @tagADO=pagos_masivos
  @deprecado @ignore
  Scenario Outline: REGISTRAR NOMINAS EN LINEA - Validar comportamiento en dropdowns de informacion nomina
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<pass>"
    And ingreso a la opcion "Registrar" del submenu "Nóminas en línea" del menu "Pagos masivos"
    And valido pantalla principal de registro nominas en linea
    And selecciono primera cuenta origen en datos de origen
    And ingreso mail "user@autqa.cl" en datos de origen
    And visualizo los valores esperados en el desplegable "Tipo de nomina"
    And valido que al no seleccionar alternativa se despliega mensaje de advertencia en "Tipo de nomina"
    And visualizo los valores esperados en el desplegable "Formato del archivo a cargar"
    Then valido que al no seleccionar alternativa se despliega mensaje de advertencia en "Formato del archivo a cargar"
    Examples:
      | rut        | pass |
      | 0072758374 | 5678 |

  @TestCase=309870
  @tagADO=pagos_masivos
  @deprecado @ignore
  Scenario Outline: REGISTRAR NOMINAS EN LINEA - Validar ingresar nombre de la nomina
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And ingreso a la opcion "Registrar" del submenu "Nóminas en línea" del menu "Pagos masivos"
    And valido pantalla principal de registro nominas en linea
    And selecciono primera cuenta origen en datos de origen
    And ingreso mail "user@autqa.cl" en datos de origen
    And ingreso tipo nomina "<tipoNomina>" en datos de la nomina
    And ingreso formato archivo "<formatoArchivo>" en datos de la nomina
    And ingreso nombre de nomina "<nombreNomina>" en datos de la nomina
    And visualizo mensaje de advertencia de "Nombre de la nomina"
    And ingreso limite "minimo" de caracteres validos permitidos en Nombre de la nomina
    And visualizo indicador de caracteres corresponda a cantidad ingresada en Nombre de la nomina
    And valido que al cargar archivo de nomina "<archivo>" boton continuar se habilita
    And ingreso limite "maximo" de caracteres validos permitidos en Nombre de la nomina
    And visualizo indicador de caracteres corresponda a cantidad ingresada en Nombre de la nomina
    And presiono boton continuar en paso cargar archivo
    Then valido contenido de las columnas en paso revisar nomina
    Examples:
      | rut        | password | tipoNomina | formatoArchivo | nombreNomina | archivo   |
      | 0081161054 | Bice2026 | OTROS      | Portal Clásico | ---.         | OTROS.csv |

  @TestCase=309871
  @tagADO=pagos_masivos
  @deprecado @ignore
  Scenario Outline: REGISTRAR NOMINAS EN LINEA - Validar alerta en carga de archivo nomina
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And ingreso a la opcion "Registrar" del submenu "Nóminas en línea" del menu "Pagos masivos"
    And valido pantalla principal de registro nominas en linea
    And selecciono primera cuenta origen en datos de origen
    And ingreso mail "user@bice.cl" en datos de origen
    And ingreso tipo nomina "OTROS" en datos de la nomina
    And ingreso formato archivo "<formatoArchivo>" en datos de la nomina
    And ingreso nombre de nomina "Prueba Qa Alerta en Carga de Archivo" en datos de la nomina
    And cargo archivo de nomina "<archivo>" en paso cargar archivo
    Then visualizo mensaje de alerta por nomina de "<tipoNomina>"
    Examples:
      | rut        | password | formatoArchivo | archivo                  | tipoNomina            |
      | 0072758374 | 5678     | Portal Clásico | nomina-pesada.txt        | peso maximo superado  |
      | 0072758374 | 5678     | Portal Clásico | nomina-extension-mal.pdf | formato no compatible |

  @TestCase=309872
  @tagADO=pagos_masivos
  @deprecado @ignore
  Scenario Outline: REGISTRAR NOMINAS EN LINEA - Validar descarga plantilla
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<pass>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Registrar" del submenu "Nóminas en línea" del menu "Pagos masivos"
    And valido pantalla principal de registro nominas en linea
    And selecciono primera cuenta origen en datos de origen
    And ingreso mail "qaa@bice.cl" en datos de origen
    And ingreso tipo nomina "<tipoNomina>" en datos de la nomina
    And ingreso formato archivo "<formatoArchivo>" en datos de la nomina
    And ingreso nombre de nomina "qatesting" en datos de la nomina
    And descargo plantilla "<plantilla>"
    Then valido se descarga archivo zip con nombre "<nombreArchivo>"
    Examples:
      | rut        | pass | empresa           | tipoNomina | formatoArchivo        | plantilla                       | nombreArchivo         |
      | 0072322681 | 5678 | A F P Habitat S A | OTROS      | Portal Clásico        | Plantilla Portal Clásico        | plantilla_BICE_LEGACY |
      | 0072322681 | 5678 | A F P Habitat S A | OTROS      | Banco Security        | Plantilla Banco Security        | plantilla_SECURITY    |
      | 0072322681 | 5678 | A F P Habitat S A | OTROS      | Nuevo Portal Empresas | Plantilla Nuevo Portal Empresas | plantilla_BICE        |

  @TestCase=309873
  @tagADO=pagos_masivos
  @deprecado @ignore
  Scenario Outline: REGISTRAR NOMINAS EN LINEA - Buscar por caracteres no validos
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Registrar" del submenu "Nóminas en línea" del menu "Pagos masivos"
    And valido pantalla principal de registro nominas en linea
    And ingreso cuenta origen "<ctaOrigen>" en datos de origen
    And ingreso tipo nomina "<tipoNomina>" en datos de la nomina
    And ingreso formato archivo "<formatoArchivo>" en datos de la nomina
    And ingreso nombre de nomina "<nombreNomina>" en datos de la nomina
    And cargo archivo de nomina "<archivo>" en paso cargar archivo
    And presiono boton continuar en paso cargar archivo
    And busco por "<valor>" en buscador de revisar nomina
    Then valido mensaje de alerta en buscador
    Examples:
      | rut        | password | empresa           | ctaOrigen  | tipoNomina | formatoArchivo | nombreNomina | archivo   | valor |
      | 0072322681 | 5678     | A F P HABITAT S A | 01-28834-2 | OTROS      | Portal Clásico | Automated    | OTROS.csv | .@..  |

  @TestCase=309874
  @tagADO=pagos_masivos
  @deprecado @ignore
  Scenario Outline: REGISTRAR NOMINAS EN LINEA- Buscar sin resultados y limpiar busqueda
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Registrar" del submenu "Nóminas en línea" del menu "Pagos masivos"
    And ingreso cuenta origen "<ctaOrigen>" en datos de origen
    And ingreso tipo nomina "<tipoNomina>" en datos de la nomina
    And ingreso formato archivo "<formatoArchivo>" en datos de la nomina
    And ingreso nombre de nomina "<nombreNomina>" en datos de la nomina
    And cargo archivo de nomina "<archivo>" en paso cargar archivo
    And presiono boton continuar en paso cargar archivo
    And busco por "<valor>" en buscador de revisar nomina
    And valido mensaje no encontramos resultados en tabla
    Then valido que al limpiar busqueda se vuelven a mostrar los registros de nomina
    Examples:
      | rut        | password | empresa           | ctaOrigen  | tipoNomina | formatoArchivo | nombreNomina   | archivo   | valor   |
      | 0072322681 | 5678     | A F P HABITAT S A | 01-28834-2 | OTROS      | Portal Clásico | Automated Test | OTROS.csv | ninguno |

  @TestCase=309875
  @tagADO=pagos_masivos
  @deprecado @ignore
  Scenario Outline: REGISTRAR NOMINAS EN LINEA - Buscar por nombre
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<pass>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Registrar" del submenu "Nóminas en línea" del menu "Pagos masivos"
    And ingreso cuenta origen "<ctaOrigen>" en datos de origen
    And ingreso tipo nomina "OTROS" en datos de la nomina
    And ingreso formato archivo "<formatoArchivo>" en datos de la nomina
    And ingreso nombre de nomina "Automated Test" en datos de la nomina
    And cargo archivo de nomina "<archivo>" en paso cargar archivo
    And presiono boton continuar en paso cargar archivo
    And valido resultado de busqueda por "<valor>" de categoria "<categoria>"
    And valido resultado de busqueda por "<valorDos>" de categoria "<categoria>"
    And valido resultado de busqueda por "<valorTres>" de categoria "<categoria>"
    Then valido resultado de busqueda por "<valorCuatro>" de categoria "<categoria>"
    Examples:
      | rut        | pass | empresa           | ctaOrigen  | formatoArchivo | archivo            | categoria | valor     | valorDos  | valorTres | valorCuatro |
      | 0072322681 | 5678 | A F P HABITAT S A | 01-28834-2 | Portal Clásico | OTROS-especial.csv | nombre    | Katherine | katHERINE | sé        | ñia         |

  @TestCase=309876
  @tagADO=pagos_masivos
  @deprecado @ignore
  Scenario Outline: REGISTRAR NOMINAS EN LINEA - Buscar por categoria
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<pass>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Registrar" del submenu "Nóminas en línea" del menu "Pagos masivos"
    And ingreso cuenta origen "<ctaOrigen>" en datos de origen
    And ingreso tipo nomina "OTROS" en datos de la nomina
    And ingreso formato archivo "<formatoArchivo>" en datos de la nomina
    And ingreso nombre de nomina "Automated Test" en datos de la nomina
    And cargo archivo de nomina "<archivo>" en paso cargar archivo
    And presiono boton continuar en paso cargar archivo
    Then valido resultado de busqueda por "<valor>" de categoria "<categoria>"
    And valido resultado de busqueda por "<valorDos>" de categoria "<categoria>"
    Examples:
      | rut        | pass | empresa           | ctaOrigen  | formatoArchivo | archivo            | categoria     | valor      | valorDos   |
      | 0072322681 | 5678 | A F P HABITAT S A | 01-28834-2 | Portal Clásico | OTROS-especial.csv | numero cuenta | 7772587512 | 1111241235 |
      | 0072322681 | 5678 | A F P HABITAT S A | 01-28834-2 | Portal Clásico | OTROS-especial.csv | rut           | 24123567k  | 15972037   |

  @TestCase=309877
  @tagADO=pagos_masivos
  @deprecado @ignore
  Scenario Outline: REGISTRAR NOMINAS EN LINEA - Validar filtrado por monto
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Registrar" del submenu "Nóminas en línea" del menu "Pagos masivos"
    And valido pantalla principal de registro nominas en linea
    And selecciono primera cuenta origen en datos de origen
    And ingreso tipo nomina "<tipoNomina>" en datos de la nomina
    And ingreso formato archivo "<formatoArchivo>" en datos de la nomina
    And ingreso nombre de nomina "Automated Test" en datos de la nomina
    And cargo archivo de nomina "<archivo>" en paso cargar archivo
    And presiono boton continuar en paso cargar archivo
    And valido el orden de los montos "DESCENDENTE" en la tabla revisar nomina
    And selecciono el boton de orden de montos en la tabla revisar nomina
    Then valido el orden de los montos "ASCENDENTE" en la tabla revisar nomina
    Examples:
      | rut        | password | empresa           | tipoNomina     | formatoArchivo | archivo            |
      | 0072322681 | 5678     | A F P HABITAT S A | REMUNERACIONES | Portal Clásico | REMUNERACIONES.csv |

  @TestCase=309878
  @tagADO=pagos_masivos
  @deprecado @ignore
  Scenario Outline: REGISTRAR NOMINAS EN LINEA - Totalizador de resumen de nomina
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Registrar" del submenu "Nóminas en línea" del menu "Pagos masivos"
    And valido pantalla principal de registro nominas en linea
    And selecciono primera cuenta origen en datos de origen
    And ingreso tipo nomina "<tipoNomina>" en datos de la nomina
    And ingreso formato archivo "<formatoArchivo>" en datos de la nomina
    And ingreso nombre de nomina "Automated Test" en datos de la nomina
    And cargo archivo de nomina "<archivo>" en paso cargar archivo
    And presiono boton continuar en paso cargar archivo
    Then valido que se despliegue el total de registros y montos
    Examples:
      | rut        | password | empresa           | tipoNomina     | formatoArchivo | archivo            |
      | 0072322681 | 5678     | A F P HABITAT S A | REMUNERACIONES | Portal Clásico | REMUNERACIONES.csv |

  @TestCase=309879
  @tagADO=pagos_masivos
  @deprecado @ignore
  Scenario Outline: REGISTRAR NOMINAS EN LINEA - Volver al paso anterior desde revisar nominas
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Registrar" del submenu "Nóminas en línea" del menu "Pagos masivos"
    And selecciono primera cuenta origen en datos de origen
    And ingreso tipo nomina "<tipoNomina>" en datos de la nomina
    And ingreso formato archivo "<formatoArchivo>" en datos de la nomina
    And ingreso nombre de nomina "<nombreNomina>" en datos de la nomina
    And cargo archivo de nomina "<archivo>" en paso cargar archivo
    And presiono boton continuar en paso cargar archivo
    And presiono boton volver al paso anterior
    Then valido pantalla principal de registro nominas en linea
    Examples:
      | rut        | password | empresa           | tipoNomina     | formatoArchivo | nombreNomina   | archivo            |
      | 0072322681 | 5678     | A F P HABITAT S A | REMUNERACIONES | Portal Clásico | Automated Test | REMUNERACIONES.csv |

  @TestCase=309880
  @tagADO=pagos_masivos
  @deprecado @ignore
  Scenario Outline: REGISTRAR NOMINAS EN LINEA - Validar paginacion de nomina
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Registrar" del submenu "Nóminas en línea" del menu "Pagos masivos"
    And selecciono primera cuenta origen en datos de origen
    And ingreso tipo nomina "<tipoNomina>" en datos de la nomina
    And ingreso formato archivo "<formatoArchivo>" en datos de la nomina
    And ingreso nombre de nomina "<nombreNomina>" en datos de la nomina
    And cargo archivo de nomina "<archivo>" en paso cargar archivo
    And presiono boton continuar en paso cargar archivo
    Then valido que puedo navegar a la pagina "siguiente"
    Then valido que puedo navegar a la pagina "anterior"
    Examples:
      | rut        | password | empresa           | tipoNomina     | formatoArchivo        | nombreNomina   | archivo           |
      | 0072322681 | 5678     | A F P HABITAT S A | REMUNERACIONES | Nuevo Portal Empresas | Automated Test | nomina-15-reg.csv |

  @TestCase=312104
  @tagADO=pagos_masivos
  @deprecado @ignore
  Scenario Outline: REGISTRAR NOMINAS EN LINEA - Registrar y firmar nomina
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Registrar" del submenu "Nóminas en línea" del menu "Pagos masivos"
    And selecciono primera cuenta origen en datos de origen
    And ingreso mail "autqat@bice.cl" en datos de origen
    And ingreso tipo nomina "<tipoNomina>" en datos de la nomina
    And ingreso formato archivo "<formatoArchivo>" en datos de la nomina
    And ingreso nombre de nomina "Automated Test" en datos de la nomina
    And cargo archivo de nomina "<archivo>" en paso cargar archivo
    And presiono boton continuar en paso cargar archivo
    And valido contenido de las columnas en paso revisar nomina
    And presiono firmar en paso revisar nomina
    Then valido comprobante de firma existosa
    Examples:
      | rut        | password | empresa           | tipoNomina     | formatoArchivo | archivo            |
      | 0072322681 | 5678     | A F P HABITAT S A | REMUNERACIONES | Portal Clásico | REMUNERACIONES.csv |

  @TestCase=316671
  @tagADO=pagos_masivos
  @deprecado @ignore
  Scenario Outline: REGISTRAR NOMINAS EN LINEA - Formato de visualizacion de registros y detalle de registro individual
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And ingreso a la opcion "Registrar" del submenu "Nóminas en línea" del menu "Pagos masivos"
    And valido pantalla principal de registro nominas en linea
    And selecciono primera cuenta origen en datos de origen
    And ingreso mail "user@autqa.cl" en datos de origen
    And ingreso tipo nomina "<tipoNomina>" en datos de la nomina
    And ingreso formato archivo "<formatoArchivo>" en datos de la nomina
    And ingreso nombre de nomina "Automated Test" en datos de la nomina
    And cargo archivo de nomina "<archivo>" en paso cargar archivo
    And presiono boton continuar en paso cargar archivo
    And valido que los valores de los registros coincidan con el archivo "<archivo>"
    And valido que los valores del primer registro visualizado coincidan con el archivo "<archivo>"
    Examples:
      | rut        | password | tipoNomina     | formatoArchivo | archivo            |
      | 0081161054 | Bice2026 | REMUNERACIONES | Portal Clásico | REMUNERACIONES.csv |

  @TestCase=316672
  @tagADO=pagos_masivos
  @deprecado @ignore
  Scenario Outline: REGISTRAR NOMINAS EN LINEA - Visualizacion de registros con errores alerta y detalle del registro erroneo
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And ingreso a la opcion "Registrar" del submenu "Nóminas en línea" del menu "Pagos masivos"
    And valido pantalla principal de registro nominas en linea
    And selecciono primera cuenta origen en datos de origen
    And ingreso mail "user@autqa.cl" en datos de origen
    And ingreso tipo nomina "<tipoNomina>" en datos de la nomina
    And ingreso formato archivo "<formatoArchivo>" en datos de la nomina
    And ingreso nombre de nomina "Automated Test" en datos de la nomina
    And cargo archivo de nomina "<archivo>" en paso cargar archivo
    And presiono boton continuar en paso cargar archivo
    And valido banner de registro con error
    Then valido detalle de motivo de error "El dígito verificador del RUT no es válido."
    Examples:
      | rut        | password | tipoNomina     | formatoArchivo | archivo                        |
      | 0081161054 | Bice2026 | REMUNERACIONES | Portal Clásico | REMUNERACIONES-CON-ERRORES.csv |

  @TestCase=319788
  @tagADO=pagos_masivos
  @deprecado @ignore
  Scenario Outline: REGISTRAR NOMINAS EN LINEA - Firmar en otro momento no muestra CTA Firmar
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Registrar" del submenu "Nóminas en línea" del menu "Pagos masivos"
    And selecciono primera cuenta origen en datos de origen
    And ingreso mail "qat@bice.cl" en datos de origen
    And ingreso tipo nomina "<tipoNomina>" en datos de la nomina
    And ingreso formato archivo "<formatoArchivo>" en datos de la nomina
    And ingreso nombre de nomina "Automated Test" en datos de la nomina
    And cargo archivo de nomina "<archivo>" en paso cargar archivo
    And presiono boton continuar en paso cargar archivo
    And presiono firmar en otro momento en paso revisar nomina
    Then valido que en comprobante no se muestre el boton firmar
    Examples:
      | rut        | password | empresa           | tipoNomina     | formatoArchivo | archivo            |
      | 0072322681 | 5678     | A F P HABITAT S A | REMUNERACIONES | Portal Clásico | REMUNERACIONES.csv |
