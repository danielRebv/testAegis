@empresas_express @home
@plan:248381
@suite:261076
Feature: Portal Personas - login

  @TestCase=OLD
  @tagADO=home
  Scenario Outline: Portal Empresas Express - Visualización del saldo al ingresar por primera vez
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And valido pagina principal del portal
    Then valido que el saldo se muestra correctamente
    Examples:
      | rut      | password |
      | 70508575 | 5678     |

  @TestCase=OLD
  @tagADO=home
  Scenario Outline: Portal Empresas Express - Cambiar de "no mostrar" a "mostrar" saldo
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And valido pagina principal del portal
    And realizo la accion de mostrar en saldo
    Then valido que el saldo se muestra correctamente
    Examples:
      | rut      | password |
      | 70508575 | 5678     |

  @TestCase=116538
  @tagADO=home
  @tc:116538
  Scenario Outline: Validar ofuscado de los datos - home
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    Then valido el funcionamiento del ofuscado de datos en el home
    Examples:
      | rut        | password |
      | 0087198103 | 5678     |


  @TestCase=140779
  @tagADO=home
  @tc:140779
  Scenario Outline: HOME EMPRESAS EXPRESS - Validar link de operaciones pendientes
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    Then valido acceso a cada operacion pendiente
    Examples:
      | rut        | password |
      | 0087198103 | 5678     |

  @TestCase=123625
  @tagADO=home
  @tc:123625
  Scenario Outline: HOME EMPRESAS EXPRESS - Validar tooltip de saldo disponible
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    Then valido el mensaje del tooltip de saldos
    Examples:
      | rut        | password |
      | 014183391K | 5678     |

  @TestCase=140705
  @tagADO=home
  @tc:140705
  Scenario Outline: HOME EMPRESAS EXPRESS - Validar el cambio de cuentas
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    Then cambio entre todas las cuentas existentes y valido el saldo de cada una
    Examples:
      | rut        | password |
      | 014183391K | 5678     |

  @TestCase=140775
  @tagADO=home
  @tc:140775
  Scenario Outline: HOME EMPRESAS EXPRESS - Validar el cambio de empresas
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    Then cambio entre todas las empresas existentes y valido el saldo de cada una
    Examples:
      | rut      | password |
      | 6379404K | 5678     |

  @TestCase=140776
  @tagADO=home
  @tc:140776
  Scenario Outline: Validar el funcionamiento de los link de Revisar Saldo y Cartola Provisoria del home
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    Then valido redireccionamiento de links Revisar Saldo y Cartola provisoria
    Examples:
      | rut        | password |
      | 014183391K | 5678     |

  @TestCase=288970
  @tagADO=home
  @tc:288970
  Scenario Outline: Verificar acceso de menu con los distintos roles en portal express
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    Then valido pagina principal del portal
    Examples:
      | rut        | password |
      | 66342271   | 5678     |
      | 70508575   | 5678     |
      | 170220048  | 5678     |
      | 170220048  | 5678     |
      | 014183391K | 5678     |
      | 014183391k | 5678     |

  @TestCase=288971
  @tagADO=home
  @tc:288971
  Scenario Outline: Card saldos en el Home
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And valido pagina principal del portal
    Then valido que se visualice informacion de cuenta
    Examples:
      | rut      | password |
      | 70508575 | 5678     |

  @TestCase=307076
  @tagADO=home
  @device:IPAD
  @tc:307076
  Scenario Outline: HOME - Validar los contenedores de publicidad del home
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And valido pagina principal del portal
    And selecciono la empresa "<empresa>"
    When ingreso a la opcion "Saldos" del menu "Cuentas"
      #Then valido el despliegue de seccion de publicidad
    Examples:
      | rut      | password |
      | 70508575 | 5678     |
