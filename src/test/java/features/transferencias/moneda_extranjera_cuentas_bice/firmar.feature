@portal_empresas @transferencias @en_moneda-extranjera_a_cuentas_BICE @firmar
@plan:248381
@suite:266619
Feature: Transferencias - En moneda extranjera a cuentas BICE - Firmar

  @TestCase=307119
  @TagADO=transferencias
  @tc:307119
  Scenario Outline: En moneda extranjera a cuentas BICE - Navegar en pestana Firmar
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Firmar" del submenu "En moneda extranjera a cuentas BICE" del menu "Transferencias"
    Then valido la informacion asociada a las operaciones a firmar
    Examples:
      | rut        | password | empresa                            |
      | 0059262041 | 5678     | Silva Abogados & Compañia Limitada |

  #Falta validar con mock bicepass
  @TestCase=307120
  @TagADO=transferencias
  @tc:307120
  Scenario Outline: En moneda extranjera a cuentas BICE - Validar mensaje de error generico al firmar una operacion ya firmada
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Firmar" del submenu "En moneda extranjera a cuentas BICE" del menu "Transferencias"
    And ingreso al portal "https://bankingqa.bice.cl/portalx" en una nueva pestana
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Firmar" del submenu "En moneda extranjera a cuentas BICE" del menu "Transferencias"
    And firmo el primer registro en moneda extranjera a cuentas bice
    And firmo el primer registro de la pestana inicial en moneda extranjera a cuentas bice
    Then valido que aparece mensaje "No pudimos firmar la transferencia en moneda extranjera a cuentas BICE"
    Examples:
      | rut        | password | empresa                            |
      | 0059262041 | 5678     | Silva Abogados & Compañia Limitada |

  #No se logra acceder usuario 6788213K bloqueado, pasos pendientes de completar por BICEPASS
  @TestCase=309882
  @TagADO=transferencias
  @tc:309882
  Scenario Outline: Intentar firmar una operación ya firmada por el mismo apoderado - bcie-bice
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Firmar" del submenu "En moneda extranjera a cuentas BICE" del menu "Transferencias"
    And firmo el primer registro en moneda extranjera a cuentas bice
    And presiono boton firmar transferencia moneda extranjera a cuentas BICE
    #And apruebo la transferencia con "Bicepass"
    And seleccionar con mismo apoderado "Firmas Pendientes"
    And presiono el boton "firmar" en moneda extranjera a cuentas BICE
    Then valido error generico por firma del mismo apoderado
    Examples:
      | rut      | password | empresa                             |
      | 6788213K | 5678     | LARRAIN VIAL S A CORREDORA DE BOLSA |
