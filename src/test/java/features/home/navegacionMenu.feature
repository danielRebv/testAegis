@empresas_express @navegaMenu
@plan:248381
@suite:298509
Feature: Comprobar navegacion correcta del menu

  @TestCase=298596
  @tagADO=menuLateral
  @tc:298596
  Scenario Outline: Comprobar que listen todas las secciones del menu
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And carga correctamente el home banking
    Then carga la opcion "Inicio,Cuentas,Tarjetas de crédito,Transferencias,Comercio exterior,Financiamiento,BICE Inversiones,Pagos masivos,Firmas pendientes,Gestión de documentos" del menu lateral
    And visualizo la opcion Administrar perfiles al seleccionar icono de engranaje
    Examples:
      | rut      | password |
      | 86238721 | 5678     |

  @TestCase=298597
  @tagADO=menuLateral
  @tc:298597
  Scenario Outline: Comprobar que listen todas las categorias de cada seccion
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And carga correctamente el home banking
    Then valido en la seccion "Cuentas" las opciones "En pesos"
    And valido en la seccion "Tarjetas de crédito" las opciones "Consultar,Cupo nacional,Bloqueo temporal"
    And valido en la seccion "Transferencias" las opciones "A terceros,De alto valor,Recibidas en moneda extranjera,Entre cuentas propias BICE"
    And valido en la seccion "Comercio exterior" las opciones "Órdenes de pago"
    And valido en la seccion "Financiamiento" las opciones "Boletas de garantía"
    And valido en la seccion "BICE Inversiones" las opciones "Resumen de inversiones,Fondos mutuos,Acciones,Información y documentos,Consultar,Caja de inversiones"
    And valido en la seccion "Firmas pendientes" las opciones "Seguimiento firma de operaciones"
    And valido en la seccion "Gestión de documentos" las opciones "Historial de operaciones"
    Examples:
      | rut       | password |
      | 086238721 | 5678     |

  @TestCase=298598
  @tagADO=menuLateral
  @tc:298598
  Scenario Outline: Comprobar que listen todas las opciones de Cuentas
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And carga correctamente el home banking
    And selecciono la empresa "<empresa>"
    And carga correctamente el home banking
    And valido en la seccion "Cuentas" las opciones "En pesos,En dólares y euros,Línea de crédito"
    Then valido boton activo de las opciones "Saldos,Cartola provisoria,Cartola histórica" de la categoria "En pesos"
    And valido boton activo de las opciones "Saldos,Cartola provisoria,Cartola histórica" de la categoria "En dólares y euros"
    And valido boton activo de las opciones "Cartola provisoria,Pagar,Aumentar cupo,Modalidad de pago" de la categoria "Línea de crédito"
    Examples:
      | rut        | password | empresa                             |
      | 0069663974 | 5678     | LARRAIN VIAL S A CORREDORA DE BOLSA |

  @TestCase=298599
  @tagADO=menuLateral
  @tc:298599
  Scenario Outline: Comprobar que listen las opciones de Transferencias parte 1
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And carga correctamente el home banking
    And valido en la seccion "Transferencias" las opciones "A terceros,De alto valor,En moneda extranjera,Recibidas en moneda extranjera,Entre cuentas propias BICE"
    Then valido boton activo de las opciones "Firmar,Liberar,Consultar" de la categoria "De alto valor"
    And valido boton activo de las opciones "Administrar recibidas" de la categoria "Recibidas en moneda extranjera"
    And valido boton activo de las opciones "Firmas pendientes" de la categoria "Entre cuentas propias BICE"
    Examples:
      | rut        | password |
      | 0065870967 | 5678     |

  @TestCase=298600
  @tagADO=menuLateral
  @tc:298600
  Scenario Outline: Comprobar que listen las opciones de Transferencias parte 2
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And carga correctamente el home banking
    And selecciono la empresa "<empresa>"
    And carga correctamente el home banking
    And valido en la seccion "Transferencias" las opciones "A terceros,De alto valor,En moneda extranjera,Recibidas en moneda extranjera,Entre cuentas propias BICE,En moneda extranjera a cuentas BICE"
    Then valido boton activo de las opciones "Registrar,Firmar,Consultar,Administrar beneficiarios" de la categoria "A terceros"
    And valido boton activo de las opciones "Registrar" de la categoria "De alto valor"
    And valido boton activo de las opciones "Registrar,Firmar,Consultar,Administrar beneficiarios" de la categoria "En moneda extranjera"
    And valido boton activo de las opciones "Administrar recibidas,Consultar históricas" de la categoria "Recibidas en moneda extranjera"
    And valido boton activo de las opciones "Registrar,Firmas pendientes" de la categoria "Entre cuentas propias BICE"
    And valido boton activo de las opciones "Registrar,Consultar,Liberar" de la categoria "En moneda extranjera a cuentas BICE"
    Examples:
      | rut        | password | empresa                             |
      | 0069663974 | 5678     | LARRAIN VIAL S A CORREDORA DE BOLSA |

    #empresa larrain
  @TestCase=298601
  @tagADO=menuLateral
  @tc:298601
  Scenario Outline: Comprobar que listen todas las opciones de Comercio exterior
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And carga correctamente el home banking
    And selecciono la empresa "<empresa>"
    And carga correctamente el home banking
    And valido en la seccion "Comercio exterior" las opciones "Órdenes de pago"
    Then valido boton activo de las opciones "Registrar,Consultar" de la categoria "Órdenes de pago"
    Examples:
      | rut        | password | empresa                             |
      | 0069663974 | 5678     | LARRAIN VIAL S A CORREDORA DE BOLSA |

  @TestCase=298602
  @tagADO=menuLateral
  @tc:298602
  Scenario Outline: Comprobar que listen todas las opciones de Financiamiento
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And carga correctamente el home banking
    And selecciono la empresa "<empresa>"
    And carga correctamente el home banking
    And valido en la seccion "Financiamiento" las opciones "Boletas de garantía"
    Then valido boton activo de las opciones "Registrar,Consultar,Firmar" de la categoria "Boletas de garantía"
    Examples:
      | rut       | password | empresa                     |
      | 069663974 | 5678     | AGRICOLA EL CANELO LIMITADA |

  @TestCase=298603
  @tagADO=menuLateral
  @tc:298603
  Scenario Outline: Comprobar que listen todas las opciones de Bice Inversiones
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And carga correctamente el home banking
    And selecciono la empresa "<empresa>"
    And carga correctamente el home banking
    And valido en la seccion "BICE Inversiones" las opciones "Resumen de inversiones,Fondos mutuos,Acciones,Información y documentos,Consultar,Caja de inversiones"
    Then valido boton activo de las opciones "Inversiones,Movimientos" de la categoria "Resumen de inversiones"
    And valido boton activo de las opciones "Invertir y rescatar" de la categoria "Fondos mutuos"
    And valido boton activo de las opciones "Registro de partícipes en fondos,Certificados tributarios,Ejecución de órdenes sobre acciones" de la categoria "Información y documentos"
    And valido boton activo de las opciones "Cartolas mensuales" de la categoria "Consultar"
    And valido boton activo de las opciones "Saldos,Retirar de tu caja de inversiones,Abonar a tu caja de inversiones" de la categoria "Caja de inversiones"
    Examples:
      | rut       | password | empresa                     |
      | 069663974 | 5678     | AGRICOLA EL CANELO LIMITADA |

  @TestCase=298604
  @tagADO=menuLateral
  @tc:298604
  Scenario Outline: Comprobar que listen todas las opciones de Pagos masivos
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And carga correctamente el home banking
    And selecciono la empresa "<empresa>"
    And carga correctamente el home banking
    And valido en la seccion "Pagos masivos" las opciones "Recaudación,Nóminas en línea,Nóminas diferidas"
    Then valido boton activo de las opciones "Registrar,Firmar,Liberar,Consultar" de la categoria "Nóminas en línea"
    And valido boton activo de las opciones "Registrar,Firmar,Consultar" de la categoria "Nóminas diferidas"
    And valido boton activo de las opciones "Consultar" de la categoria "Recaudación"
    Examples:
      | rut        | password | empresa                     |
      | 0069663974 | 5678     | AGRICOLA EL CANELO LIMITADA |

  @TestCase=298605
  @tagADO=menuLateral
  @tc:298605
  Scenario Outline: Comprobar que listen todas las opciones de Firmas Pendientes
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And carga correctamente el home banking
    And valido en la seccion "Firmas pendientes" las opciones "Seguimiento firma de operaciones"
    Then valido boton activo de las opciones "Consultar" de la categoria "Seguimiento firma de operaciones"
    Examples:
      | rut      | password |
      | 74699871 | 5678     |

  @TestCase=298606
  @tagADO=menuLateral
  @tc:298606
  Scenario Outline: Comprobar que listen todas las opciones de Gestión de documentos
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And carga correctamente el home banking
    And selecciono la empresa "<empresa>"
    And carga correctamente el home banking
    And valido en la seccion "Gestión de documentos" las opciones "Historial de operaciones,Documentos"
    Then valido boton activo de las opciones "Consultar" de la categoria "Historial de operaciones"
    And valido boton activo de las opciones "Consultar" de la categoria "Documentos"
    Examples:
      | rut         | password | empresa            |
      | 7.469.987-1 | 5678     | SOCIEDAD E Y E S A |

  @TestCase=328817
  @tagADO=menuLateral
  @tc:328817
  Scenario Outline: Comprobar que listen el menu segun la empresa
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And carga correctamente el home banking
    Then carga la opcion "Inicio,Cuentas,Transferencias,Comercio exterior,Financiamiento,BICE Inversiones,Pagos masivos,Firmas pendientes,Gestión de documentos" del menu lateral
    And selecciono la empresa "<empresa1>"
    And carga correctamente el home banking sin productos
    And carga la opcion "Inicio,BICE Inversiones" del menu lateral
    And no visualizo la opcion Administrar perfiles al seleccionar icono de engranaje
    And selecciono la empresa "<empresa2>"
    And carga correctamente el home banking
    And carga la opcion "Inicio,Cuentas,Transferencias,Comercio exterior,Financiamiento,BICE Inversiones,Pagos masivos,Firmas pendientes,Gestión de documentos" del menu lateral
    And selecciono la empresa "<empresa1>"
    And carga correctamente el home banking sin productos
    And carga la opcion "Inicio,BICE Inversiones" del menu lateral
    And no visualizo la opcion Administrar perfiles al seleccionar icono de engranaje
    Examples:
      | rut      | password | empresa1        | empresa2                          |
      | 4812268K | 5678     | AGRICOLA CANELO | SOC DE INVERSIONES SAN ROQUE LTDA |
