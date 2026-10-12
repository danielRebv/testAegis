@portal_empresas @fondos_mutuos @invertir_rescatar
@plan:248381
@suite:321369
Feature: Portal Empresas Express - Bice Inversiones - Fondos mutuos - Invertir y rescatar

  @TestCase=284898
  @tagADO=Inversiones
  @tc:284898
  Scenario Outline: Invertir en FFMM Nuevo
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And ingreso a la opcion "Invertir y rescatar" del submenu "Fondos mutuos" del menu "BICE Inversiones"
    And visualizo pantalla invertir y rescatar fondos mutuos
    And selecciono tab "Otros fondos para invertir" en invertir y rescatar fondos mutuos
    And selecciono fondo mutuo "<fondoMutuo>" para "invertir"
    And selecciono tipo cuenta "<tipoCuenta>" en fondo mutuo a invertir
    And selecciono tipo serie "<tipoSerie>" en fondo mutuo a invertir
    And ingreso monto a invertir "<montoInvertir>"
    And presiono boton continuar en fondo mutuo a invertir
    And ingreso "<password>" en autoriza la inversion
    And presiono boton confirmar en fondo mutuo a invertir
    Then valido ingreso de inversion listo
    Examples:
      | rut        | password | fondoMutuo                                     | tipoCuenta                | tipoSerie | montoInvertir |
      | 0093364619 | 5678     | Fondo Mutuo BICE Estrategia Balanceada         | Cuenta corriente          | Clásica   | 7             |
      | 0093364619 | 5678     | Fondo Mutuo BICE Digital Estrategia Balanceada | Caja de inversiones Nº 00 | Digital   | 7             |

  @TestCase=284899
  @tagADO=Inversiones
  @tc:284899
  Scenario Outline: Invetir en FFMM que ya Invierte
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And ingreso a la opcion "Invertir y rescatar" del submenu "Fondos mutuos" del menu "BICE Inversiones"
    And visualizo pantalla invertir y rescatar fondos mutuos
    And selecciono fondo mutuo "<fondoMutuo>" para "invertir más"
    And selecciono tipo cuenta "<tipoCuenta>" en fondo mutuo a invertir
    And selecciono tipo serie "<tipoSerie>" en fondo mutuo a invertir
    And ingreso monto a invertir "<montoInvertir>"
    And presiono boton continuar en fondo mutuo a invertir
    And ingreso "<password>" en autoriza la inversion
    And presiono boton confirmar en fondo mutuo a invertir
    Then valido ingreso de inversion listo
    Examples:
      | rut        | password | fondoMutuo                      | tipoCuenta                | tipoSerie | montoInvertir |
      | 0035251812 | 5678     | BICE Acciones Mundo Sustentable | Cuenta corriente          | Clásica   | 1             |
      | 005915348K | 5678     | BICE Digital Conservador        | Caja de inversiones Nº 00 | Digital   | 1             |

  @TestCase=284900
  @tagADO=Inversiones
  @tc:284900
  Scenario Outline: Rescate Monto Parcial FFMM enviar a cuenta PJ
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And ingreso a la opcion "Invertir y rescatar" del submenu "Fondos mutuos" del menu "BICE Inversiones"
    And visualizo pantalla invertir y rescatar fondos mutuos
    And selecciono fondo mutuo "<fondoMutuo>" para rescatar
    And selecciono tipo serie "<tipoSerie>" para rescatar
    And selecciono tipo rescate "<tipoRescate>" en rescata tu inversion
    And ingreso monto "<monto>" en rescata tu inversion
    And selecciono "<opcionEnviarRescate>" en Que quieres hacer con rescate
    And selecciono opcion "<opcionRecibirRescate>" en Donde recibir el rescate
    And presiono boton continuar en rescata tu inversion
    And ingreso "<password>" en autoriza el rescate
    And presiono boton continuar en rescata tu inversion
    Then valido ingreso de rescate en proceso
    Examples:
      | rut        | password | fondoMutuo           | tipoSerie | tipoRescate   | monto | opcionEnviarRescate             | opcionRecibirRescate |
      | 0035251812 | 5678     | BICE Acciones Europa | Liquidez  | Monto parcial | 1     | Enviar a cuenta o caja del BICE | Cuenta corriente     |

  @TestCase=NEW
  @tagADO=Inversiones
  Scenario Outline: Rescate Monto Parcial FFMM reinvertir en fondo PJ
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And ingreso a la opcion "Invertir y rescatar" del submenu "Fondos mutuos" del menu "BICE Inversiones"
    And visualizo pantalla invertir y rescatar fondos mutuos
    And selecciono fondo mutuo "<fondoMutuo>" para rescatar
    And selecciono tipo serie "<tipoSerie>" para rescatar
    And selecciono tipo rescate "<tipoRescate>" en rescata tu inversion
    And ingreso monto "<monto>" en rescata tu inversion
    And selecciono "<opcionEnviarRescate>" en Que quieres hacer con rescate
    And selecciono check mandato en Que quieres hacer con rescate
    And selecciono fondo "Fondo Mutuo BICE Tematico Global" en Donde recibir el rescate
    And selecciono serie "Serie  Clásica" en Donde recibir el rescate
    And presiono boton continuar en rescata tu inversion
    And ingreso "<password>" en autoriza el rescate
    And presiono boton continuar en rescata tu inversion
    Then valido ingreso de rescate en proceso
    Examples:
      | rut        | password | fondoMutuo           | tipoSerie | tipoRescate   | monto | opcionEnviarRescate          | opcionRecibirRescate       |
      | 0035251812 | 5678     | BICE Acciones Europa | Liquidez  | Monto parcial | 1     | Reinvertir en un fondo mutuo | Otro fondo                 |
      | 0035251812 | 5678     | BICE Acciones Europa | Liquidez  | Monto parcial | 1     | Reinvertir en un fondo mutuo | Fondos en los que invierto |

  @TestCase=284901
  @tagADO=Inversiones
  @tc:284901
  Scenario Outline: Rechazar Inversion en FFMM por Saldo Insuficiente
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And ingreso a la opcion "Invertir y rescatar" del submenu "Fondos mutuos" del menu "BICE Inversiones"
    And visualizo pantalla invertir y rescatar fondos mutuos
    And selecciono tab "<tab>" en invertir y rescatar fondos mutuos
    And selecciono primer fondo mutuo para invertir
    And selecciono tipo cuenta "<tipoCuenta>" en fondo mutuo a invertir
    And selecciono tipo serie "<tipoSerie>" en fondo mutuo a invertir
    And ingreso monto superior al total disponible
    Then valido mensaje "Monto supera el disponible en cuenta" en monto aporte fondo mutuo
    Examples:
      | rut        | password | tab                         | tipoCuenta                | tipoSerie |
      | 0035251812 | 5678     | Fondos en los que inviertes | Cuenta corriente          | Clásica   |
      | 0093364619 | 5678     | Otros fondos para invertir  | Caja de inversiones Nº 00 | Clásica   |

  @TestCase=284902
  @tagADO=Inversiones
  @tc:284902
  #Empresa debe tener boton invertir deshabilitado
  Scenario Outline: PJ - FFMM - Serie no permite aporte ni reinversion
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Invertir y rescatar" del submenu "Fondos mutuos" del menu "BICE Inversiones"
    And visualizo pantalla invertir y rescatar fondos mutuos
    Then visualizo boton invertir deshabilitado
    Examples:
      | rut       | password | empresa               |
      | 5089668-4 | 5678     | VAYAL INVERSIONES S A |

  @TestCase=284903
  @tagADO=Inversiones
  @tc:284903
  #Requiere revisión manual sobre restricciones en FISBAN para rut 0103154103
  Scenario Outline: Mostrar Mensaje de Restriccion de Monto para Aporte - Nuevo FFMM y FFMM en que ya invierte
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And ingreso a la opcion "Invertir y rescatar" del submenu "Fondos mutuos" del menu "BICE Inversiones"
    And visualizo pantalla invertir y rescatar fondos mutuos
    And selecciono tab "<tab>" en invertir y rescatar fondos mutuos
    And selecciono fondo mutuo "<fondoMutuo>" para "<btnInvertir>"
    And selecciono tipo cuenta "<tipoCuenta>" en fondo mutuo a invertir
    And selecciono tipo serie "<tipoSerie>" en fondo mutuo a invertir
    And ingreso monto a invertir "<montoInvertir>"
    And presiono boton continuar en fondo mutuo a invertir
    Then valido mensaje "El monto es mayor a tu límite de inversión autorizado." en monto aporte fondo mutuo
    Examples:
      | rut        | password | tab                         | fondoMutuo                                     | btnInvertir  | tipoCuenta       | tipoSerie   | montoInvertir |
      | 0103154103 | 5678     | Otros fondos para invertir  | Fondo Mutuo BICE Renta UF                      | invertir     | Cuenta corriente | Clásica     | 100001        |
      | 0103154103 | 5678     | Otros fondos para invertir  | Fondo Mutuo BICE Digital Estrategia Balanceada | invertir     | Cuenta corriente | Digital     | 100001        |
      | 0103154103 | 5678     | Fondos en los que inviertes | BICE Liquidez Pesos - Nuevo Qa                 | invertir más | Cuenta corriente | Largo Plazo | 100001        |

  @TestCase=284916
  @tagADO=Inversiones
  @tc:284916
  Scenario Outline: Invertir en FFMM - Saldo de Linea de Sobregiro
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And ingreso a la opcion "Invertir y rescatar" del submenu "Fondos mutuos" del menu "BICE Inversiones"
    And visualizo pantalla invertir y rescatar fondos mutuos
    And selecciono tab "<tab>" en invertir y rescatar fondos mutuos
    And selecciono primer fondo mutuo para invertir
    And selecciono tipo cuenta "<tipoCuenta>" en fondo mutuo a invertir
    And selecciono tipo serie "<tipoSerie>" en fondo mutuo a invertir
    And ingreso monto a invertir "<montoInvertir>"
    And presiono boton continuar en fondo mutuo a invertir
    And ingreso "<password>" en autoriza la inversion
    And presiono boton confirmar en fondo mutuo a invertir
    Then valido ingreso de inversion listo
    Examples:
      | tipo                 | rut        | password | tab                         | tipoCuenta                         | tipoSerie | montoInvertir |
      | FFMM que ya Invierte | 0047740622 | 5678     | Fondos en los que inviertes | Cuenta corriente Nº 200-27-00034-8 | Clásica   | 1             |
      | FFMM Nuevo           | 0080751338 | 5678     | Otros fondos para invertir  | Cuenta corriente                   | Clásica   | 1             |

  @TestCase=284917
  @tagADO=Inversiones
  @tc:284917
  Scenario Outline: Descargar Documentos PDF en Confirmacion de Inversion de FFMM
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And ingreso a la opcion "Invertir y rescatar" del submenu "Fondos mutuos" del menu "BICE Inversiones"
    And visualizo pantalla invertir y rescatar fondos mutuos
    And selecciono tab "<tab>" en invertir y rescatar fondos mutuos
    And selecciono primer fondo mutuo para invertir
    And selecciono tipo cuenta "<tipoCuenta>" en fondo mutuo a invertir
    And selecciono tipo serie "<tipoSerie>" en fondo mutuo a invertir
    And ingreso monto a invertir "<montoInvertir>"
    And presiono boton continuar en fondo mutuo a invertir
    Then presiono boton abrir en documento "Ficha del fondo" en resumen de la inversion
    Examples:
      | rut        | password | tab                        | tipoCuenta       | tipoSerie | montoInvertir |
      | 0080751338 | 5678     | Otros fondos para invertir | Cuenta corriente | Clásica   | 1             |

  @TestCase=284918
  @tagADO=Inversiones
  @tc:284918
  Scenario Outline: Invertir en Nuevo FFMM por tipo de serie
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And ingreso a la opcion "Invertir y rescatar" del submenu "Fondos mutuos" del menu "BICE Inversiones"
    And visualizo pantalla invertir y rescatar fondos mutuos
    And selecciono tab "Otros fondos para invertir" en invertir y rescatar fondos mutuos
    And selecciono fondo mutuo "<fondoMutuo>" para "invertir"
    And selecciono tipo cuenta "<tipoCuenta>" en fondo mutuo a invertir
    And selecciono tipo serie "<tipoSerie>" en fondo mutuo a invertir
    And ingreso monto a invertir "<montoInvertir>"
    And presiono boton continuar en fondo mutuo a invertir
    And ingreso "<password>" en autoriza la inversion
    And presiono boton confirmar en fondo mutuo a invertir
    Then valido ingreso de inversion listo
    Examples:
      | tipo                | rut        | password | fondoMutuo                                 | tipoCuenta       | tipoSerie     | montoInvertir |
      | Serie Largo Plazo   | 0080751338 | 5678     | Fondo Mutuo BICE Liquidez Pesos - Nuevo Qa | Cuenta corriente | Largo Plazo   | 1             |
      | Serie Liquidez      | 0080751338 | 5678     | Fondo Mutuo BICE Renta Global              | Cuenta corriente | Liquidez      | 1             |
      | Serie Inversionista | 0080751338 | 5678     | Fondo Mutuo BICE Liquidez Pesos - Nuevo Qa | Cuenta corriente | Inversionista | 50.000.000    |

  @TestCase=288950
  @tagADO=Inversiones
  @tc:288950
  #Se realiza validación de facultades en ms-faculties-investment/v1/faculties
  Scenario Outline: Fondos Mutuos - validar home por facultad de cliente
    Given validar apoderado "<rutApoderado>" de cliente empresa "<rutEmpresa>" con facultad "<facultad>" en ms faculties investment
    When ingreso al portal empresas
    And inicio sesion con rut "<rutApoderado>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Invertir y rescatar" del submenu "Fondos mutuos" del menu "BICE Inversiones"
    Then visualizo pantalla invertir y rescatar fondos mutuos
    Examples:
      | facultad           | rutApoderado | password | empresa                 | rutEmpresa |
      | Facultad 056 y 057 | 0050823490   | 5678     | INVERSIONES VARTAN SPA  | 0770489202 |
      | Solo Facultad 056  | 0120350153   | 5678     | GASCO GLP S A           | 0965687408 |
      | Solo Facultad 057  | 0060608814   | 5678     | FUNDACION JUAN PABLO II | 0714504002 |

  @TestCase=288951
  @tagADO=Inversiones
  @tc:288951
  Scenario Outline: Mensaje MLT - Validar acciones de mensaje al reinvertir en un fondo mutuo
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And ingreso a la opcion "Invertir y rescatar" del submenu "Fondos mutuos" del menu "BICE Inversiones"
    And visualizo pantalla invertir y rescatar fondos mutuos
    And selecciono fondo mutuo "<fondoMutuo>" para rescatar
    And selecciono tipo serie "<tipoSerie>" para rescatar
    And selecciono tipo rescate "Monto parcial" en rescata tu inversion
    And ingreso monto "1" en rescata tu inversion
    And valido despliegue de mensaje para aceptar reinversion sin MLT
    And valido que al cambiar a opcion sin reinversion mensaje se oculta
    And valido despliegue de mensaje para aceptar reinversion sin MLT
    And valido que al no marcar la casilla no permite continuar la operacion
    And selecciono check mandato en Que quieres hacer con rescate
    Then valido que al marcar la casilla permite continuar la operacion
    Examples:
      | rut        | password | fondoMutuo           | tipoSerie |
      | 0035251812 | 5678     | BICE Acciones Europa | Liquidez  |

  @TestCase=295572
  @tagADO=Inversiones
  @tc:295572
  Scenario Outline: Ingresar al home de fondos mutuos con cliente que no es apoderado y tampoco es operador
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And ingreso a la opcion "Invertir y rescatar" del submenu "Fondos mutuos" del menu "BICE Inversiones"
    Then valido mensaje aun no tienes habilitada la seccion de aporte y rescate de fondos mutuos
    Examples:
      | rut        | password |
      | 0103154103 | 5678     |

  @TestCase=295573
  @tagADO=Inversiones
  @tc:295573
  Scenario Outline: Ingresar al home de fondos mutuos de operador por facultad y contrato
    Given valido operador "<facultadOperador>" y "<idContrato>" de apoderado "<rutApoderado>" con empresa "<rutEmpresa>" en ms faculties investment
    And ingreso al portal empresas
    When inicio sesion con rut "<rutApoderado>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Invertir y rescatar" del submenu "Fondos mutuos" del menu "BICE Inversiones"
    Then visualizo pantalla invertir y rescatar fondos mutuos
    Examples:
      | facultadOperador | idContrato | rutApoderado | password | rutEmpresa | empresa                 |
      | 094              | 164        | 0063796573   | 5678     | 0967932604 | TUCUMAN INVERSIONES SPA |
      | 094              | 166        | 0072762487   | 5678     | 0782914405 | INVERSIONES MARDOS SA   |
      | 094              | 167        | 0072762487   | 5678     | 0782914405 | INVERSIONES MARDOS SA   |
      | 095              | 164        | 0063796573   | 5678     | 0967932604 | TUCUMAN INVERSIONES SPA |
      | 095              | 166        | 0072762487   | 5678     | 0782914405 | INVERSIONES MARDOS SA   |
      | 094              | 167        | 0072762487   | 5678     | 0782914405 | INVERSIONES MARDOS SA   |

  @TestCase=295574
  @tagADO=Inversiones
  @tc:295574
  Scenario Outline: Operador - Invertir en FFMM Nuevo
    Given valido operador "<facultadOperador>" y "<idContrato>" de apoderado "<rutApoderado>" con empresa "<rutEmpresa>" en ms faculties investment
    And ingreso al portal empresas
    When inicio sesion con rut "<rutApoderado>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Invertir y rescatar" del submenu "Fondos mutuos" del menu "BICE Inversiones"
    And visualizo pantalla invertir y rescatar fondos mutuos
    And selecciono tab "Otros fondos para invertir" en invertir y rescatar fondos mutuos
    And selecciono fondo mutuo "Fondo Mutuo BICE Estrategia Balanceada" para "invertir"
    And selecciono tipo cuenta "Cuenta corriente" en fondo mutuo a invertir
    And selecciono tipo serie "Clásica" en fondo mutuo a invertir
    And ingreso monto a invertir "1"
    And presiono boton continuar en fondo mutuo a invertir
    And ingreso "<password>" en autoriza la inversion
    And presiono boton confirmar en fondo mutuo a invertir
    Then valido ingreso de inversion listo
    Examples:
      | facultadOperador | idContrato | rutApoderado | password | rutEmpresa | empresa                 |
      | 094              | 167        | 0063796573   | 5678     | 0967932604 | TUCUMAN INVERSIONES SPA |

  @TestCase=295575
  @tagADO=Inversiones
  @tc:295575
  Scenario Outline: Operador - Rescatar en FFMM Monto Parcial
    Given valido operador "<facultadOperador>" y "<idContrato>" de apoderado "<rutApoderado>" con empresa "<rutEmpresa>" en ms faculties investment
    And ingreso al portal empresas
    When inicio sesion con rut "<rutApoderado>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Invertir y rescatar" del submenu "Fondos mutuos" del menu "BICE Inversiones"
    And visualizo pantalla invertir y rescatar fondos mutuos
    And selecciono fondo mutuo con monto a rescatar
    And selecciono tipo rescate "Monto parcial" en rescata tu inversion
    And ingreso monto "1" en rescata tu inversion
    And selecciono "Enviar a cuenta o caja del BICE" en Que quieres hacer con rescate
    And selecciono opcion "Cuenta corriente" en Donde recibir el rescate
    And presiono boton continuar en rescata tu inversion
    And ingreso "<password>" en autoriza el rescate
    And presiono boton continuar en rescata tu inversion
    Then valido ingreso de rescate en proceso
    Examples:
      | facultadOperador | idContrato | rutApoderado | password | rutEmpresa | empresa                 |
      | 094              | 164        | 0063796573   | 5678     | 0967932604 | TUCUMAN INVERSIONES SPA |

  @TestCase=295576
  @tagADO=Inversiones
  @tc:295576
  Scenario Outline: Apoderado - Invertir en FFMM Nuevo
    Given valido apoderado "<rutApoderado>" con facultad "<facultadApoderado>" en empresa "<rutEmpresa>" en ms faculties investment
    And ingreso al portal empresas
    When inicio sesion con rut "<rutApoderado>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Invertir y rescatar" del submenu "Fondos mutuos" del menu "BICE Inversiones"
    And visualizo pantalla invertir y rescatar fondos mutuos
    And selecciono tab "Otros fondos para invertir" en invertir y rescatar fondos mutuos
    And selecciono fondo mutuo "Fondo Mutuo BICE Estrategia Balanceada" para "invertir"
    And selecciono tipo cuenta "Cuenta corriente" en fondo mutuo a invertir
    And selecciono tipo serie "Clásica" en fondo mutuo a invertir
    And ingreso monto a invertir "1"
    And presiono boton continuar en fondo mutuo a invertir
    And ingreso "<password>" en autoriza la inversion
    And presiono boton confirmar en fondo mutuo a invertir
    Then valido ingreso de inversion listo
    Examples:
      | facultadApoderado | rutApoderado | password | rutEmpresa | empresa                            |
      | 057               | 0059262041   | 5678     | 078310380K | SILVA ABOGADOS & COMPAÑIA LIMITADA |

  @TestCase=295577
  @tagADO=Inversiones
  @tc:295577
  Scenario Outline: Apoderado - Rescatar en FFMM Monto Parcial
    Given valido apoderado "<rutApoderado>" con facultad "<facultadApoderado>" en empresa "<rutEmpresa>" en ms faculties investment
    And ingreso al portal empresas
    When inicio sesion con rut "<rutApoderado>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Invertir y rescatar" del submenu "Fondos mutuos" del menu "BICE Inversiones"
    And visualizo pantalla invertir y rescatar fondos mutuos
    And selecciono fondo mutuo con monto a rescatar
    And selecciono tipo rescate "Monto parcial" en rescata tu inversion
    And ingreso monto "1" en rescata tu inversion
    And selecciono "Enviar a cuenta o caja del BICE" en Que quieres hacer con rescate
    And selecciono opcion "Cuenta corriente" en Donde recibir el rescate
    And presiono boton continuar en rescata tu inversion
    And ingreso "<password>" en autoriza el rescate
    And presiono boton continuar en rescata tu inversion
    Then valido ingreso de rescate en proceso
    Examples:
      | facultadApoderado | rutApoderado | password | rutEmpresa | empresa                            |
      | 056               | 0059262041   | 5678     | 078310380K | SILVA ABOGADOS & COMPAÑIA LIMITADA |

  @TestCase=325861
  @tagADO=Inversiones
  @tc:325861
  Scenario Outline: PJ- Parrilla FFMM Apoderado con Aporte Rescate sin FFMM - Portal Express
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    And ingreso a la opcion "Invertir y rescatar" del submenu "Fondos mutuos" del menu "BICE Inversiones"
    And visualizo pantalla invertir y rescatar fondos mutuos
    And selecciono tab "<tab>" en invertir y rescatar fondos mutuos
    When valido que botones "Invertir" esten habilitados en tab "<tab>"
    Then valido que tab "Fondos en los que invierto" no se encuentre presente
    Examples:
      | rut        | password | tab                        |
      | 006379404k | 5678     | Otros fondos para invertir |

  @TestCase=325862
  @tagADO=Inversiones
  @tc:325862
  Scenario Outline: PJ - Parrilla FFMM - Portal express
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    And ingreso a la opcion "Invertir y rescatar" del submenu "Fondos mutuos" del menu "BICE Inversiones"
    And visualizo pantalla invertir y rescatar fondos mutuos
    And selecciono tab "<tab2>" en invertir y rescatar fondos mutuos
    And valido que botones "Rescatar" esten habilitados en tab "<tab2>"
    And valido que botones "Invertir más" esten habilitados en tab "<tab2>"
    And presiono el chevron del "primer" fondo para desplegar su detalle
    And valido que se despliegue el detalle del fondo mutuo con botones para "Rescatar" e "Invertir más"
    And cierro el detalle del fondo mutuo
    And selecciono tab "<tab1>" en invertir y rescatar fondos mutuos
    And valido botones "Invetir" habilidos en tab "<tab1>"
    And presiono el chevron del "primer" fondo para desplegar su detalle
    And valido que se despliegue el detalle del fondo mutuo con boton para "Invertir"
    And cierro el detalle del fondo mutuo
    When presiono filtro "Nivel de riesgo" selecciono opcion "Riesgo alto" y luego presiono boton Aplicar filtros
    And selecciono tab "<tab2>" en invertir y rescatar fondos mutuos
    And selecciono tab "<tab1>" en invertir y rescatar fondos mutuos
    Then visualizo filtros limpios en "<tab1>"
    Examples:
      | rut        | password | tab1                       | tab2                        |
      | 0060608814 | 5678     | Otros fondos para invertir | Fondos en los que inviertes |

  @TestCase=325863
  @tagADO=Inversiones
  @tc:325863
  Scenario Outline: Copiar Datos de Transferencia en Inversion de FFMM
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    And ingreso a la opcion "Invertir y rescatar" del submenu "Fondos mutuos" del menu "BICE Inversiones"
    And visualizo pantalla invertir y rescatar fondos mutuos
    And selecciono tab "<tab>" en invertir y rescatar fondos mutuos
    And selecciono primer fondo mutuo para invertir
    When selecciono tipo cuenta "<tipoCuenta>" en fondo mutuo a invertir
    Then presiono "Copiar datos" y valido texto "¡Listo! Copiaste los datos."
    Examples:
      | rut        | password | tab                        | tipoCuenta                |
      | 006379404k | 5678     | Otros fondos para invertir | Caja de inversiones Nº 00 |

  @TestCase=325864
  @tagADO=Inversiones
  @tc:325864
  Scenario Outline: CA16 – Comprobante de exito
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    And ingreso a la opcion "Invertir y rescatar" del submenu "Fondos mutuos" del menu "BICE Inversiones"
    And visualizo pantalla invertir y rescatar fondos mutuos
    And selecciono tab "<tab>" en invertir y rescatar fondos mutuos
    And selecciono fondo mutuo "<fondoMutuo>" para rescatar
    And selecciono tipo rescate "<tipoRescate>" en rescata tu inversion
    And ingreso monto "<monto>" en rescata tu inversion
    And selecciono "Enviar a cuenta o caja del BICE" en Que quieres hacer con rescate
    And selecciono opcion "<opcionRecibirRescate>" en Donde recibir el rescate
    And presiono boton continuar en rescata tu inversion
    And ingreso "<claveCorrecta>" en autoriza el rescate
    When presiono boton continuar en rescata tu inversion
    Then valido textos y valores en paso "Estamos procesando el rescate" luego de presionar boton continuar
    And valido informacion "<monto>" "<fondoMutuo>" "<opcionRecibirRescate>" del rescate en paso "Estamos procesando el rescate"
    Examples:
      | rut      | password | tab                         | fondoMutuo                 | tipoRescate   | monto | opcionRecibirRescate | claveCorrecta |
      | 93364619 | 5678     | Fondos en los que inviertes | BICE Acciones Norteamerica | Monto parcial | 100   | Cuenta corriente     | 5678          |

  @TestCase=325865
  @tagADO=Inversiones
  @tc:325865
  Scenario Outline: CA13 – Validar clave correcta
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    And ingreso a la opcion "Invertir y rescatar" del submenu "Fondos mutuos" del menu "BICE Inversiones"
    And visualizo pantalla invertir y rescatar fondos mutuos
    And selecciono tab "<tab>" en invertir y rescatar fondos mutuos
    And selecciono fondo mutuo "<fondoMutuo>" para rescatar
    And selecciono tipo rescate "<tipoRescate>" en rescata tu inversion
    And ingreso monto "<monto>" en rescata tu inversion
    And selecciono "<opcionEnviarRescate>" en Que quieres hacer con rescate
    And selecciono opcion "<opcionRecibirRescate>" en Donde recibir el rescate
    And presiono boton continuar en rescata tu inversion
    And ingreso "<claveCorrecta>" en autoriza el rescate
    When presiono boton continuar en rescata tu inversion
    Then valido textos y valores en paso "Estamos procesando el rescate" luego de presionar boton continuar
    Examples:
      | rut      | password | tab                         | fondoMutuo                 | tipoRescate   | monto | opcionEnviarRescate             | opcionRecibirRescate | claveCorrecta |
      | 93364619 | 5678     | Fondos en los que inviertes | BICE Acciones Norteamerica | Monto parcial | 100   | Enviar a cuenta o caja del BICE | Cuenta corriente     | 5678          |

  @TestCase=325866
  @tagADO=Inversiones
  @tc:325866
  Scenario Outline: CA13 – Validar clave incorrecta
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    And ingreso a la opcion "Invertir y rescatar" del submenu "Fondos mutuos" del menu "BICE Inversiones"
    And visualizo pantalla invertir y rescatar fondos mutuos
    And selecciono tab "<tab>" en invertir y rescatar fondos mutuos
    And selecciono fondo mutuo "<fondoMutuo>" para rescatar
    And selecciono tipo rescate "<tipoRescate>" en rescata tu inversion
    And ingreso monto "<monto>" en rescata tu inversion
    And selecciono "<opcionEnviarRescate>" en Que quieres hacer con rescate
    And selecciono opcion "<opcionRecibirRescate>" en Donde recibir el rescate
    And presiono boton continuar en rescata tu inversion
    And ingreso "<claveIncorrecta>" en autoriza el rescate
    When presiono boton continuar en rescata tu inversion
    Then visualizo mensaje "La clave es incorrecta, por favor revísala." al ingresar clave incorrecta
    And visualizo boton Continuar deshabilitado
    Examples:
      | rut        | password | tab                         | fondoMutuo                     | tipoRescate   | monto | opcionEnviarRescate             | opcionRecibirRescate | claveIncorrecta |
      | 0060608814 | 5678     | Fondos en los que inviertes | BICE Liquidez Pesos - Nuevo Qa | Monto parcial | 100   | Enviar a cuenta o caja del BICE | Cuenta corriente     | 5432            |

  @TestCase=325867
  @tagADO=Inversiones
  @tc:325867
  Scenario Outline: CA12 – Validar informacion en el Paso 2
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    And ingreso a la opcion "Invertir y rescatar" del submenu "Fondos mutuos" del menu "BICE Inversiones"
    And visualizo pantalla invertir y rescatar fondos mutuos
    And selecciono tab "<tab>" en invertir y rescatar fondos mutuos
    And selecciono fondo mutuo "<fondoMutuo>" para rescatar
    And selecciono tipo rescate "<tipoRescate>" en rescata tu inversion
    And ingreso monto "<monto>" en rescata tu inversion
    And selecciono "<opcionEnviarRescate>" en Que quieres hacer con rescate
    And selecciono opcion "<opcionRecibirRescate>" en Donde recibir el rescate
    And presiono boton continuar en rescata tu inversion
    And valido informacion "<monto>" "<fondoMutuo>" "<opcionRecibirRescate>" del rescate en paso "Revisa cómo será el rescate"
    Examples:
      | rut        | password | tab                         | fondoMutuo                     | tipoRescate   | monto | opcionEnviarRescate             | opcionRecibirRescate |
      | 0060608814 | 5678     | Fondos en los que inviertes | BICE Liquidez Pesos - Nuevo Qa | Monto parcial | 100   | Enviar a cuenta o caja del BICE | Cuenta corriente     |

  @TestCase=325868
  @tagADO=Inversiones
  @tc:325868
  Scenario Outline: CA11 – Serie unica
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    And ingreso a la opcion "Invertir y rescatar" del submenu "Fondos mutuos" del menu "BICE Inversiones"
    And visualizo pantalla invertir y rescatar fondos mutuos
    And selecciono tab "<tab>" en invertir y rescatar fondos mutuos
    And selecciono fondo mutuo "<fondoMutuo>" para rescatar
    And selecciono tipo rescate "<tipoRescate>" en rescata tu inversion
    And ingreso monto "1" en rescata tu inversion
    And selecciono "<opcionEnviarRescate>" en Que quieres hacer con rescate
    And selecciono check mandato en Que quieres hacer con rescate
    And selecciono primer fondo en Donde recibir el rescate
    Then visualizo nombre de serie unico en formato texto sin dropdown con opciones
    Examples:
      | rut        | password | tab                         | fondoMutuo                     | tipoRescate | opcionEnviarRescate          |
      | 0060608814 | 5678     | Fondos en los que inviertes | BICE Liquidez Pesos - Nuevo Qa | Monto total | Reinvertir en un fondo mutuo |

  @TestCase=325869
  @tagADO=Inversiones
  @tc:325869
  Scenario Outline: CA9 – Seleccionar reinversion en FFMM
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    And ingreso a la opcion "Invertir y rescatar" del submenu "Fondos mutuos" del menu "BICE Inversiones"
    And visualizo pantalla invertir y rescatar fondos mutuos
    And selecciono tab "<tab>" en invertir y rescatar fondos mutuos
    And selecciono fondo mutuo "<fondoMutuo>" para rescatar
    And selecciono tipo rescate "<tipoRescate>" en rescata tu inversion
    And ingreso monto "<monto>" en rescata tu inversion
    And selecciono "<opcionEnviarRescate>" en Que quieres hacer con rescate
    And selecciono check mandato en Que quieres hacer con rescate
    And selecciono primer fondo en Donde recibir el rescate
    And selecciono "<opcionEnviarRescate2>" en Que quieres hacer con rescate
    And selecciono opcion "<opcionRecibirRescate2>" en Donde recibir el rescate
    And selecciono "<opcionEnviarRescate>" en Que quieres hacer con rescate
    And selecciono check mandato en Que quieres hacer con rescate
    And selecciono primer fondo en Donde recibir el rescate
    Examples:
      | rut        | password | tab                         | fondoMutuo                     | tipoRescate   | monto | opcionEnviarRescate          | opcionEnviarRescate2            | opcionRecibirRescate2 |
      | 0060608814 | 5678     | Fondos en los que inviertes | BICE Liquidez Pesos - Nuevo Qa | Monto parcial | 100   | Reinvertir en un fondo mutuo | Enviar a cuenta o caja del BICE | Cuenta corriente      |

  @TestCase=325870
  @tagADO=Inversiones
  @tc:325870
  Scenario Outline: CA8 – Navegar a confirmacion
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    And ingreso a la opcion "Invertir y rescatar" del submenu "Fondos mutuos" del menu "BICE Inversiones"
    And visualizo pantalla invertir y rescatar fondos mutuos
    And selecciono tab "<tab>" en invertir y rescatar fondos mutuos
    And selecciono fondo mutuo "<fondoMutuo>" para rescatar
    And selecciono tipo rescate "<tipoRescate>" en rescata tu inversion
    And ingreso monto "<monto>" en rescata tu inversion
    And selecciono "<opcionEnviarRescate>" en Que quieres hacer con rescate
    And selecciono opcion "<opcionRecibirRescate>" en Donde recibir el rescate
    And presiono boton continuar en rescata tu inversion
    And valido informacion "<monto>" "<fondoMutuo>" "<opcionRecibirRescate>" del rescate en paso "Revisa cómo será el rescate"
    Examples:
      | rut        | password | tab                         | fondoMutuo                     | tipoRescate   | monto | opcionEnviarRescate             | opcionRecibirRescate |
      | 0060608814 | 5678     | Fondos en los que inviertes | BICE Liquidez Pesos - Nuevo Qa | Monto parcial | 200   | Enviar a cuenta o caja del BICE | Cuenta corriente     |

  @TestCase=325871
  @tagADO=Inversiones
  @tc:325871
  Scenario Outline: CA3 – Rescate parcial desde Configuracion hasta Comprobante
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    And ingreso a la opcion "Invertir y rescatar" del submenu "Fondos mutuos" del menu "BICE Inversiones"
    And visualizo pantalla invertir y rescatar fondos mutuos
    And selecciono tab "<tab>" en invertir y rescatar fondos mutuos
    And valido que botones "Rescatar" esten habilitados en tab "<tab>"
    And valido que botones "Invertir más" esten habilitados en tab "<tab>"
    And presiono el chevron del "primer" fondo para desplegar su detalle
    And valido que se despliegue el detalle del fondo mutuo con botones para "Rescatar" e "Invertir más"
    And presiono boton "Rescatar" en el detalle del fondo mutuo
    And selecciono tipo rescate "<tipoRescate>" en rescata tu inversion
    And ingreso monto "<monto>" en rescata tu inversion
    And selecciono "<opcionEnviarRescate>" en Que quieres hacer con rescate
    And selecciono check mandato en Que quieres hacer con rescate
    And selecciono fondo "<opcionRecibirRescate>" en Donde recibir el rescate
    And presiono boton continuar en rescata tu inversion
    And ingreso "<claveCorrecta>" en autoriza el rescate
    When presiono boton continuar en rescata tu inversion
    Then valido textos y valores en paso "Estamos procesando el rescate" luego de presionar boton continuar
    And valido informacion "<monto>" "<fondoMutuo>" "<opcionRecibirRescate>" del rescate en paso "Estamos procesando el rescate"
    And presiono boton "Ir a fondos mutuos" en paso "Estamos procesando el rescate"
    And visualizo pantalla invertir y rescatar fondos mutuos
    Examples:
      | rut      | password | tab                         | fondoMutuo                 | tipoRescate   | monto | opcionEnviarRescate          | opcionRecibirRescate                    | claveCorrecta |
      | 93364619 | 5678     | Fondos en los que inviertes | BICE Acciones Norteamerica | Monto parcial | 100   | Reinvertir en un fondo mutuo | Fondo Mutuo BICE Digital Liquidez Pesos | 5678          |

  @TestCase=325872
  @tagADO=Inversiones
  @tc:325872
  Scenario Outline: PJ - FFMM Descarga ficha FFMM Fondo en los que invierto
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    And ingreso a la opcion "Invertir y rescatar" del submenu "Fondos mutuos" del menu "BICE Inversiones"
    And visualizo pantalla invertir y rescatar fondos mutuos
    And selecciono tab "<tab>" en invertir y rescatar fondos mutuos
    And presiono el chevron del "primer" fondo para desplegar su detalle
    And valido que se despliegue el detalle del fondo mutuo con botones para "Rescatar" e "Invertir más"
    When visualizo boton "Descargar ficha del fondo" en detalle del fondo mutuo
    Then presiono boton "Descargar ficha del fondo" y valido que se abre el PDF y nombre de pestaña coincida con el titulo del fondo mutuo seleccionado
    And cambio de pestaña para volver al detalle del fondo mutuo
    And valido que se despliegue el detalle del fondo mutuo con botones para "Rescatar" e "Invertir más"
    Examples:
      | rut        | password | tab                         |
      | 0060608814 | 5678     | Fondos en los que inviertes |

  @TestCase=325873
  @tagADO=Inversiones
  @tc:325873
  Scenario Outline: PJ - FFMM Descarga ficha FFMM Otros fondos para invertir
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    And ingreso a la opcion "Invertir y rescatar" del submenu "Fondos mutuos" del menu "BICE Inversiones"
    And visualizo pantalla invertir y rescatar fondos mutuos
    And selecciono tab "<tab>" en invertir y rescatar fondos mutuos
    And presiono el chevron del "primer" fondo para desplegar su detalle
    And valido que se despliegue el detalle del fondo mutuo con boton para "Invertir"
    When visualizo boton "Descargar ficha del fondo" en detalle del fondo mutuo
    Then presiono boton "Descargar ficha del fondo" y valido que se abre el PDF y nombre de pestaña coincida con el titulo del fondo mutuo seleccionado
    And cambio de pestaña para volver al detalle del fondo mutuo
    And valido que se despliegue el detalle del fondo mutuo con boton para "Invertir"
    Examples:
      | rut        | password | tab                        |
      | 0060608814 | 5678     | Otros fondos para invertir |

  @TestCase=325874
  @tagADO=Inversiones
  @tc:325874
  Scenario Outline: PJ - FFMM Descarga ficha FFMM Drawer configuracion - Portal Express
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    And ingreso a la opcion "Invertir y rescatar" del submenu "Fondos mutuos" del menu "BICE Inversiones"
    And visualizo pantalla invertir y rescatar fondos mutuos
    And selecciono tab "<tab>" en invertir y rescatar fondos mutuos
    And valido que botones "Rescatar" esten habilitados en tab "<tab>"
    And valido que botones "Invertir más" esten habilitados en tab "<tab>"
    And selecciono fondo mutuo "<fondoMutuo>" para rescatar
    And selecciono tipo rescate "<tipoRescate>" en rescata tu inversion
    And ingreso monto "<monto>" en rescata tu inversion
    And selecciono "<opcionEnviarRescate>" en Que quieres hacer con rescate
    And selecciono check mandato en Que quieres hacer con rescate
    And selecciono fondo "<opcionRecibirRescate>" en Donde recibir el rescate
    And presiono el boton "Revisar detalle del fondo"
    And valido despliegue de detalle fondo mutuo desde boton "Revisar detalle del fondo" en "Rescate de inversión"
    When visualizo boton "Descargar ficha del fondo" en detalle del fondo mutuo
    Then presiono boton "Descargar ficha del fondo" y valido que se abre el PDF y nombre de pestaña coincida con el titulo del fondo mutuo seleccionado
    And cambio de pestaña para volver al detalle del fondo mutuo
    And cierro el detalle del fondo mutuo
    And selecciono "<opcionEnviarRescate>" en Que quieres hacer con rescate
    And selecciono check mandato en Que quieres hacer con rescate
    And selecciono fondo "<opcionRecibirRescate2>" en Donde recibir el rescate
    And presiono el boton "Revisar detalle del fondo"
    And valido despliegue de detalle fondo mutuo desde boton "Revisar detalle del fondo" en "Rescate de inversión"
    When visualizo boton "Descargar ficha del fondo" en detalle del fondo mutuo
    Then presiono boton "Descargar ficha del fondo" y valido que se abre el PDF y nombre de pestaña coincida con el titulo del fondo mutuo seleccionado
    And cambio de pestaña para volver al detalle del fondo mutuo
    Examples:
      | rut        | password | tab                         | fondoMutuo                     | tipoRescate   | monto | opcionEnviarRescate          | opcionRecibirRescate       | opcionRecibirRescate2 |
      | 0060608814 | 5678     | Fondos en los que inviertes | BICE Liquidez Pesos - Nuevo Qa | Monto parcial | 100   | Reinvertir en un fondo mutuo | Fondos en los que invierto | Otro fondo            |

  @TestCase=325875
  @tagADO=Inversiones
  @tc:325875
  Scenario Outline: Rechazar Inversion a FFMM por Clave Erronea
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    And ingreso a la opcion "Invertir y rescatar" del submenu "Fondos mutuos" del menu "BICE Inversiones"
    And visualizo pantalla invertir y rescatar fondos mutuos
    And selecciono tab "<tab>" en invertir y rescatar fondos mutuos
    And selecciono fondo mutuo "<fondoMutuo>" para "invertir"
    And selecciono tipo cuenta "<tipoCuenta>" en fondo mutuo a invertir
    And selecciono tipo serie "<tipoSerie>" en fondo mutuo a invertir
    And ingreso monto a invertir "<montoInvertir>"
    And presiono boton continuar en fondo mutuo a invertir
    And ingreso "<passwordErronea>" en autoriza la inversion
    And presiono boton confirmar en fondo mutuo a invertir
    Then visualizo mensaje "La clave es incorrecta, por favor revísala." al ingresar clave incorrecta
    Examples:
      | rut        | password | tab                        | fondoMutuo                 | tipoCuenta       | tipoSerie | montoInvertir | passwordErronea |
      | 0060608814 | 5678     | Otros fondos para invertir | Fondo Mutuo BICE Tesoreria | Cuenta corriente | Clásica   | 200000000     | 2345            |

  @TestCase=325876
  @tagADO=Inversiones
  @tc:325876
  Scenario Outline: CA11.2 – Bloqueo de series restringidas
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    And ingreso a la opcion "Invertir y rescatar" del submenu "Fondos mutuos" del menu "BICE Inversiones"
    And visualizo pantalla invertir y rescatar fondos mutuos
    And selecciono tab "<tab>" en invertir y rescatar fondos mutuos
    And selecciono fondo mutuo "<fondoMutuo>" para rescatar
    And selecciono tipo rescate "<tipoRescate>" en rescata tu inversion
    And ingreso monto "<monto>" en rescata tu inversion
    And selecciono "<opcionEnviarRescate>" en Que quieres hacer con rescate
    And selecciono check mandato en Que quieres hacer con rescate
    And selecciono fondo "<opcionRecibirRescate>" en Donde recibir el rescate
    When presiono boton continuar en rescata tu inversion
    Then valido mensaje "Esta serie no está disponible para recibir aportes. Si quieres seguir invirtiendo en este fondo, elige otra serie."
    Examples:
      | rut        | password | tab                         | fondoMutuo                     | tipoRescate   | monto | opcionEnviarRescate          | opcionRecibirRescate       |
      | 0060608814 | 5678     | Fondos en los que inviertes | BICE Liquidez Pesos - Nuevo Qa | Monto parcial | 200   | Reinvertir en un fondo mutuo | Fondos en los que invierto |

  @TestCase=325877
  @tagADO=Inversiones
  @tc:325877
  Scenario Outline: Validar Rescate de Tipo Monto- Parcial con Comision (Reinvertir en un Fondo Mutuo ya invertido)
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    And ingreso a la opcion "Invertir y rescatar" del submenu "Fondos mutuos" del menu "BICE Inversiones"
    And visualizo pantalla invertir y rescatar fondos mutuos
    And selecciono tab "<tab>" en invertir y rescatar fondos mutuos
    And valido que botones "Rescatar" esten habilitados en tab "<tab>"
    And valido que botones "Invertir más" esten habilitados en tab "<tab>"
    And selecciono fondo mutuo "<fondoMutuo>" para rescatar
    And selecciono tipo rescate "<tipoRescate>" en rescata tu inversion
    And ingreso monto "<monto>" en rescata tu inversion
    And selecciono "<opcionEnviarRescate>" en Que quieres hacer con rescate
    And selecciono check mandato en Que quieres hacer con rescate
    And selecciono fondo "<opcionRecibirRescate>" en Donde recibir el rescate
    And presiono boton continuar en rescata tu inversion
    And ingreso "<claveCorrecta>" en autoriza el rescate
    When presiono boton continuar en rescata tu inversion
    Then valido textos y valores en paso "Estamos procesando el rescate" luego de presionar boton continuar
    And valido informacion "<monto>" "<fondoMutuo>" "<opcionRecibirRescate>" del rescate en paso "Estamos procesando el rescate"
    And presiono boton "Ir a fondos mutuos" en paso "Estamos procesando el rescate"
    And visualizo pantalla invertir y rescatar fondos mutuos
    Examples:
      | rut      | password | tab                         | fondoMutuo                 | tipoRescate   | monto | opcionEnviarRescate          | opcionRecibirRescate                    | claveCorrecta |
      | 93364619 | 5678     | Fondos en los que inviertes | BICE Acciones Norteamerica | Monto parcial | 100   | Reinvertir en un fondo mutuo | Fondo Mutuo BICE Digital Liquidez Pesos | 5678          |

  @TestCase=325878
  @tagADO=Inversiones
  @tc:325878
  Scenario Outline: Validar que no se pueda invertir en series no permitidas
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    And ingreso a la opcion "Invertir y rescatar" del submenu "Fondos mutuos" del menu "BICE Inversiones"
    And visualizo pantalla invertir y rescatar fondos mutuos
    And selecciono tab "<tab>" en invertir y rescatar fondos mutuos
    And selecciono fondo mutuo "<fondoMutuo>" para rescatar
    And selecciono tipo rescate "<tipoRescate>" en rescata tu inversion
    And ingreso monto "<monto>" en rescata tu inversion
    And selecciono "<opcionEnviarRescate>" en Que quieres hacer con rescate
    And selecciono check mandato en Que quieres hacer con rescate
    And selecciono fondo "<opcionRecibirRescate>" en Donde recibir el rescate
    When presiono boton continuar en rescata tu inversion
    Then valido mensaje "Esta serie no está disponible para recibir aportes. Si quieres seguir invirtiendo en este fondo, elige otra serie."
    Examples:
      | rut        | password | tab                         | fondoMutuo                     | tipoRescate   | monto | opcionEnviarRescate          | opcionRecibirRescate       |
      | 0060608814 | 5678     | Fondos en los que inviertes | BICE Liquidez Pesos - Nuevo Qa | Monto parcial | 200   | Reinvertir en un fondo mutuo | Fondos en los que invierto |

  @TestCase=325879
  @tagADO=Inversiones
  @tc:325879
  Scenario Outline: Mostrar Mensaje de excede el monto disponible para aportar
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    And ingreso a la opcion "Invertir y rescatar" del submenu "Fondos mutuos" del menu "BICE Inversiones"
    And visualizo pantalla invertir y rescatar fondos mutuos
    And selecciono tab "<tab>" en invertir y rescatar fondos mutuos
    And selecciono fondo mutuo "<fondoMutuo>" para "invertir"
    And selecciono tipo cuenta "<tipoCuenta>" en fondo mutuo a invertir
    And selecciono tipo serie "<tipoSerie>" en fondo mutuo a invertir
    When ingreso monto a invertir "<montoInvertir>"
    Then valido mensaje "Monto supera el disponible en cuenta" en invertir
    And visualizo boton Continuar deshabilitado
    Examples:
      | rut        | password | tab                        | fondoMutuo                 | tipoCuenta       | tipoSerie | montoInvertir |
      | 0060608814 | 5678     | Otros fondos para invertir | Fondo Mutuo BICE Tesoreria | Cuenta corriente | Clásica   | 6000000000    |
