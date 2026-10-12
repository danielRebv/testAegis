@portal_empresas @transferencias @en_moneda-extranjera_a_cuentas_BICE @liberar
@plan:248381
@suite:266618
Feature: Transferencias - En moneda extranjera a cuentas BICE - Liberar

  #No se logra acceder usuario 006788213K bloqueado
  #Se cierra sesion de forma automatica con el rut 0069663974
  @TestCase=307121
  @TagADO=transferencias
  @tc:307121
  Scenario Outline: En moneda extranjera a cuentas BICE - Validar transferencias a liberar
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Liberar" del submenu "En moneda extranjera a cuentas BICE" del menu "Transferencias"
    Then valido que con el "<rol>" visualizo el numero de operaciones que contiene el tab liberar
    And visualizo la informacion asociada a las operaciones a liberar
    And valido que el boton Liberar esta habilitado
    Examples:
      | rut        | password | empresa                                | rol       |
      | 006788213K | 5678     | Larrain Vial Sa Corredores De Bolsa De | Apoderado |
      | 0069663974 | 5678     | Larrain Vial Sa Corredores De Bolsa De | Delegado  |

  @TestCase=307122
  @TagADO=transferencias
  @tc:307122
  Scenario Outline: En moneda extranjera a cuentas BICE - Ingresar a pestana liberar sin operaciones a liberar
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Liberar" del submenu "En moneda extranjera a cuentas BICE" del menu "Transferencias"
    Then valido que puedo ingresar a la pestana aunque no tenga operaciones a liberar
    Examples:
      | rut        | password | empresa                |
      | 0059262041 | 5678     | Inversiones J P S Ltda |
