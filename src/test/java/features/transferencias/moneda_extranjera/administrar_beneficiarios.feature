@web_empresas @moneda_extranjera @administrar_beneficiarios
@plan:248381
@suite:266677
Feature: Administrar beneficiarios moneda extranjera en Web Empresas Express

  @TestCase=307111
  @tagADO=administrar_beneficiarios
  @tc:307111
  Scenario Outline: Eliminar beneficiario desde puntos verticales
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And valido pagina principal del portal
    And ingreso a la opcion "Administrar beneficiarios" del submenu "En moneda extranjera" del menu "Transferencias"
    And valido acceso a la page administracion beneficiarios
    And busco beneficiario por su tipo "<rutBeneficiario>"
    And elimino beneficiario desde menu de acciones
    Then visualizo mensaje de eliminacion exitosa
    Examples:
      | rut       | password | rutBeneficiario      |
      | 103093090 | 5678     | ES110298465467444444 |

  @TestCase=307112
  @tagADO=administrar_beneficiarios
  @tc:307112
  Scenario Outline: Eliminar beneficiario desde link eliminar
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And valido pagina principal del portal
    And ingreso a la opcion "Administrar beneficiarios" del submenu "En moneda extranjera" del menu "Transferencias"
    And valido acceso a la page administracion beneficiarios
    And busco beneficiario por su tipo "<rutBeneficiario>"
    And elimino beneficiario desde link eliminar
    Then visualizo mensaje de eliminacion exitosa
    Examples:
      | rut       | password | rutBeneficiario      |
      | 103093090 | 5678     | ES110298465467444444 |

  @TestCase=307113
  @tagADO=administrar_beneficiarios
  @tc:307113
  Scenario Outline: Ordenar beneficiarios por nombre
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And valido pagina principal del portal
    And ingreso a la opcion "Administrar beneficiarios" del submenu "En moneda extranjera" del menu "Transferencias"
    And valido acceso a la page administracion beneficiarios
    And ordeno beneficiarios por nombre
    Then visualizo beneficiarios ordenados correctamente
    Examples:
      | rut       | password |
      | 103093090 | 5678     |

  @TestCase=307114
  @tagADO=administrar_beneficiarios
  @tc:307114
  Scenario Outline: Ordenar beneficiarios por numero de cuenta
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And valido pagina principal del portal
    And ingreso a la opcion "Administrar beneficiarios" del submenu "En moneda extranjera" del menu "Transferencias"
    And valido acceso a la page administracion beneficiarios
    And ordeno beneficiarios por numero de cuenta
    Then visualizo beneficiarios ordenados correctamente las cuentas
    Examples:
      | rut       | password |
      | 103093090 | 5678     |

  @TestCase=307115
  @tagADO=administrar_beneficiarios
  @tc:307115
  Scenario Outline: Ordenar beneficiarios por moneda
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And valido pagina principal del portal
    And ingreso a la opcion "Administrar beneficiarios" del submenu "En moneda extranjera" del menu "Transferencias"
    And valido acceso a la page administracion beneficiarios
    And ordeno beneficiarios por moneda "Dólar"
    Then verifico si se aplican los filtros de acuerdo al tipo de moneda "USD"
    Examples:
      | rut       | password |
      | 103093090 | 5678     |

  @TestCase=307116
  @tagADO=administrar_beneficiarios
  @tc:307116
  Scenario Outline: Buscar beneficiario por numero de cuenta
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And valido pagina principal del portal
    And ingreso a la opcion "Administrar beneficiarios" del submenu "En moneda extranjera" del menu "Transferencias"
    And valido acceso a la page administracion beneficiarios
    And busco beneficiario por su tipo "<numCuenta>"
    Then visualizo resultado de busqueda correctamente del beneficiario "<nombre>" "<numero de cuenta>" "<moneda>" "<banco>"
    Examples:
      | rut       | password | numCuenta            | nombre                           | numero de cuenta     | moneda | banco                |
      | 103093090 | 5678     | ES110298465467444444 | Inversiones Comercial Los Sauces | ES110298465467444444 | EUR    | Banco Santander S.a. |

  @TestCase=307117
  @tagADO=administrar_beneficiarios
  @tc:307117
  Scenario Outline: Buscar beneficiario por nombre
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And valido pagina principal del portal
    And ingreso a la opcion "Administrar beneficiarios" del submenu "En moneda extranjera" del menu "Transferencias"
    And valido acceso a la page administracion beneficiarios
    And busco beneficiario por su tipo "<nombreBeneficiario>"
    Then visualizo resultado de busqueda correctamente del beneficiario "<nombre>" "<numero de cuenta>" "<moneda>" "<banco>"
    Examples:
      | rut       | password | nombreBeneficiario               | nombre                           | numero de cuenta     | moneda | banco                |
      | 103093090 | 5678     | Inversiones Comercial Los Sauces | Inversiones Comercial Los Sauces | ES110298465467444444 | EUR    | Banco Santander S.a. |

  @TestCase=307118
  @tagADO=administrar_beneficiarios
  @tc:307118
  Scenario Outline: Buscar beneficiario por numero de cuenta
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And valido pagina principal del portal
    And ingreso a la opcion "Administrar beneficiarios" del submenu "En moneda extranjera" del menu "Transferencias"
    And valido acceso a la page administracion beneficiarios
    And busco beneficiario por su tipo "<numCuenta>"
    Then visualizo resultado de busqueda correctamente del beneficiario "<nombre>" "<numero de cuenta>" "<moneda>" "<banco>"
    Examples:
      | rut       | password | numCuenta            | nombre                           | numero de cuenta     | moneda | banco                |
      | 103093090 | 5678     | ES110298465467444444 | Inversiones Comercial Los Sauces | ES110298465467444444 | EUR    | Banco Santander S.a. |
