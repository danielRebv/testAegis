@empresas_express @en_pesos @cartola_otros_periodos_mn @cartolasExpress
@plan:248381
@suite:263605
Feature: Cartola otros periodos

  @TestCase=284923
  @tagADO=cuentas @Historicas
  @tc:284923
  Scenario Outline: Validar que al ingresar a cartolas otros periodos MN y seleccione el Banner de Connec en desktop redirija al flujo actual de agendamiento
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    When ingreso a la opcion "Cartola histórica" del submenu "En pesos" del menu "Cuentas"
    And visualizo la pagina de Cartola histórica con su tabla
    And selecciono boton agendar una hora
    Then valido redireccionamiento a pantalla de agendamiento
    Examples:
      | rut       | password | empresa                         |
      | 15626668K | Bice2026 | Sociedad De Inversiones A&f Spa |

  @TestCase=284924
  @tagADO=cuentas @HistoricasTooltips
  @tc:284924
  Scenario Outline: Validar los tooltips segun figma que se muestran en cartola otros periodos MN al hacer hover en los iconos de tooltip
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    When ingreso a la opcion "Cartola histórica" del submenu "En pesos" del menu "Cuentas"
    And selecciono dropdown opcion periodo
    And selecciono el periodo "<periodo>"
    And selecciono boton buscar
    Then valido despliegue tooltips de los saldos
    And visualizo el tooltip de la descripcion de los movimientos
    Examples:
      | rut       | password | periodo                   | cuenta     | empresa                         |
      | 15626668K | Bice2026 | 31 mar 2026 - 30 abr 2026 | 01-31185-9 | Sociedad De Inversiones A&f Spa |

  @TestCase=284925
  @tagADO=cuentas @Historicas
  @tc:284925
  Scenario Outline: Validar que se pueda visualizar  10, 20, 30, 50 y 100 movimientos al seleccionar cada numero correspondiente en el paginador.
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    When ingreso a la opcion "Cartola histórica" del submenu "En pesos" del menu "Cuentas"
    And selecciono dropdown opcion periodo
    And selecciono el periodo "<periodo>"
    And selecciono boton buscar
    And cambio la visualizacion por pagina a "<visualizacion>" registros
    Then valido que la visualizacion de registros cambie a "<visualizacion>" registros
    Examples:
      | rut       | password | periodo                   | visualizacion | cuenta     | empresa                         |
      | 15626668K | Bice2026 | 31 mar 2026 - 30 abr 2026 | 10            | 01-31185-9 | Sociedad De Inversiones A&f Spa |
      | 15626668K | Bice2026 | 31 mar 2026 - 30 abr 2026 | 20            | 01-31185-9 | Sociedad De Inversiones A&f Spa |
      | 15626668K | Bice2026 | 31 mar 2026 - 30 abr 2026 | 30            | 01-31185-9 | Sociedad De Inversiones A&f Spa |
      | 15626668K | Bice2026 | 31 mar 2026 - 30 abr 2026 | 50            | 01-31185-9 | Sociedad De Inversiones A&f Spa |
      | 15626668K | Bice2026 | 31 mar 2026 - 30 abr 2026 | 100           | 01-31185-9 | Sociedad De Inversiones A&f Spa |

  @TestCase=284926
  @tagADO=cuentas @Historicas
  @tc:284926
  Scenario Outline: Validar que al  ingresar a cartolas  otros periodos MN con mas de una cuenta la primera se cargue por defecto  y muestra el selector de cuentas con el resto de las cuentas.
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Cartola histórica" del submenu "En pesos" del menu "Cuentas"
    When despliego el selector de cuentas
    Then se muestran todas las cuentas disponibles
    Examples:
      | rut         | password | empresa                |
      | 5.926.204-1 | Bice2026 | Inversiones J P S Ltda |

  @TestCase=288967
  @tagADO=cuentas @Historicas
  @tc:288967
  Scenario Outline: Validar el calculo entre un movimiento y saldo disponible al navegar por el paginado
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    When ingreso a la opcion "Cartola histórica" del submenu "En pesos" del menu "Cuentas"
    And selecciono dropdown opcion periodo
    And selecciono el periodo "<periodo>"
    And selecciono boton buscar
    And visualizo los primeros registros de la pagina 1 de resultados
    And obtengo registros de la pagina actual
    And selecciono la opcion "Siguiente" del paginador y navego a pagina 2
    And selecciono la opcion "Anterior" del paginador y navego a pagina 1
    Then valido que ambas listas coincidan
    Examples:
      | rut       | password | periodo                   | cuenta     | empresa                         |
      | 15626668K | Bice2026 | 31 mar 2026 - 30 abr 2026 | 01-31185-9 | Sociedad De Inversiones A&f Spa |

  @TestCase=288968
  @tagADO=cuentas @descargaArchivos
  @tc:288968
  Scenario Outline: Validar descarga de archivop Excel - Cartola otros periodos - MN
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    When ingreso a la opcion "Cartola histórica" del submenu "En pesos" del menu "Cuentas"
    And selecciono dropdown opcion periodo
    And selecciono el periodo "<periodo>"
    And selecciono boton buscar
    And selecciono el boton Opciones de descarga
    And selecciono la opcion de descarga "Descargar en Excel"
    Then visualizo pop up de descarga exitosa con texto "¡Listo! Descargaste la cartola."
    Then valido que los saldos en archivo "CartolaHistorica" descargado en formato ".xlsx" coincidan con el resumen de la cuenta "<cuenta>"
    Examples:
      | rut       | password | periodo                   | cuenta     | empresa                         |
      | 15626668K | Bice2026 | 31 mar 2026 - 30 abr 2026 | 01-31185-9 | Sociedad De Inversiones A&f Spa |

  @TestCase=338968
  @tagADO=cuentas @descargaArchivos
  @tc:338968
  Scenario Outline: Validar descarga de archivo PDF - Cartola otros periodos - MN
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    When ingreso a la opcion "Cartola histórica" del submenu "En pesos" del menu "Cuentas"
    And selecciono dropdown opcion periodo
    And selecciono el periodo "<periodo>"
    And selecciono boton buscar
    And selecciono el boton Opciones de descarga
    And selecciono la opcion de descarga "Descargar en PDF"
    Then visualizo pop up de descarga exitosa con texto "¡Listo! Descargaste la cartola."
    Then valido que el archivo en formato ".pdf" se descarga correctamente con nombre "CartolaHistorica"
    Examples:
      | rut       | password | periodo                   | cuenta     | empresa                         |
      | 15626668K | Bice2026 | 31 mar 2026 - 30 abr 2026 | 01-31185-9 | Sociedad De Inversiones A&f Spa |

  @TestCase=338969
  @tagADO=cuentas @descargaArchivos
  @tc:338969
  Scenario Outline: Validar descarga de archivo BICE - Cartola otros periodos - MN
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    When ingreso a la opcion "Cartola histórica" del submenu "En pesos" del menu "Cuentas"
    And selecciono dropdown opcion periodo
    And selecciono el periodo "<periodo>"
    And selecciono boton buscar
    And selecciono el boton Opciones de descarga
    And selecciono la opcion de descarga "Descargar en Formato BICE (.txt)"
    Then visualizo pop up de descarga exitosa con texto "¡Listo! Descargaste la cartola."
    Then valido que el archivo en formato ".txt" se descarga correctamente con nombre "CartolaHistorica"
    Examples:
      | rut       | password | periodo                   | cuenta     | empresa                         |
      | 15626668K | Bice2026 | 31 mar 2026 - 30 abr 2026 | 01-31185-9 | Sociedad De Inversiones A&f Spa |

  @TestCase=338970
  @tagADO=cuentas @descargaArchivos
  @tc:338970
  Scenario Outline: Validar descarga de archivo Swift - Cartola otros periodos - MN
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    When ingreso a la opcion "Cartola histórica" del submenu "En pesos" del menu "Cuentas"
    And selecciono dropdown opcion periodo
    And selecciono el periodo "<periodo>"
    And selecciono boton buscar
    And selecciono el boton Opciones de descarga
    And selecciono la opcion de descarga "Descargar en SWIFT MT940"
    Then visualizo pop up de descarga exitosa con texto "¡Listo! Descargaste la cartola."
    Then valido que el archivo en formato ".txt" se descarga correctamente con nombre "CartolaHistorica"
    Examples:
      | rut       | password | periodo                   | cuenta     | empresa                         |
      | 15626668K | Bice2026 | 31 mar 2026 - 30 abr 2026 | 01-31185-9 | Sociedad De Inversiones A&f Spa |

  @TestCase=338971
  @tagADO=cuentas @descargaArchivos
  @tc:338971
  Scenario Outline: Validar descarga de archivo H2H - Cartola otros periodos - MN
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    When ingreso a la opcion "Cartola histórica" del submenu "En pesos" del menu "Cuentas"
    And selecciono dropdown opcion periodo
    And selecciono el periodo "<periodo>"
    And selecciono boton buscar
    And selecciono el boton Opciones de descarga
    And selecciono la opcion de descarga "Descargar en H2H"
    Then visualizo pop up de descarga exitosa con texto "¡Listo! Descargaste la cartola."
    Then valido que el archivo en formato ".txt" se descarga correctamente con nombre "CartolaHistorica"
    Examples:
      | rut       | password | periodo                   | cuenta     | empresa                         |
      | 15626668K | Bice2026 | 31 mar 2026 - 30 abr 2026 | 01-31185-9 | Sociedad De Inversiones A&f Spa |

  @TestCase=338973
  @tagADO=cuentas @descargaArchivosSinMovimientos
  @tc:338973
  Scenario Outline: Descargar archivos - cuenta sin movimientos - Cartola otros periodos MN
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    When ingreso a la opcion "Cartola histórica" del submenu "En pesos" del menu "Cuentas"
    And selecciono dropdown opcion periodo
    And selecciono el periodo "<periodo>"
    And selecciono boton buscar
    And visualizo pantalla de periodo actual sin movimientos
    And selecciono el boton Opciones de descarga
    And selecciono la opcion de descarga "<opcionDescarga>"
    Then valido que el archivo en formato "<formato>" se descarga correctamente con nombre "CartolaHistorica"
    Examples:
      | rut       | password | periodo                   | cuenta     | opcionDescarga                   | formato | empresa                         |
      | 15626668K | Bice2026 | 30 ene 2026 - 27 feb 2026 | 01-31185-9 | Descargar en H2H                 | .txt    | Sociedad De Inversiones A&f Spa |
      | 15626668K | Bice2026 | 30 ene 2026 - 27 feb 2026 | 01-31185-9 | Descargar en PDF                 | .pdf    | Sociedad De Inversiones A&f Spa |
      | 15626668K | Bice2026 | 30 ene 2026 - 27 feb 2026 | 01-31185-9 | Descargar en SWIFT MT940         | .txt    | Sociedad De Inversiones A&f Spa |
      | 15626668K | Bice2026 | 30 ene 2026 - 27 feb 2026 | 01-31185-9 | Descargar en Formato BICE (.txt) | .txt    | Sociedad De Inversiones A&f Spa |
      | 15626668K | Bice2026 | 30 ene 2026 - 27 feb 2026 | 01-31185-9 | Descargar en Excel               | .xlsx   | Sociedad De Inversiones A&f Spa |

  @TestCase=338974
  @tagADO=cuentas @Historicas
  @tc:338974
  Scenario Outline: Imprimir movimientos - cartola historica
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    When ingreso a la opcion "<menu>" del submenu "<submenu>" del menu "Cuentas"
    And visualizo la pagina de Cartola histórica con su tabla
    And selecciono el boton Opciones de descarga
    And selecciono la opcion de descarga "Imprimir pantalla"
    Then se previsualiza pantalla de impresion de documento
    Examples:
      | rut         | password | submenu  | menu              | empresa                         |
      | 0015626668K | Bice2026 | En pesos | Cartola histórica | Sociedad De Inversiones A&f Spa |

  @TestCase=338975
  @tagADO=cuentas @descargaArchivosSinBuscarCuenta
  @tc:338975
  Scenario Outline: Validar descarga cambiando cuenta sin hacer clic en buscar
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    When ingreso a la opcion "Cartola histórica" del submenu "En pesos" del menu "Cuentas"
    And despliego el selector de cuentas
    And selecciono "<cuenta2>" del selector de cuentas
    And selecciono dropdown opcion periodo
    And selecciono el periodo "<periodo>"
    And selecciono el boton Opciones de descarga
    And selecciono la opcion de descarga "Descargar en Excel"
    Then visualizo pop up de descarga exitosa con texto "¡Listo! Descargaste la cartola."
    Then valido que los saldos en archivo "CartolaHistorica" descargado en formato ".xlsx" coincidan con el resumen de la cuenta "<cuenta1>"
    Examples:
      | rut      | password | periodo                   | cuenta1    | cuenta2    | empresa                |
      | 59262041 | Bice2026 | 27 feb 2026 - 31 mar 2026 | 01-73504-7 | 15-73747-6 | Inversiones J P S Ltda |

  @TestCase=338976
  @tagADO=cuentas @descargaArchivosSinBuscarPeriodo
  @tc:338976
  Scenario Outline: Validar descarga cambiando periodo sin hacer clic en buscar
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    When ingreso a la opcion "Cartola histórica" del submenu "En pesos" del menu "Cuentas"
    And despliego el selector de cuentas
    And selecciono "<cuenta>" del selector de cuentas
    And selecciono dropdown opcion periodo
    And selecciono el periodo "<periodo1>"
    And selecciono boton buscar
    And selecciono dropdown opcion periodo
    And selecciono el periodo "<periodo2>"
    And selecciono el boton Opciones de descarga
    And selecciono la opcion de descarga "Descargar en Excel"
    Then visualizo pop up de descarga exitosa con texto "¡Listo! Descargaste la cartola."
    Then valido que los saldos en archivo "CartolaHistorica" descargado en formato ".xlsx" coincidan con el resumen de la cuenta "<cuenta>"
    Examples:
      | rut         | password | periodo1                  | periodo2                  | cuenta     | empresa                |
      | 5.926.204-1 | Bice2026 | 31 mar 2026 - 30 abr 2026 | 27 feb 2026 - 31 mar 2026 | 15-73747-6 | Inversiones J P S Ltda |
