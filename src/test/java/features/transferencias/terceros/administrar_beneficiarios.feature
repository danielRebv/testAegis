@portal_empresas @transferencias_terceros @administrar_beneficiarios
@plan:248381
@suite:267301
Feature: Transferencias - A terceros - Administrar beneficiarios

  @TestCase=284946
  @tagADO=tranferencias
  @tc:284946
  Scenario Outline: Validar busqueda de beneficiario por tipo de perfil
    Given validar ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Administrar beneficiarios" del submenu "A terceros" del menu "Transferencias"
    And valido pantalla administrar beneficiarios a terceros
    Then valido la informacion del primer beneficiario de la lista
    Examples:
      | rut        | password | empresa                 |
      | 0103093090 | 5678     | EMPTER CHILE SPA        |
      | 005002525K | 5678     | EXPORTADORA SUBSOLE S A |
      | 0058694983 | 5678     | Minera Tamidak Ltda     |

  @TestCase=284947
  @tagADO=tranferencias
  @tc:284947
  Scenario Outline: Validar busqueda de beneficiario
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And ingreso a la opcion "Administrar beneficiarios" del submenu "A terceros" del menu "Transferencias"
    And valido pantalla administrar beneficiarios a terceros
    And ingreso "<nombreBeneficiario>" en buscador y valido orden ascendente de columna nombre en administrar beneficiarios a terceros
    And ingreso "<rutBeneficiario>" en buscador y valido orden ascendente de columna rut en administrar beneficiarios a terceros
    Then valido la informacion del primer beneficiario de la lista
    Examples:
      | rut        | password | nombreBeneficiario | rutBeneficiario |
      | 0103093090 | 5678     | Spa                | 76.972.997-6    |

  @TestCase=284948
  @tagADO=tranferencias
  @tc:284948
  Scenario Outline: Validar ordenamiento ascendente y descendente de columnas
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And ingreso a la opcion "Administrar beneficiarios" del submenu "A terceros" del menu "Transferencias"
    And valido pantalla administrar beneficiarios a terceros
    And presiono boton nombre y valido orden ascendente de columna en administrar beneficiarios a terceros
    And presiono boton rut y valido orden ascendente de columna en administrar beneficiarios a terceros
    And presiono boton numero de cuenta y valido orden ascendente de columna en administrar beneficiarios a terceros

    Examples:
      | rut        | password |
      | 0103093090 | 5678     |

  @TestCase=284949
  @tagADO=tranferencias
  @tc:284949
  Scenario Outline: Validar busqueda de beneficiario NO considere los espacios caracteres y que despliegue listado por defecto
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And ingreso a la opcion "Administrar beneficiarios" del submenu "A terceros" del menu "Transferencias"
    And valido pantalla administrar beneficiarios a terceros
    Then valido que al ingresar "<texto>" queda lista desplegada por defecto
    And presiono boton limpiar busqueda y valido lista desplegada por defecto
    Examples:
      | rut        | password | texto |
      | 0103093090 | 5678     | ***   |

  @TestCase=284950
  @tagADO=tranferencias
  @tc:284950
  Scenario Outline: Validar cliente que aun no posee beneficiarios guardados
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Administrar beneficiarios" del submenu "A terceros" del menu "Transferencias"
    Then valido pantalla aun no tienes beneficiarios guardados
    Examples:
      | rut        | password | empresa                         |
      | 0070337371 | 5678     | Bice Corredores De Seguros Ltda |

  @TestCase=284951
  @tagADO=tranferencias
  @tc:284951
  Scenario Outline: Validar busqueda de beneficiario que retorna campos con datos vacios
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And ingreso a la opcion "Administrar beneficiarios" del submenu "A terceros" del menu "Transferencias"
    And valido pantalla administrar beneficiarios a terceros
    And valido que al ingresar "<texto>" lista viene vacia
    And presiono boton limpiar busqueda y valido lista desplegada por defecto
    Then valido que al ingresar "<texto2>" lista viene vacia
    Examples:
      | rut        | password | texto          | texto2   |
      | 0103093090 | 5678     | Prueba Test    | *00009-8 |
      | 0103093090 | 5678     | 200-14-00009-8 | 200-14   |

  @TestCase=284952
  @tagADO=tranferencias
  @tc:284952
  Scenario Outline: Validar despliegue paginador de busquedas
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And ingreso a la opcion "Administrar beneficiarios" del submenu "A terceros" del menu "Transferencias"
    And valido pantalla administrar beneficiarios a terceros
    And valido paginador con numero "10" por defecto
    And selecciono las paginas en pantalla administrar beneficiarios
    Then selecciono el maximo de filas en pantalla administrar beneficiarios
    Examples:
      | rut        | password |
      | 0103093090 | 5678     |

  @TestCase=284953
  @tagADO=tranferencias
  @tc:284953
  Scenario Outline: Validar con perfil Monoapoderado los beneficiarios creados por el mismo y por otros
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And ingreso a la opcion "Administrar beneficiarios" del submenu "A terceros" del menu "Transferencias"
    And valido pantalla administrar beneficiarios a terceros
    Then valido beneficiarios creados "<usuarioCreador>"
    And limpio filtros en creados por
    And valido beneficiarios creados "<usuarioCreador2>"
    And limpio filtros en creados por
    Examples:
      | rut        | password | usuarioCreador | usuarioCreador2 |
      | 0059262041 | 5678     | Por mí         | Por otros       |
