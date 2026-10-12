@empresas_express @biceInversiones @simultaneas
@plan:248381
@suite:321372

Feature: Simultaneas - Inversiones

  @TestCase=269674
  @tagADO=Inversiones
  @tc:269674
  Scenario Outline: Saldo Simultaneas - PJ - Visualizar ventana de simultaneas con un clientes sin registros y redirigirse a volver al resumen de inversiones
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Simultáneas" del submenu "Acciones" del menu "BICE Inversiones"
    And visualizo el mensaje de validacion "<mensajeValidacion>"
    Then presiono boton volver ir a resumen mensual
    Examples:
      | rut        | password | empresa                                | mensajeValidacion                                                                                   |
      | 0060271666 | 5678     | Rentas Billington Ltda.                | Aún la empresa no tiene simultáneas                                                                 |
      | 0087096599 | 5678     | 1 FORMA DISEÑO Y CONSTRUCCION LTDA     | La empresa necesita firmar el contrato de prestación de servicios para comprar y vender simultáneas |
      | 0070808935 | 5678     | INVERSIONES Y ASESORIAS PAREDONES LTDA | La empresa necesita un perfil de inversionista para comprar y vender simultáneas                    |
      | 0070495252 | 5678     | SAMSONITE CHILE SA                     | Aún no tienes habilitada la sección de simultáneas                                                  |


  @TestCase=269675
  @tagADO=Inversiones
  @tc:269675
  Scenario Outline: Saldo Simultaneas - PJ - Visualizar ventana de simultaneas con un clientes sin registros y redirigirse a volver al inicio
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Simultáneas" del submenu "Acciones" del menu "BICE Inversiones"
    And visualizo el mensaje de validacion "<mensajeValidacion>"
    Then presiono en el boton volver a inicio
    Examples:
      | rut        | password | empresa                                | mensajeValidacion                                                                                   |
      | 0060271666 | 5678     | Rentas Billington Ltda.                | Aún la empresa no tiene simultáneas                                                                 |
      | 0087096599 | 5678     | 1 FORMA DISEÑO Y CONSTRUCCION LTDA     | La empresa necesita firmar el contrato de prestación de servicios para comprar y vender simultáneas |
      | 0070808935 | 5678     | INVERSIONES Y ASESORIAS PAREDONES LTDA | La empresa necesita un perfil de inversionista para comprar y vender simultáneas                    |
      | 0070495252 | 5678     | SAMSONITE CHILE SA                     | Aún no tienes habilitada la sección de simultáneas                                                  |

#Se crearon los casos de prueba con datos en caso de que algun futuro se logre obtener data, pero de momento solo esta creado el escenario y el rut no sirve para las pruebas#
  @TestCase=NEW
  @tagADO=Inversiones
  Scenario Outline: Saldo Simultaneas - PJ - Validar redireccion a las cartolas mensuales
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Simultáneas" del submenu "Acciones" del menu "BICE Inversiones"
    And visualizo el listado de simultaneas
    When presiono enlace de cartolas mensuales
    Then valido pantalla "Cuenta de inversión + APV" en cartolas mensuales
    And valido pantalla "Administración de activos" en cartolas mensuales
    And valido pantalla "Cuenta BIA" en cartolas mensuales
    Examples:
      | rut        | password | empresa                 |
      | 0060271666 | 5678     | Rentas Billington Ltda. |

  @TestCase=269673
  @tagADO=Inversiones
  @tc:269673
  Scenario Outline: Saldo Simultaneas - PJ - Visualizar tus simultaneas vigentes
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Simultáneas" del submenu "Acciones" del menu "BICE Inversiones"
    And visualizo el listado de simultaneas
    Examples:
      | rut        | password | empresa                 |
      | 0060271666 | 5678     | Rentas Billington Ltda. |