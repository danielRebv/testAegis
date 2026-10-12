@empresas_express @nominas_en_linea @liberar
@plan:248381
@suite:357891
Feature: Pagos Masivos - Nominas en Linea - Liberar

  @TestCase=307100
  @tagADO=pagos_masivos
  @tc:307100 @deprecado @ignore
  Scenario Outline: LIBERAR NOMINAS EN LINEA - Visualizar mensaje cuando no hay nominas para liberar
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And ingreso a la opcion "Liberar" del submenu "Nóminas en línea" del menu "Pagos masivos"
    And valido pantalla principal de liberar nominas en linea
    Then valido mensaje no tienes nominas pendientes para liberar
    Examples:
      | rut        | password |
      | 0066342271 | Bice2026 |

  @TestCase=319784
  @tagADO=pagos_masivos
  @tc:319784 @deprecado @ignore
  Scenario Outline: Nomina en linea - validar totalizador en liberar segun figma
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Liberar" del submenu "Nóminas en línea" del menu "Pagos masivos"
    Then valido que totalizador contenga los componentes correspondientes
    Examples:
      | rut       | password | empresa                        |
      | 15626668K | 5678     | MARAMBIO SAN MARTIN GUMUCIO SA |

  @TestCase=319785
  @tagADO=pagos_masivos
  @tc:319785 @deprecado @ignore
  Scenario Outline: Nomina en linea - Excluir nominas ya liberadas por apoderado
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Liberar" del submenu "Nóminas en línea" del menu "Pagos masivos"
    And libero el primer registro de nomina con exito
    And retorno a la pestana "liberar" desde comprobante
    Then valido que no se encuentra disponible para liberar la misma nomina
    Examples:
      | rut       | password | empresa                         |
      | 15626668K | 5678     | SOCIEDAD DE INVERSIONES A&F SPA |

  @TestCase=319786
  @tagADO=pagos_masivos
  @tc:319786 @deprecado @ignore
  Scenario Outline: Nomina en linea - visualizar nominas para liberar para usarios para todos los roles
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    When ingreso a la opcion "Liberar" del submenu "Nóminas en línea" del menu "Pagos masivos"
    And valido que nominas se encuentren en estado "Para liberar"
    And valido que fecha de nominas se muestra en orden descendente
    Then valido url contenga "/nomina-instantanea/liberar" de tab liberar
    Examples:
      | rut        | password | empresa                         |
      | 0108283629 | 5678     | SUC MICHAEL KAST RIST           |
      | 0072758374 | 5678     | SUC MICHAEL KAST RIST           |
      | 0199025678 | 5678     | SOCIEDAD DE INVERSIONES A&F SPA |

  @TestCase=358330
  @tagADO=pagos_masivos
  @tc:358330
  Scenario Outline: Liberar nominas en linea y validar el resultado
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    When ingreso a la opcion "Liberar" del submenu "Nóminas en línea" del menu "Pagos masivos"
    And valido que nominas se encuentren en estado "Para liberar"
    And libero las <cantidadNominas> operaciones desde el tab liberar
    Then valido comprobante de liberacion "<mensaje>"
    Examples:
      | rut        | password | empresa                         | cantidadNominas | mensaje                                      |
      | 0051921739 | Bice2026 | MARAMBIO SAN MARTIN GUMUCIO SA  | 1               | ¡Listo! Las nóminas en línea están liberadas |
      | 0051921739 | Bice2026 | MARAMBIO SAN MARTIN GUMUCIO SA  | 2               | ¡Listo! Las nóminas en línea están liberadas |
      | 015483642K | Bice2026 | Sociedad De Inversiones A&f Spa | 1               | No pudimos liberar la nómina en línea        |