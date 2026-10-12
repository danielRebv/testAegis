@empresas_express @en_pesos @cartola_provisoria_mn @cartolasExpress
@plan:248381
@suite:263607
Feature: Cartola provisoria
  @TestCase=284927
  @tagADO=cuentas @cartProv
  @tc:284927
  Scenario Outline: Visualizar movimientos al seleccionar cada numero correspondiente en el paginador
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    When ingreso a la opcion "Cartola provisoria" del submenu "En pesos" del menu "Cuentas"
    And cambio la visualizacion por pagina a "<visualizacion>" registros
    Then valido que la visualizacion de registros cambie a "<visualizacion>" registros
    Examples:
      | rut       | password | visualizacion |cuenta|empresa|
      | 015626668K | Bice2026  | 10            |06-72989-4|Sociedad De Inversiones A&f Spa|
      | 015626668K | Bice2026  | 20            |06-72989-4|Sociedad De Inversiones A&f Spa|
      | 015626668K | Bice2026  | 30            |06-72989-4|Sociedad De Inversiones A&f Spa|
      | 015626668K | Bice2026  | 40            |06-72989-4|Sociedad De Inversiones A&f Spa|

  @TestCase=284928
  @tagADO=cuentas @cartProv
  @tc:284928
  Scenario Outline: Imprimir movimientos - cartola
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    When ingreso a la opcion "<menu>" del submenu "<submenu>" del menu "Cuentas"
    And selecciono el boton Opciones de descarga
    And selecciono la opcion de descarga "Imprimir pantalla"
    Then se previsualiza pantalla de impresion de documento
    Examples:
      | rut        | password | submenu            | menu                  |empresa|
      #| 015626668K | Bice2026     | En pesos           | Cartola otros períodos|
      | 015626668K | Bice2026     | En pesos           | Cartola provisoria    |Sociedad De Inversiones A&f Spa|
      #| 015626668K | Bice2026     | En dólares y euros | Cartola provisoria    |

  @TestCase=338977
  @tagADO=cuentas @cartProv
  @tc:338977
  Scenario Outline: Validar los tooltips segun figma que se muestran en cartola provisoria MN al hacer hover en los iconos de tooltip
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    When ingreso a la opcion "Cartola provisoria" del submenu "En pesos" del menu "Cuentas"
    Then valido despliegue tooltips de los saldos
    And visualizo el tooltip de la descripcion de los movimientos
    Examples:
      | rut       | password |cuenta|empresa|
      | 015626668K| Bice2026     |06-72989-4|Sociedad De Inversiones A&f Spa|

  @TestCase=338978
  @tagADO=cuentas @compruebaCalculoSaldosMn @cartProv
  @tc:338978
  Scenario Outline: Validar el calculo saldo disponible al navegar por el paginado - Cartola provisoria MN
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    When ingreso a la opcion "Cartola provisoria" del submenu "En pesos" del menu "Cuentas"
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
      | rut       | password |cuenta|empresa|
      | 015626668K| Bice2026   | 06-72989-4 |Sociedad De Inversiones A&f Spa|

  @TestCase=338979
  @tagADO=cuentas @descargaArchivos
  @tc:338979
  Scenario Outline: Validar descarga de archivop Excel - Cartola provisoria - MN
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    When ingreso a la opcion "Cartola provisoria" del submenu "En pesos" del menu "Cuentas"
    And selecciono el boton Opciones de descarga
    And selecciono la opcion de descarga "Descargar en Excel"
    Then valido que los saldos en archivo "CartolaProvisoria" descargado en formato ".xlsx" coincidan con el resumen de la cuenta "<cuenta>"
    Examples:
      | rut       | password |cuenta|empresa|
      | 015626668K| Bice2026     |06-72989-4 |Sociedad De Inversiones A&f Spa|

  @TestCase=338980
  @tagADO=cuentas @descargaArchivos
  @tc:338980
  Scenario Outline: Validar descarga de archivo PDF - Cartola provisoria - MN
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    When ingreso a la opcion "Cartola provisoria" del submenu "En pesos" del menu "Cuentas"
    And selecciono el boton Opciones de descarga
    And selecciono la opcion de descarga "Descargar en PDF"
    Then visualizo pop up de descarga exitosa con texto "¡Listo! Descargaste la cartola."
    And valido que el archivo en formato ".pdf" se descarga correctamente con nombre "CartolaProvisoria"
    Examples:
      | rut       | password |cuenta|empresa|
      | 015626668K| Bice2026     |06-72989-4 |Sociedad De Inversiones A&f Spa|

  @TestCase=338981
  @tagADO=cuentas @descargaArchivos
  @tc:338981
  Scenario Outline: Validar descarga de archivo BICE - Cartola provisoria - MN
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    When ingreso a la opcion "Cartola provisoria" del submenu "En pesos" del menu "Cuentas"
    And selecciono el boton Opciones de descarga
    And selecciono la opcion de descarga "Descargar en Formato BICE (.txt)"
    Then visualizo pop up de descarga exitosa con texto "¡Listo! Descargaste la cartola."
    Then valido que el archivo en formato ".txt" se descarga correctamente con nombre "CartolaProvisoria"
    Examples:
      | rut       | password |cuenta|empresa|
      | 015626668K| Bice2026     |06-72989-4 |Sociedad De Inversiones A&f Spa|

  @TestCase=338982
  @tagADO=cuentas @descargaArchivos
  @tc:338982
  Scenario Outline: Validar descarga de archivo Swift - Cartola provisoria - MN
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    When ingreso a la opcion "Cartola provisoria" del submenu "En pesos" del menu "Cuentas"
    And selecciono el boton Opciones de descarga
    And selecciono la opcion de descarga "Descargar en SWIFT MT940"
    Then visualizo pop up de descarga exitosa con texto "¡Listo! Descargaste la cartola."
    Then valido que el archivo en formato ".txt" se descarga correctamente con nombre "CartolaProvisoria"
    Examples:
      | rut       | password |cuenta|empresa|
      | 015626668K| Bice2026     |06-72989-4 |Sociedad De Inversiones A&f Spa|

  @TestCase=338983
  @tagADO=cuentas @descargaArchivosSinMovimientos
  @tc:338983
  Scenario Outline: Descargar archivos - cuenta sin movimientos - cartola provisoria MN
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    When ingreso a la opcion "Cartola provisoria" del submenu "En pesos" del menu "Cuentas"
    And visualizo pantalla de periodo actual sin movimientos
    And selecciono el boton Opciones de descarga
    And selecciono la opcion de descarga "<opcionDescarga>"
    Then valido que el archivo en formato "<formato>" se descarga correctamente con nombre "CartolaProvisoria"
    Examples:
      | rut     | password |opcionDescarga                  |formato|empresa|
      | 015626668K| Bice2026     |Descargar en PDF                | .pdf  |Alimentos Y Frutos S A         |
      | 015626668K| Bice2026     |Descargar en SWIFT MT940        | .txt  |Alimentos Y Frutos S A         |
      | 015626668K| Bice2026     |Descargar en Formato BICE (.txt)| .txt  |Alimentos Y Frutos S A         |
      | 015626668K| Bice2026     |Descargar en Excel              | .xlsx |Alimentos Y Frutos S A         |

  @TestCase=338984
  @tagADO=cuentas @ProvisoriaBanner
  @tc:338984
  Scenario Outline: Validar que Banner de Connec en desktop - cartolas provisorias MN
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    When ingreso a la opcion "Cartola provisoria" del submenu "En pesos" del menu "Cuentas"
    And visualizo la pagina de Cartola provisoria con su tabla
    And selecciono boton agendar una hora
    Then valido redireccionamiento a pantalla de agendamiento
    Examples:
      | rut       | password |empresa|
      | 015626668K | Bice2026  |Sociedad De Inversiones A&f Spa|
