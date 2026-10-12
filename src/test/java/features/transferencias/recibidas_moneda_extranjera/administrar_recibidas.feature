@web_empresas @transferencias @moneda_extranjera
@plan:248381
@suite:266669
Feature: Transferencias recibidas moneda extranjera

  #Precondición: rut con transferencias recibidas
  @TestCase=NEW
  @TagADO=transferencias
  Scenario Outline: Validar registro transferencia recibida
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Administrar recibidas" del submenu "Recibidas en moneda extranjera" del menu "Transferencias"
    And valido pantalla administrar transferencias recibidas
    And selecciono pestana "<pestana>" en administrar transferencias recibidas
    Then valido tranferencias en administrar transferencias recibidas

    Examples:
      | rut        | password | empresa                                 | pestana                                |
      | 0066342271 | Bice2026 | Kuality Representaciones Y Turismo Ltda | Transferencias pendientes de registro  |
      | 0066342271 | Bice2026 | Kuality Representaciones Y Turismo Ltda | Transferencias registradas para firmar |