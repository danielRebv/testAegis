@empresas_express @nominas_en_linea @Firmar
@plan:248381
@suite:263612
Feature: Pagos Masivos - Nominas en Linea - Firmar

  @TestCase=307097
  @tagADO=pagos_masivos
  @tc:307097
  Scenario Outline: FIRMAR NOMINAS EN LINEA - Visualizar mensaje cuando no hay nominas para firmar
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Firmar" del submenu "Nóminas en línea" del menu "Pagos masivos"
    And valido pantalla principal de firmar nominas en linea
    Then valido mensaje no tienes nominas pendientes para firmar
    Examples:
      | rut        | password | empresa                            |
      | 0059262041 | 5678     | Silva Abogados & Compañia Limitada |

  @TestCase=307098
  @tagADO=pagos_masivos
  @tc:307098
  #Usuario debe ser valido como delegado
  Scenario Outline: FIRMAR NOMINAS EN LINEA - No visualizar pestana de firma en usuario delegado
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And ingreso a la opcion "Firmar" del submenu "Nóminas en línea" del menu "Pagos masivos"
    Then no visualizo pestana firmar nominas en linea
    Examples:
      | rut        | password |
      | 0081161054 | 5678     |

  @TestCase=307099
  @tagADO=pagos_masivos
  @tc:307099
  Scenario Outline: FIRMAR NOMINAS EN LINEA - Ordenar nominas por fecha descendente
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And ingreso a la opcion "Firmar" del submenu "Nóminas en línea" del menu "Pagos masivos"
    And valido pantalla principal de firmar nominas en linea
    Then valido orden de fecha descentende en firmar nominas en linea
    Examples:
      | rut        | password |
      | 0066342271 | 5678     |

  @TestCase=309863
  @tagADO=pagos_masivos
  @tc:309863
  Scenario Outline: Nomina en linea - validar timeline con una firma
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And ingreso a la opcion "Firmar" del submenu "Nóminas en línea" del menu "Pagos masivos"
    And valido firmma en timeline
    Examples:
      | rut        | password |
      | 0066342271 | 5678     |

  @TestCase=309864
  @tagADO=pagos_masivos
  @tc:309864
  Scenario Outline: Nomina en linea - validar contador sin nóminas para firmar y liberar
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Firmar" del submenu "Nóminas en línea" del menu "Pagos masivos"
    And valido pantalla principal de firmar nominas en linea
    Then valido mensaje no tienes nominas pendientes para firmar
    Examples:
      | rut        | password | empresa                            |
      | 0059262041 | 5678     | SILVA ABOGADOS & COMPAÑIA LIMITADA |

  @TestCase=319776
  @tagADO=pagos_masivos
  @tc:319776
  Scenario Outline: Nomina en linea - validar totalizador en firmar segun figma
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Firmar" del submenu "Nóminas en línea" del menu "Pagos masivos"
    Then valido totalizador contenga los componentes correspondientes
    Examples:
      | rut       | password | empresa                         |
      | 15626668K | 5678     | SOCIEDAD DE INVERSIONES A&F SPA |

  @TestCase=319777
  @tagADO=pagos_masivos
  @tc:319777
  Scenario Outline: Nomina en linea - validar espaciados para estados vacios
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Firmar" del submenu "Nóminas en línea" del menu "Pagos masivos"
    Then valido espaciado en mensaje de no existencia de nominas en "firmar"
    And valido espaciado en mensaje de no existencia de nominas en "<tab>"
    Examples:
      | rut        | password | empresa           | tab     |
      | 0072322681 | 5678     | A F P HABITAT S A | liberar |

  @TestCase=319779
  @tagADO=pagos_masivos
  @tc:319779
  Scenario Outline: Nomina en linea - Validar que al firmar no permita volver a firmar con el mismo usuario
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Firmar" del submenu "Nóminas en línea" del menu "Pagos masivos"
    And firmo el primer registro de nomina con exito
    And retorno a la pestana "firmar" desde comprobante
    Then valido que no se encuentra disponible para firmar la misma nomina
    Examples:
      | rut       | password | empresa                         |
      | 15626668K | 5678     | SOCIEDAD DE INVERSIONES A&F SPA |

  @TestCase=319780
  @tagADO=pagos_masivos
  @tc:319780
  Scenario Outline: Nomina en linea - Firmar nomina quedando pendiente de liberacion
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Firmar" del submenu "Nóminas en línea" del menu "Pagos masivos"
    And firmo el primer registro de nomina con exito
    Then valido que se desplieguen botones "Liberar" "Liberar en otro momento"
    Examples:
      | rut       | password | empresa                         |
      | 15626668K | 5678     | SOCIEDAD DE INVERSIONES A&F SPA |

  @TestCase=319781
  @tagADO=pagos_masivos
  @tc:319781
  Scenario Outline: Nomina en linea - Validar que el monto total corresponde a la suma de las operaciones aprobadas
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    And valido pagina principal del portal
    And ingreso a la opcion "Registrar" del submenu "Nóminas en línea" del menu "Pagos masivos"
    And registro y "firmo en otro momento" nomina con datos "<cuenta>" "<tipoNomina>" "<formatoArchivo>" "Automated test" "<archivo>"
    And presiono boton "registrar otra nomina" y valido que me pantalla
    And registro y "firmo en otro momento" nomina con datos "<cuenta>" "<tipoNomina>" "<formatoArchivo>" "Automated test" "<archivo>"
    And presiono boton "ir a nominas en linea" y valido que me pantalla
    When firmo las dos primeras operaciones desde el tab firma
    Then valido que coincida la suma de nominas y cantidad de nominas en comprobante
    And valido descarga correcta de resumen individual de registros firmados
    Examples:
      | rut        | password | cuenta     | tipoNomina | formatoArchivo        | archivo              |
      | 0072758374 | 5678     | 14-70334-9 | OTROS      | Nuevo Portal Empresas | nom-rechazofinal.csv |

  @TestCase=319782
  @tagADO=pagos_masivos
  @tc:319782
  Scenario Outline: Nomina en linea - Visualizar nominas en estado de firma pendiente con apoderados
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    And valido pagina principal del portal
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Registrar" del submenu "Nóminas en línea" del menu "Pagos masivos"
    And registro y "firmo en otro momento" nomina con datos "<cuenta>" "<tipoNomina>" "<formatoArchivo>" "Automated test" "<archivo>"
    And presiono boton "ir a nominas en linea" y valido que me pantalla
    When ingreso a tab "firmar"
    Then valido que se visualiza nomina con valor "<estado>"
    Examples:
      | rut        | password | empresa               | cuenta     | tipoNomina | formatoArchivo        | archivo              | estado      |
      | 0072758374 | 5678     | Suc Michael Kast Rist | 14-70334-9 | OTROS      | Nuevo Portal Empresas | nom-rechazofinal.csv | Para firmar |
      | 0109514144 | 5678     | Suc Michael Kast Rist | 14-70334-9 | OTROS      | Nuevo Portal Empresas | nom-rechazofinal.csv | Para firmar |

  @TestCase=319783
  @tagADO=pagos_masivos
  @tc:319783
  Scenario Outline: Nomina en linea - Visualizar nominas en estado de firma para apoderados clase b
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Registrar" del submenu "Nóminas en línea" del menu "Pagos masivos"
    And registro y "firmo en otro momento" nomina con datos "<cuenta>" "<tipoNomina>" "<formatoArchivo>" "Automated test" "<archivo>"
    And presiono boton "ir a nominas en linea" y valido que me pantalla
    When ingreso a tab "firmar"
    And valido que se visualiza nomina con valor "Para firmar"
    And firmo el primer registro de nomina con exito
    And valido comprobante de firma existosa pero pendiente de firmas
    And ingreso al perfil y cierro sesion
    And inicio sesion con rut "<rutDos>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Firmar" del submenu "Nóminas en línea" del menu "Pagos masivos"
    Then valido que se visualiza nomina con valor "Firmada parcialmente"
    And valido timeline de nomina "Firmada parcialmente"
    Examples:
      | rut        | password | rutDos     | empresa              | cuenta     | tipoNomina | formatoArchivo        | archivo              |
      | 0063608181 | 5678     | 0049373333 | Inversiones Cmpc S A | 01-25560-6 | OTROS      | Nuevo Portal Empresas | nom-rechazofinal.csv |

  @TestCase=324054
  @tagADO=pagos_masivos
  @tc:324054
  #Rut requiere autenticacion por token pass
  Scenario Outline: Firmar Nomina - Ingresar codigo incorrecto token bice pass
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    And ingreso a la opcion "Registrar" del submenu "Nóminas en línea" del menu "Pagos masivos"
    And registro y "firmo en otro momento" nomina con datos "<cuenta>" "<tipoNomina>" "<formatoArchivo>" "Automated test" "<archivo>"
    And presiono boton "ir a nominas en linea" y valido que me pantalla
    When ingreso a tab "firmar"
    And valido que se visualiza nomina con valor "Para firmar"
    And firmo el primer registro de nomina con exito
    Then valido el detalle de la nomina en autoriza con dispositivo
    And valido mensaje al ingresar codigo incorrecto en autoriza con dispositivo
    Examples:
      | rut        | password | cuenta     | tipoNomina  | formatoArchivo | archivo         |
      | 0072758374 | 5678     | 14-70334-9 | PROVEEDORES | Portal Clásico | PROVEEDORES.csv |

  @TestCase=324055
  @tagADO=pagos_masivos
  @tc:324055
  Scenario Outline: Firmar Nomina - Validar contador de nominas
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    When ingreso a la opcion "Firmar" del submenu "Nóminas en línea" del menu "Pagos masivos"
    Then valido el contador de nominas en pestana firmar
    Examples:
      | rut        | password |
      | 0072758374 | 5678     |
