@portal_empresas_express @resumen_inversiones
@plan:248381
@suite:341724
Feature: Portal Empresas Express - Bice Inversiones - Resumen de inversiones - Inversiones

  @TestCase=284893
  @tagADO=Inversiones
  @tc:284893
  Scenario Outline: Ingresar al resumen de inversiones con cliente que solo tiene facultades en fisban
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Inversiones" del submenu "Resumen de inversiones" del menu "BICE Inversiones"
    Then valido que cliente "<tipocliente>" posee la facultad "<facultades>" contrato "<numeroContrato>" y "<puede>" visualizar pantalla "Resumen de inversiones"
    Examples:
      | rut        | password | empresa                                  | tipocliente | facultades | numeroContrato | puede |
      | 0050823490 | 5678     | INVERSIONES VARTAN SPA                   | apoderado   | 57         |                | si    |
      | 0103154103 | 5678     | SIND DE EMP DE PILOT Y TECN LAN CHILE SA | apoderado   | 56         |                | si    |
      | 0060668728 | 5678     | INVERSIONES BALGAR LTDA                  | apoderado   | 01         |                | si    |
      | 0153780749 | 5678     | FUNDACION DAEL                           | apoderado   | 08         |                | si    |
      | 0063931624 | 5678     | CAMARA CHILENO SUECA DE COMERCIO A G     | apoderado   | 60         |                | si    |
      | 0070137313 | 5678     | FUNDACION CINCUENTENARIO CCHC            | operador    | 94         | 167            | si    |
      | 0050787028 | 5678     | SEA FLAVORS S A                          | operador    |            |                | no    |

  @TestCase=284894
  @TagADO=inversiones
  @tc:284894
  Scenario Outline: Portal Empresas Express - Resumen de inversiones
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Inversiones" del submenu "Resumen de inversiones" del menu "BICE Inversiones"
    And validamos Perfil de inversionista
    And validar label perfil inversionista
    And Validar interaccion tooplip activos
    And validar interacción tooplip rentabilidad
    And validamos tabla de Resumen
    Then se verifica en la consola que el evento 'page_view' se haya disparado
    Examples:
      | rut        | password | empresa               |
      | 0047741327 | 5678     | INVERSIONES EL ADARVE |
      | 0047741327 | 5678     | INMOBILIARIA CANTERAS |

  @TestCase=284895
  @TagADO=inversiones
  @tc:284895
  Scenario Outline: Portal Empresas Express - Inversiones dashboard graficos
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Inversiones" del submenu "Resumen de inversiones" del menu "BICE Inversiones"
    And validamos presencia de la card evolucion "Evolución de los activos"
    And validamos presencia de la card distribucion "Distribución de los activos por moneda"
    And validamos que la tabla muestre la moneda "USD"
    And validamos que la tabla muestre la moneda "EUR"
    Then validamos que la tabla muestre la moneda "UF"
    Examples:
      | rut        | password | empresa               |
      | 0047741327 | 5678     | INMOBILIARIA CANTERAS |

  @TestCase=284896
  @TagADO=inversiones
  @tc:284896
  Scenario Outline: Portal Empresas Express - Inversiones dashboard-Soporte
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Inversiones" del submenu "Resumen de inversiones" del menu "BICE Inversiones"
    And validamos que el usuario se encuentra en el modulo de inversiones
    And validamos la card de Mercados en linea
    And validamos la card de informate para invertir
    And Validamos la card de Servicio al cliente BICE
    And seleccionamos url revisar indicadores "Revisar Indicadores"
    And seleccionamos url revisar "Acceder a mas informacion"
    Then validamos ver mas y menos en aclaraciones sobre la informacion
    Examples:
      | rut        | password | empresa               |
      | 0047741327 | 5678     | INVERSIONES EL ADARVE |

  @TestCase=284897
  @TagADO=inversiones
  @tc:284897
  Scenario Outline: Portal Empresas Express - Inversiones con contrato y sin inversiones
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Inversiones" del submenu "Resumen de inversiones" del menu "BICE Inversiones"
    Then validamos cliente con contrato y sin inversion "En este momento no tienes inversiones"
    Examples:
      | rut        | password | empresa                            |
      | 0047740622 | 5678     | INVERSIONES SANTA MARTA Y CIA LTDA |

  @TestCase=288966
  @tagADO=inversiones
  @tc:288966
  Scenario Outline: Home Resumen de Inversiones para clientes solo BICE Inversiones
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And ingreso a la opcion "Inversiones" del submenu "Resumen de inversiones" del menu "BICE Inversiones"
    Then valido pantalla inversiones de resumen de inversiones
    Examples:
      | rut        | password |
      | 0050823490 | 5678     |
      | 0070137313 | 5678     |

  @TestCase=312099
  @tagADO=inversiones
  @tc:312099
  Scenario Outline: Resumen de inversiones - validar despliegue de secciones en resumen mensual
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Inversiones" del submenu "Resumen de inversiones" del menu "BICE Inversiones"
    Then valido despliega correctamente la seccion Cuentas en las que inviertes
    And valido despliega correctamente la seccion Servicio al cliente BICE Inversiones
    And valido despliega correctamente la seccion Aclaraciones sobre la informacion
    And valido despliega correctamente la seccion Footer BANCO BICE
    Examples:
      | rut      | password | empresa                           |
      | 56638288 | 5678     | RENTAS LAGUNA ICALMA DOS LIMITADA |

  @TestCase=312100
  @tagADO=inversiones
  @tc:312100
  Scenario Outline: Resumen de inversiones - validar despliegue de grafico
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Inversiones" del submenu "Resumen de inversiones" del menu "BICE Inversiones"
    Then valido que se despliegue el grafico correcto para "<tab>"
    Examples:
      | rut      | password | empresa                           | tab                     |
      | 56638288 | 5678     | RENTAS LAGUNA ICALMA DOS LIMITADA | Evolución de activos    |
      | 56638288 | 5678     | RENTAS LAGUNA ICALMA DOS LIMITADA | Distribución por moneda |

  @TestCase=312101
  @tagADO=inversiones
  @tc:312101
  Scenario Outline: Resumen de inversiones - validar que redirige a la url desde las secciones de enlace
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Inversiones" del submenu "Resumen de inversiones" del menu "BICE Inversiones"
    And presiono boton de enlace de "<seccion>"
    Then valido que me redirige a la url "<url>"
    Examples:
      | rut      | password | empresa                           | seccion                   | url                                                                     |
      | 56638288 | 5678     | RENTAS LAGUNA ICALMA DOS LIMITADA | Revisar indicadores       | https://mercadosenlinea.biceinversiones.cl/www/index.html               |
      | 56638288 | 5678     | RENTAS LAGUNA ICALMA DOS LIMITADA | Acceder a más información | https://banco.bice.cl/inversiones/aprende-a-invertir/invertir-informado |

  @TestCase=335810
  @tagADO=inversiones
  @tc:335810
  Scenario Outline: Resumen de inversiones - Validar mensaje emergente de cliente sin alguno de los contratos pero con inversiones
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Inversiones" del submenu "Resumen de inversiones" del menu "BICE Inversiones"
    And valido el mensaje emergente "<mensaje>" que indica que no tengo el CGF firmado
    Then valido el mensaje "Contamos con productos a medida, según el perfil de inversionista y los objetivos de inversión." y su redireccion a fondos mutuos
    Examples:
      | rut        | password | empresa                                  | mensaje                                                                                                                 |
      | 0061283080 | 5678     | Omega Factoring S A                      | Las personas apoderadas deben firmar el contrato para poder invertir en fondos mutuos. Llámanos para que te asesoremos. |
      | 0085492403 | 5678     | Fund De Aerobiologia Medio Ambie Y Salud | Las personas apoderadas deben firmar el contrato para invertir en acciones. Llámanos al 600 400 4000 para asesorarte.   |


  @TestCase=335811
  @tagADO=inversiones
  @tc:335811
  Scenario Outline: Resumen de inversiones - Validar mensajes emergentes de cliente sin alguno de los contratos y sin inversiones
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Inversiones" del submenu "Resumen de inversiones" del menu "BICE Inversiones"
    And valido el mensaje emergente "<mensaje>" que indica que no tengo el CGF firmado
    Then valido el grafico de evolucion de activos con texto "Evolución del patrimonio" mostrando las inversiones de mi ultimo anio
    Examples:
      | rut        | password | empresa                                  | mensaje                                                                                                                      |
      | 0045329100 | 5678     | Administradora General De Fondos Sura Sa | Las personas apoderadas deben firmar el contrato para poder invertir en fondos mutuos. Llámanos para que te asesoremos.      |
      | 0105458231 | 5678     | Jorg Kamper Asesorias E Ingenieria Eirl  | Las personas apoderadas deben firmar el contrato para invertir en acciones. Llámanos al 600 400 4000 para asesorarte.        |
      | 0046857496 | 5678     | Comunidad Parcelas Dona Isidora          | Sigue planeando el futuro financiero de la empresa. Llámanos al 600 400 4000 para firmar los contratos y seguir invirtiendo. |

  @TestCase=335812
  @tagADO=inversiones
  @tc:335812
  Scenario Outline: Resumen de inversiones - Validar mensaje general de cliente sin contratos ni inversiones
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Inversiones" del submenu "Resumen de inversiones" del menu "BICE Inversiones"
    Then valido el mensaje general "<mensaje>" de cliente sin inversiones ni contratos
    Examples:
      | rut        | password | empresa                   | mensaje                                                                                                                           |
      | 005762244K | 5678     | Prado Y Compañia Limitada | Contacta a la Ejecutiva/o de la empresa o llámanos al 600 400 4000 para que te asesoremos, y la empresa pueda empezar a invertir. |

  @TestCase=335813
  @tagADO=inversiones
  @tc:335813
  Scenario Outline: Resumen de inversiones - Validar cliente con contratos firmados sin inversiones
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Inversiones" del submenu "Resumen de inversiones" del menu "BICE Inversiones"
    Then valido el mensaje "Contamos con productos a medida, según el perfil de inversionista y los objetivos de inversión." y su redireccion a fondos mutuos
    Examples:
      | rut        | password | empresa             |
      | 0061283080 | 5678     | Omega Factoring S A |