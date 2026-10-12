@empresas_express @en_dolares_euros @cartola_provisoria_mx @cartolasExpress
@plan:248381
@suite:263610
Feature: Cartola provisoria en MX

  @TestCase=338957
  @tagADO=cuentas @cartProv
  @tc:338957
  Scenario Outline: Visualizar movimientos al seleccionar cada numero correspondiente en el paginador
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    When ingreso a la opcion "Cartola provisoria" del submenu "En dólares y euros" del menu "Cuentas"
    And despliego el selector de cuentas
    And selecciono "<cuenta>" del selector de cuentas
    And cambio la visualizacion por pagina a "<visualizacion>" registros
    Then valido que la visualizacion de registros cambie a "<visualizacion>" registros
    Examples:
      | rut      | password | visualizacion | cuenta         | empresa                            |
      | 59262041 | 5678     | 10            | 013-07-00654-1 | Silva Abogados & Compañia Limitada |
      | 59262041 | 5678     | 20            | 013-07-00654-1 | Silva Abogados & Compañia Limitada |
      | 59262041 | 5678     | 30            | 013-07-00654-1 | Silva Abogados & Compañia Limitada |
      | 59262041 | 5678     | 40            | 013-07-00654-1 | Silva Abogados & Compañia Limitada |

  @TestCase=338958
  @tagADO=cuentas @cartProv
  @tc:338958
  Scenario Outline: Imprimir movimientos - cartola
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    When ingreso a la opcion "<menu>" del submenu "<submenu>" del menu "Cuentas"
    And selecciono el boton Opciones de descarga
    And selecciono la opcion de descarga "Imprimir pantalla"
    Then se previsualiza pantalla de impresion de documento
    Examples:
      | rut        | password | submenu            | menu               | empresa                            |
      | 0059262041 | 5678     | En dólares y euros | Cartola provisoria | Silva Abogados & Compañia Limitada |

  @TestCase=338959
  @tagADO=cuentas @tooltipsCompletos @cartProv
  @tc:338959
  Scenario Outline: Validar los tooltips segun figma que se muestran en cartola provisoria MX al hacer hover en los iconos de tooltip
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    When ingreso a la opcion "Cartola provisoria" del submenu "En dólares y euros" del menu "Cuentas"
    And despliego el selector de cuentas
    And selecciono "<cuenta>" del selector de cuentas
    Then valido despliegue tooltips de los saldos
    And visualizo el tooltip de la descripcion de los movimientos
    Examples:
      | rut        | password | cuenta         | empresa                            |
      | 0059262041 | 5678     | 013-07-00654-1 | Silva Abogados & Compañia Limitada |

  @TestCase=338960
  @tagADO=cuentas @cartProv
  @tc:338960
  Scenario Outline: Validar que al  ingresar a cartolas provisoria MN con mas de una cuenta la primera se cargue por defecto  y muestra el selector de cuentas con el resto de las cuentas.
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Cartola provisoria" del submenu "En dólares y euros" del menu "Cuentas"
    When despliego el selector de cuentas
    Then se muestran todas las cuentas disponibles
    Examples:
      | rut        | password | empresa                            |
      | 0059262041 | 5678     | Silva Abogados & Compañia Limitada |

  @TestCase=338961
  @tagADO=cuentas @compruebaCalculoSaldosMx @cartProvMx
  @tc:338961
  Scenario Outline: Validar el calculo saldo disponible al navegar por el paginado - Cartola provisoria MX
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    When ingreso a la opcion "Cartola provisoria" del submenu "En dólares y euros" del menu "Cuentas"
    And despliego el selector de cuentas
    And selecciono "<cuenta>" del selector de cuentas
    And visualizo los primeros registros de la pagina 1 de resultados
    And obtengo registros de la pagina actual
    And selecciono la opcion "Siguiente" del paginador y navego a pagina 2
    And selecciono la opcion "Anterior" del paginador y navego a pagina 1
    Then valido que ambas listas coincidan
    And obtengo registros de la pagina actual
    And selecciono la opcion "Siguiente" del paginador y navego a pagina 2
    And obtengo registros de la pagina actual
    And selecciono la opcion "Siguiente" del paginador y navego a pagina 3
    And selecciono la opcion "Anterior" del paginador y navego a pagina 2
    Then coinciden los saldos al volver a la pagina dos
    Examples:
      | rut        | password | cuenta         | empresa                            |
      | 0059262041 | 5678     | 013-07-00654-1 | Silva Abogados & Compañia Limitada |

  @TestCase=338962
  @tagADO=cuentas @descargaArchivos
  @tc:338962
  Scenario Outline: Validar descarga de archivo Excel - Cartola provisoria - MX
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    When ingreso a la opcion "Cartola provisoria" del submenu "En dólares y euros" del menu "Cuentas"
    And despliego el selector de cuentas
    And selecciono "<cuenta>" del selector de cuentas
    And selecciono el boton Opciones de descarga
    And selecciono la opcion de descarga "Descargar en Excel"
    Then visualizo pop up de descarga exitosa con texto "¡Listo! Descargaste la cartola."
    Then valido que los saldos en archivo "CartolaProvisoria" descargado en formato ".xlsx" coincidan con el resumen de la cuenta "<cuenta>"
    Examples:
      | rut        | password | cuenta         | empresa                            |
      | 0059262041 | 5678     | 013-07-00654-1 | Silva Abogados & Compañia Limitada |

  @TestCase=338963
  @tagADO=cuentas @descargaArchivos
  @tc:338963
  Scenario Outline: Validar descarga de archivo PDF - Cartola provisoria - MX
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    When ingreso a la opcion "Cartola provisoria" del submenu "En dólares y euros" del menu "Cuentas"
    And despliego el selector de cuentas
    And selecciono "<cuenta>" del selector de cuentas
    And selecciono el boton Opciones de descarga
    And selecciono la opcion de descarga "Descargar en PDF"
    Then visualizo pop up de descarga exitosa con texto "¡Listo! Descargaste la cartola."
    Then valido que el archivo en formato ".pdf" se descarga correctamente con nombre "CartolaProvisoria"
    Examples:
      | rut        | password | cuenta         | empresa                            |
      | 0059262041 | 5678     | 013-07-00654-1 | Silva Abogados & Compañia Limitada |

  @TestCase=338964
  @tagADO=cuentas @descargaArchivos
  @tc:338964
  Scenario Outline: Validar descarga de archivo BICE - Cartola provisoria - MX
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    When ingreso a la opcion "Cartola provisoria" del submenu "En dólares y euros" del menu "Cuentas"
    And despliego el selector de cuentas
    And selecciono "<cuenta>" del selector de cuentas
    And selecciono el boton Opciones de descarga
    And selecciono la opcion de descarga "Descargar en Formato BICE (.txt)"
    Then visualizo pop up de descarga exitosa con texto "¡Listo! Descargaste la cartola."
    Then valido que el archivo en formato ".txt" se descarga correctamente con nombre "CartolaProvisoria"
    Examples:
      | rut        | password | cuenta         | empresa                            |
      | 0059262041 | 5678     | 013-07-00654-1 | Silva Abogados & Compañia Limitada |

  @TestCase=338965
  @tagADO=cuentas @descargaArchivos
  @tc:338965
  Scenario Outline: Validar descarga de archivo Swift - Cartola provisoria - MX
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    When ingreso a la opcion "Cartola provisoria" del submenu "En dólares y euros" del menu "Cuentas"
    And despliego el selector de cuentas
    And selecciono "<cuenta>" del selector de cuentas
    And selecciono el boton Opciones de descarga
    And selecciono la opcion de descarga "Descargar en SWIFT MT940"
    Then valido que el archivo en formato ".txt" se descarga correctamente con nombre "CartolaProvisoria"
    Examples:
      | rut        | password | cuenta         | empresa                            |
      | 0059262041 | 5678     | 013-07-00654-1 | Silva Abogados & Compañia Limitada |

  @TestCase=338966
  @tagADO=cuentas @descargaArchivosSinMovimientos
  @tc:338966
  Scenario Outline: Descargar archivos - cuenta sin movimientos - cartola provisoria MX
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    When ingreso a la opcion "Cartola provisoria" del submenu "En dólares y euros" del menu "Cuentas"
    And despliego el selector de cuentas
    And selecciono "<cuenta>" del selector de cuentas
    And visualizo pantalla de periodo actual sin movimientos
    And selecciono el boton Opciones de descarga
    And selecciono la opcion de descarga "<opcionDescarga>"
    Then valido que el archivo en formato "<formato>" se descarga correctamente con nombre "CartolaProvisoria"
    Examples:
      | rut      | password | opcionDescarga                   | formato | cuenta         | empresa                            |
      | 59262041 | 5678     | Descargar en PDF                 | .pdf    | 142-07-00190-3 | Silva Abogados & Compañia Limitada |
      | 59262041 | 5678     | Descargar en SWIFT MT940         | .txt    | 142-07-00190-3 | Silva Abogados & Compañia Limitada |
      | 59262041 | 5678     | Descargar en Formato BICE (.txt) | .txt    | 142-07-00190-3 | Silva Abogados & Compañia Limitada |
      | 59262041 | 5678     | Descargar en Excel               | .xlsx   | 142-07-00190-3 | Silva Abogados & Compañia Limitada |

  @TestCase=338967
  @tagADO=cuentas @ProvisoriaBanner
  @tc:338967
  Scenario Outline: Validar que Banner de Connec en desktop - cartolas provisorias MX
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    When ingreso a la opcion "Cartola provisoria" del submenu "En dólares y euros" del menu "Cuentas"
    And visualizo la pagina de Cartola provisoria con su tabla
    And selecciono boton agendar una hora
    Then valido redireccionamiento a pantalla de agendamiento
    Examples:
      | rut      | password | empresa                            |
      | 59262041 | 5678     | Silva Abogados & Compañia Limitada |
