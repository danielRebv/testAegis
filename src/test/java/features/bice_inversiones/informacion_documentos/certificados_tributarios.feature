@empresas_express @informacion_documentos @registro_participes_fondos
@plan:248381
@suite:321376
Feature: Portal Express - Bice Inversiones - Informacion Documentos - Certificados tributarios
  @TestCase=295578
  @tagADD=inversiones
  @tc:295578
  #Precondición: rut sin solicitud de certificado tributario en año - Escenario no puede ejecutarse nuevamente
  Scenario Outline: Certificados tributarios - PJ - Usuario con una solicitud ya ingresada dentro del periodo de 48 horas
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Certificados tributarios" del submenu "Información y documentos" del menu "BICE Inversiones"
    And selecciono elige un anio tributario y valido periodos ordenados descendente
    And selecciono anio tributario "<anio>"
    And presiono el boton pedir certificado del anio tributario
    Then valido mensaje "¡Listo! Estamos preparando el certificado" certificados tributarios
    And solicito nuevamente certificado tributario de anio "<anio>"
    And visualizo mensaje "Estamos procesando el certificado del <anio>. Para otro año, inicia un nuevo pedido." certificados tributarios
    And visualizo el boton pedir certificado del anio tributario deshabilitado
    Examples:
      | rut        | password | empresa                | anio |
      | 0050823490 | 5678     | INVERSIONES VARTAN SPA | 2024 |

  @TestCase=295579
  @tagADD=inversiones
  @tc:295579
  #Precondición: usuario sin mail
  Scenario Outline: Certificados tributarios - PJ - Usuario sin email
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And ingreso a la opcion "Certificados tributarios" del submenu "Información y documentos" del menu "BICE Inversiones"
    And selecciono elige un anio tributario y valido periodos ordenados descendente
    And selecciono anio tributario "<anio>"
    And presiono el boton pedir certificado del anio tributario
    Then valido mensaje "No hay un email registrado para el envío de documentos" certificados tributarios
    And valido texto en certificados tributarios
    """
    Es necesario contar con un email de contacto, ya que el certificado tributario se enviará a esa dirección.
    Comunícate con la Ejecutiva/o de la empresa o llámanos al 600 400 1010.
    """
    And presiono boton ir a resumen mensual
    And valido pantalla inversiones de resumen de inversiones
    Examples:
      | rut        | password | anio |
      | 006379404K | 5678     | 2024 |

  @TestCase=295580
  @tagADD=inversiones
  @tc:295580
  #Precondición: usuario sin facultades
  Scenario Outline: Certificados tributarios - PJ - Usuario sin facultades de visualizacion de la seccion
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And ingreso a la opcion "Certificados tributarios" del submenu "Información y documentos" del menu "BICE Inversiones"
    Then valido mensaje "Aún no ti enes habilitada la sección para pedir certificados tributarios" certificados tributarios
    And valido texto en certificados tributarios
    """
    Si quieres revisar los certificados, contacta a quien administre la cuenta de la empresa para que pueda darte los permisos necesarios.
    """
    And presiono boton ir a resumen mensual
    And valido pantalla inversiones de resumen de inversiones
    Examples:
      | rut        | password |
      | 0103154103 | 5678     |
