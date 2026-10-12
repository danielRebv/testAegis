@empresas_express @transferencias
@plan:248381
@suite:266682
Feature: Aprobar transferencia a monedas extranjeras

  @TestCase=312105
  @tagADO=transferencias
  @tc:312105
  Scenario Outline: Registrar operacion con un nuevo beneficiario
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Registrar" del submenu "En moneda extranjera" del menu "Transferencias"
    And valido pantalla registrar transferencia en moneda extranjera
    And selecciono transferir a "<tranferir>" en registrar transferencia en moneda extranjera
    And ingreso razon social o nombre "<nombreRazonSocial>" en registrar transferencia en moneda extranjera
    And ingreso direccion "Lemun 4581" en registrar transferencia en moneda extranjera
    And selecciono pais "Mexico" en registrar transferencia en moneda extranjera
    And selecciono agregar un banco intermediario "No" en registrar transferencia en moneda extranjera
    And selecciono codigo bancario "SWIFT" en registrar transferencia en moneda extranjera
    And ingreso codigo swift "CITIGB2L" en registrar transferencia en moneda extranjera
    And ingreso numero de cuenta o IBAN "3617025" en registrar transferencia en moneda extranjera
    And presiono boton "Continuar" en registrar transferencia en moneda extranjera
    And selecciono el tipo de moneda "Dolar USA - USD" en registrar transferencia en moneda extranjera
    And ingreso monto a transferir "1000" en registrar transferencia en moneda extranjera
    And selecciono el concepto "20002 - Servicios de Informática" en registrar transferencia en moneda extranjera
    And ingreso referencia interna "QA Automatizacion" en registrar transferencia en moneda extranjera
    And ingreso el detalle del pago "Pruebas QA" en registrar transferencia en moneda extranjera
    And selecciono primera cuenta de cargo en registrar transferencia en moneda extranjera
    And selecciono primera cuenta de gasto y comisiones en registrar transferencia en moneda extranjera
    And selecciono gasto corresponsal "Beneficiario (BEN)" en registrar transferencia en moneda extranjera
    And presiono boton "Continuar" en registrar transferencia en moneda extranjera
    And presiono boton "Registrar" en registrar transferencia en moneda extranjera
    Then valido resgistro pendiente de transferencia en moneda extranjera

    Examples:
      | rut         | password | empresa          | tranferir          | nombreRazonSocial |
      | 00103093090 | 5678     | Empter Chile Spa | Nuevo beneficiario | Empresa QA SPA    |
