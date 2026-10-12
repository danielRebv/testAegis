@empresas_express @logout
@plan:248381
@suite:340249
Feature: Portal Empresas - logout

  @TestCase=284935
  @tagADO=logout
  @tc:284935
  Scenario Outline: Verificar el cierre sesion automatico por inactividad
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And valido pagina principal del portal
    Then valido el cierre de sesion por inactividad
    Examples:
      | rut      | password |
      | 70508575 | 5678     |

  @TestCase=284936
  @tagADO=logout
  @tc:284936
  Scenario Outline: Verificar el cierre sesion cuando aparece el popup de inactividad y se selecciona cerrar
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And valido pagina principal del portal
    And rechazo el popup de inactividad
    Then valido el cierre de sesion exitoso
    Examples:
      | rut      | password |
      | 70508575 | 5678     |

  @TestCase=284937
  @tagADO=logout
  @tc:284937
  Scenario Outline: Verificar que no se cierre la sesion cuando aparece el popup de inactividad y se seleccione continuar
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And valido pagina principal del portal
    And acepto el popup de inactividad
    Then valido pagina principal del portal
    Examples:
      | rut      | password |
      | 70508575 | 5678     |

  @TestCase=284938
  @tagADO=logout
  @tc:284938
  Scenario Outline: Verificacion de la reaparicion del pop‑up tras un ciclo completo
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And valido pagina principal del portal
    And acepto el popup de inactividad
    Then valido que aparece el popup de inactividad correctamente
    Examples:
      | rut      | password |
      | 70508575 | 5678     |
