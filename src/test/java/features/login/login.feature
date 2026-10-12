@empresas_express @login
@plan:263536
@suite:263538
Feature: Portal Empresas - login

  @TestCase=284931
  @tagADO=login @testHeadless
  @tc:2849317655445677
  Scenario Outline: Portal Empresas Express - Login exitoso
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    Then valido pagina principal del portal
    Examples:
      | tipo                                      | rut        | password                 |
      | rut con digito verificador K mayuscula    | 014183391K | Bice2026                 |
      | cliente y delegado                        | 138454525  | Bice2026                 |
      | cliente empresas y personas               | 93513665   | Bice2026                 |
      | Apoderado que sea cliente BICE            | 70508575   | Bice2026                 |
      | rut delegado empresas y delegado personas | 0066342271 | Bice2026                 |
      | Delegado                                  | 138454525  | Bice2026                 |
      | Login con contrasena 12 caracteres        | 0129993189 | Bice2026                 |
      | Login con contrasena 20 caracteres        | 0051695712 | Bice2026                |

  @TestCase=284932
  @tagADO=login @testHeadless
  @tc:284932
  Scenario Outline: Portal Empresas Express - Login incorrecto
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    Then valido que el mensaje de error del login sea "<mensajeError>"
    Examples:
      | detalle                               | rut       | password   | mensajeError                            |
      | campo rut en blanco contraseña valida |           | 5678       | Por favor ingresa tu RUT                |
      | rut incorrecto contraseña incorrecta  | 123456789 | incorrecta | Tu RUT es inválido, por favor revísalo. |
      | rut incorrecto contraseña correcta    | 123456789 | 5678       | Tu RUT es inválido, por favor revísalo. |
      | rut menos caracteres de los definidos | 1234567   | 5678       | Tu RUT es inválido, por favor revísalo. |
      | rut con  caracteres no permitidos     | %&$()*ASD | 5678       | Por favor ingresa tu RUT                |
      | rut valido contraseña en blanco       | 70508575  |            | Olvidaste algo...                       |
      | rut en blanco y contraseña en blanco  |           |            | Por favor ingresa tu RUT                |

  @TestCase=284933
  @tagADO=login @testHeadless
  @tc:284933
  Scenario Outline: Login despues de cerrar sesion
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And ingreso al perfil y cierro sesion
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    Then valido pagina principal del portal
    Examples:
      | rut       | password |
      | 147102402 | 5678     |
      | 66342271  | 5678     |

  @TestCase=275065
  @tagADO=login @testHeadless
  @tc:275065
  Scenario Outline: Portal Empresas Express - Login exitoso tras 1 intento fallido
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password_incorrecta>"
    And inicio sesion con rut "<rut>" y contrasena "<password_correcta>"
    Then valido pagina principal del portal
    Examples:
      | rut        | password_incorrecta | password_correcta |
      | 0144805682 | 1234                | 5678              |

  @TestCase=275066
  @tagADO=login @testHeadless
  @tc:275066
  Scenario Outline: Portal Empresas Express - Login exitoso tras 2 intentos fallidos
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password_incorrecta>"
    And inicio sesion con rut "<rut>" y contrasena "<password_correcta>"
    Then valido pagina principal del portal
    Examples:
      | rut        | password_incorrecta | password_correcta |
      | 0072557204 | 1234                | 5678              |

  @TestCase=275067
  @tagADO=login @LOGIN_BLOQUEO_USUARIO @testHeadless
  @tc:275067
  Scenario Outline: Portal Empresas Express - Usuario bloqueado tras 3 intentos fallidos
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password_incorrecta>"
    And inicio sesion con rut "<rut>" y contrasena "<password_incorrecta>"
    And inicio sesion con rut "<rut>" y contrasena "<password_incorrecta>"
    And inicio sesion con rut "<rut>" y contrasena "<password_correcta>"
    Then valido que el mensaje de error del login sea usuario bloqueado "<mensajeErrorBloqueo>"
    Examples:
      | rut        | password_incorrecta | password_correcta | mensajeErrorBloqueo                                                                       |
      | 0060526907 | 1234                | 5678              | Tu acceso se encuentra bloqueado. Para desbloquear pincha el enlace asistentes virtuales. |



  #no aplicable por que se realiza un update
  @TestCase=284934
  @tagADO=login @ignore
  @tc:284934
  Scenario Outline: Login cliente con cuenta bloqueada
    Given realizo "Bloqueo" al rut "<rut>"
    And ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    Then valido que el mensaje de error del login sea "<mensajeError>"
    And realizo "Desbloqueo" al rut "<rut>"
    Examples:
      | rut        | password | mensajeError                      |
      | 0115238655 | 5678     | Tu acceso se encuentra bloqueado. |

  @TestCase=309856
  @tagADO=login
  @tc:309856
   #Servicio backend para cambio de clave con bice01
  Scenario Outline: Portal Empresas Express - Login - Clave Provisoria
    Given ingreso al portal empresas
    And realizo el llamado del servicio de cambio de clave con el "<rut>"
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    When realizo el cambio de clave ingresando "<nuevaPassword>"
    Then valido pagina principal del portal
    Examples:
      | rut        | password | nuevaPassword |
      | 009975284K | bice01   | bice10        |
