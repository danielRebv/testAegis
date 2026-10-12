@empresas_express @administrar_perfiles @usuarios_permisos
@plan:248381
@suite:284414
Feature: Administrar Perfiles - Usuarios y permisos

  @TestCase=351908
  @tagADO=administrar_perfiles
  @tc:351908
  Scenario Outline: Visualizar skeleton de carga - Administrar perfiles
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    When ingreso en Administrar perfiles
    Then valido que aparece la seccion administrar perfiles correctamente
    Examples:
      | rut        | password |
      | 010045002K | Bice2026 |

  @TestCase=356517
  @tagADO=administrar_perfiles
  @tc:356517
  Scenario Outline: Visualizar cantidad de usuarios al seleccionar cada numero correspondiente en el paginador
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    When ingreso en Administrar perfiles
    And valido que se muestren como maximo "10" usuarios por pagina
    And cambio la visualizacion de usuarios por pagina a "<visualizacion>" registros
    And valido que se muestren como maximo "<visualizacion>" usuarios por pagina
    Then valido que la visualizacion de usuarios cambie a "<visualizacion>" registros
    Examples:
      | rut        | password | visualizacion |
      | 010045002K | Bice2026 | 10            |
      | 010045002K | Bice2026 | 20            |
      | 010045002K | Bice2026 | 50            |
      | 010045002K | Bice2026 | 100           |

  @TestCase=351910
  @tagADO=administrar_perfiles
  @tc:351910
  Scenario Outline: Limpiar filtro busqueda  - Administrar perfiles
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    When ingreso en Administrar perfiles
    And completo la busqueda de perfiles con "PABLO NERUDA"
    And valido los resultados de la busqueda de perfiles
    And limpio el filtro de busqueda
    And completo la busqueda de perfiles con "74807011"
    Then valido los resultados de la busqueda de perfiles
    Examples:
      | rut        | password |
      | 010045002K | Bice2026 |

  @TestCase=358314
  @tagADO=administrar_perfiles
  @tc:358314
  Scenario Outline: Tooltips en pagina - Administrar perfiles
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    When ingreso en Administrar perfiles
    Then valido los tooltips de los botones en perfiles
    Examples:
      | rut        | password |
      | 010045002K | Bice2026 |

  @TestCase=358304
  @tagADO=administrar_perfiles
  @tc:358304
  Scenario Outline: Validar filtro por tipo de perfil de usuario
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And ingreso en Administrar perfiles
    And selecciono filtrar por perfil de usuario
    And selecciono checkbox tipo perfil de usuario "<tipoPerfil>"
    And aplico los filtros de usuarios
    Then valido que la tabla muestre solo el perfil de usuario "<tipoPerfil>"
    Examples:
      | rut        | password | tipoPerfil |
      | 010045002K | Bice2026 | Supervisor |
      | 010045002K | Bice2026 | Apoderado  |
      | 010045002K | Bice2026 | Usuario    |

  @TestCase=358305
  @tagADO=administrar_perfiles
  @tc:358305
  Scenario Outline: Validar filtro por perfil y limpieza de filtro
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And ingreso en Administrar perfiles
    And selecciono filtrar por perfil de usuario
    And selecciono checkbox tipo perfil de usuario "<tipoPerfil>"
    And aplico los filtros de usuarios
    And valido que la tabla muestre solo el perfil de usuario "<tipoPerfil>"
    And selecciono filtrar por perfil de usuario
    And limpio los filtros de usuarios
    And selecciono filtrar por perfil de usuario
    Then valido que no haya filtros de usuarios seleccionados
    Examples:
      | rut        | password | tipoPerfil |
      | 010045002K | Bice2026 | Supervisor |
      | 010045002K | Bice2026 | Apoderado  |
      | 010045002K | Bice2026 | Usuario    |

  @TestCase=358306
  @tagADO=administrar_perfiles
  @tc:358306
  Scenario Outline: Validar filtro por todos los perfiles de usuario
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And ingreso en Administrar perfiles
    And selecciono filtrar por perfil de usuario
    And selecciono todos los tipos de perfil de usuario
    And aplico los filtros de usuarios
    Then valido que la tabla muestre todos los perfiles de usuario
    Examples:
      | rut        | password |
      | 0147123027 | Bice2026 |

  @TestCase=358307
  @tagADO=administrar_perfiles
  @tc:358307
  Scenario Outline: Validar limpieza con todos los perfiles seleccionados
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And ingreso en Administrar perfiles
    And selecciono filtrar por perfil de usuario
    And selecciono todos los tipos de perfil de usuario
    And limpio los filtros de usuarios
    And selecciono filtrar por perfil de usuario
    Then valido que no haya filtros de usuarios seleccionados
    Examples:
      | rut        | password |
      | 0147123027 | Bice2026 |

  @TestCase=358308
  @tagADO=administrar_perfiles
  @tc:358308
  Scenario Outline: Validar filtro por estado de usuario
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And ingreso en Administrar perfiles
    And selecciono filtrar por estado de usuario
    And selecciono checkbox tipo estado de usuario "<estadoPerfil>"
    And aplico los filtros de usuarios
    Then valido que la tabla muestre solo el estado de usuario "<estadoPerfil>"
    Examples:
      | rut        | password | estadoPerfil |
      | 010045002K | Bice2026 | Activo       |
      | 010045002K | Bice2026 | Bloqueado    |

  @TestCase=358309
  @tagADO=administrar_perfiles
  @tc:358309
  Scenario Outline: Validar filtro por estado y limpieza de filtro
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And ingreso en Administrar perfiles
    And selecciono filtrar por estado de usuario
    And selecciono checkbox tipo estado de usuario "<estadoPerfil>"
    And aplico los filtros de usuarios
    And valido que la tabla muestre solo el estado de usuario "<estadoPerfil>"
    And selecciono filtrar por estado de usuario
    And limpio los filtros de usuarios
    And selecciono filtrar por estado de usuario
    Then valido que no haya filtros de usuarios seleccionados
    Examples:
      | rut        | password | estadoPerfil |
      | 010045002K | Bice2026 | Activo       |
      | 010045002K | Bice2026 | Bloqueado    |

  @TestCase=358310
  @tagADO=administrar_perfiles
  @tc:358310
  Scenario Outline: Validar filtro por todos los estados de usuario
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And ingreso en Administrar perfiles
    And selecciono filtrar por estado de usuario
    And selecciono todos los tipos de estado de usuario
    And aplico los filtros de usuarios
    Then valido que la tabla muestre todos los estados de usuario
    Examples:
      | rut        | password |
      | 010045002K | Bice2026 |

  @TestCase=358311
  @tagADO=administrar_perfiles
  @tc:358311
  Scenario Outline: Validar limpieza con todos los estados seleccionados
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And ingreso en Administrar perfiles
    And selecciono filtrar por estado de usuario
    And selecciono todos los tipos de estado de usuario
    And limpio los filtros de usuarios
    And selecciono filtrar por estado de usuario
    Then valido que no haya filtros de usuarios seleccionados
    Examples:
      | rut        | password |
      | 010045002K | Bice2026 |

  @TestCase=358313
  @tagADO=administrar_perfiles
  @tc:358313
  Scenario Outline: Validar tooltip de bloqueo segun estado
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And ingreso en Administrar perfiles
    And selecciono filtrar por estado de usuario
    And selecciono checkbox tipo estado de usuario "<estadoPerfil>"
    And aplico los filtros de usuarios
    Then valido el tooltip de accion de usuario "<tooltipTxt>"
    Examples:
      | rut        | password | estadoPerfil | tooltipTxt  |
      | 010045002K | Bice2026 | Activo       | Bloquear    |
      | 010045002K | Bice2026 | Bloqueado    | Desbloquear |

  @TestCase=358316
  @tagADO=administrar_perfiles
  @tc:358316
  Scenario Outline: Validar tooltip para eliminar un usuario
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And ingreso en Administrar perfiles
    Then valido el tooltip para eliminar usuario
    Examples:
      | rut        | password |
      | 010045002K | Bice2026 |

  @TestCase=351913
  @tagADO=administrar_perfiles
  @tc:351913
  Scenario Outline: Ordenar por columna Nombre - Administrar perfiles
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    When ingreso en Administrar perfiles
    Then valido orden del campo nombre en perfilamiento
    And valido orden del campo rut en perfilamiento
    Examples:
      | rut        | password |
      | 010045002K | Bice2026 |

  @TestCase=351914
  @tagADO=administrar_perfiles
  @tc:351914
  Scenario Outline: Exportar datos - Administrar perfiles - error en descarga
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    When ingreso en Administrar perfiles
    Then valido boton 'Exportar' deshabilitado en perfilamiento
    Examples:
      | rut        | password |
      | 010045002K | Bice2026 |

  @TestCase=NEW
  @tagADO=administrar_perfiles
  Scenario Outline: Administrar Perfiles - Filtrar con boton en columna con resultados
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    When ingreso en Administrar perfiles
    And selecciono el filtro "<filtro>" en perfilamiento
    Then valido los resultados del filtro "<filtro>" en perfilamiento
    Examples:
      | rut        | password | filtro    |
      | 010045002K | Bice2026 | Apoderado |
      | 010045002K | Bice2026 | Activo    |

  @TestCase=NEW
  @tagADO=administrar_perfiles
  Scenario Outline: Administrar perfiles - Aplicar filtros combinados con resultados
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    When ingreso en Administrar perfiles
    And completo la busqueda de perfiles con "<busqueda>"
    And selecciono el filtro "<filtro>" en perfilamiento
    Then valido los resultados de la busqueda de perfiles
    And valido los resultados del filtro "<filtro>" en perfilamiento
    Examples:
      | rut        | password | filtro    | busqueda     |
      | 010045002K | Bice2026 | Apoderado | PABLO NERUDA |

  @TestCase=NEW
  @tagADO=administrar_perfiles
  Scenario Outline: Administrar perfiles - Aplicar filtro estando en pagina distinta a la 1
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    When ingreso en Administrar perfiles
    And avanzo a la siguiente pagina de usuarios
    And valido que la pagina actual de usuarios sea "2"
    And completo la busqueda de perfiles con "<busqueda>"
    And selecciono el filtro "<filtro>" en perfilamiento
    Then valido los resultados de la busqueda de perfiles
    And valido los resultados del filtro "<filtro>" en perfilamiento
    And valido que se encuentre en la primer pagina
    Examples:
      | rut        | password | filtro    | busqueda     |
      | 010045002K | Bice2026 | Apoderado | PABLO NERUDA |

  @TestCase=NEW
  @tagADO=administrar_perfiles
  Scenario Outline: Visualizar skeleton de carga - Administrar perfiles
    Given ingreso al portal empresas
    And inicio sesion con rut "<rut>" y contrasena "<password>"
    When ingreso en Administrar perfiles
    Then valido que aparece la seccion administrar perfiles correctamente
    Examples:
      | rut        | password |
      | 010045002K | Bice2026 |