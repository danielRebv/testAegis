@portal_empresas @transferencias @entre_cuentas_propias_BICE @firmas_pendientes
@plan:248381
@suite:266640
Feature: Transferencias - Entre cuentas propias BICE - Firmas pendientes

  @TestCase=309885
  @TagADO=transferencias
  @tc:309885
  Scenario Outline: TEF Cuentas propias - Validar que se desplieguen las operaciones pendientes de firma
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Firmas pendientes" del submenu "Entre cuentas propias BICE" del menu "Transferencias"
    Then valido que puedo acceder a la pantalla de Firma de operaciones
    And valido que se despliegan las operaciones pendientes de firma
    Examples:
      | rut        | password | empresa                |
      | 0059262041 | 5678     | INVERSIONES J P S LTDA |

  @TestCase=309886
  @TagADO=transferencias
  @tc:309886
  Scenario Outline: TEF Cuentas propias - Validar mensaje cuando no existen operaciones pendientes de firma
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Firmas pendientes" del submenu "Entre cuentas propias BICE" del menu "Transferencias"
    Then valido mensaje no operaciones pendientes de firma
    Examples:
      | rut        | password | empresa                            |
      | 0059262041 | 5678     | SILVA ABOGADOS & COMPAÑIA LIMITADA |

  @TestCase=309887
  @TagADO=transferencias
  @tc:309887
  Scenario Outline: TEF Cuentas propias - Abrir multiples detalles de operaciones
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Firmas pendientes" del submenu "Entre cuentas propias BICE" del menu "Transferencias"
    Then valido que se despliega detalle de la operacion
    And valido que se pueden abrir "dos" detalles en paralelo
    Examples:
      | rut        | password | empresa                |
      | 0059262041 | 5678     | INVERSIONES J P S LTDA |

  @TestCase=309888
  @TagADO=transferencias
  @tc:309888
  Scenario Outline: TEF Cuentas propias - Desafio de seguridad al firmar desde el panel
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Firmas pendientes" del submenu "Entre cuentas propias BICE" del menu "Transferencias"
    And completo flujo de "<accion>" en primera operacion
    Then valido que se despliega el desafio de bicepass
    And valido comprobante indicando que la operacion fue firmada exitosamente y no quedan firmas pendientes
    Examples:
      | rut        | password | empresa                                  | accion |
      | 0153449198 | 5678     | Bice Inversiones Corredores De Bolsa S A | firmar |

  @TestCase=309889
  @TagADO=transferencias
  @tc:309889
  Scenario Outline: TEF Cuentas propias - Validar que al confirmar la anulacion se elimine la operacion
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Firmas pendientes" del submenu "Entre cuentas propias BICE" del menu "Transferencias"
    And completo flujo de "<accion>" en primera operacion
    Then valido que se despliega comprobante de la operacion
    And valido que operacion ya no existe al volver al panel
    Examples:
      | rut        | password | empresa                | accion |
      | 0059262041 | 5678     | INVERSIONES J P S LTDA | anular |

  @TestCase=309890
  @TagADO=transferencias
  @tc:309890
  Scenario Outline: TEF Cuentas propias - Anular transaccion ya procesada
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Firmas pendientes" del submenu "Entre cuentas propias BICE" del menu "Transferencias"
    And ingreso al portal "https://bankingqa.bice.cl/panel-unificado/transferencia-cuentas-propias" en una nueva pestana
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Firmas pendientes" del submenu "Entre cuentas propias BICE" del menu "Transferencias"
    And completo flujo de "<accion>" en primera operacion
    And valido que se despliega comprobante de la operacion
    And retorno a la primera pestana
    And completo flujo de "<accion2>" en primera operacion
    Then visualizo mensaje No pudimos "anular" la transferencia
    Examples:
      | rut        | password | empresa                                  | accion | accion2 |
      | 0059262041 | 5678     | Inversiones J P S Ltda                   | anular | anular  |
      | 0153449198 | 5678     | Bice Inversiones Corredores De Bolsa S A | firmar | anular  |

  @TestCase=324056
  @tagADO=transferencias
  @tc:324056
  Scenario Outline: TEF Cuentas propias - firmar transaccion ya procesada
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<password>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Firmas pendientes" del submenu "Entre cuentas propias BICE" del menu "Transferencias"
    And ingreso al portal "https://bankingqa.bice.cl/panel-unificado/transferencia-cuentas-propias" en una nueva pestana
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Firmas pendientes" del submenu "Entre cuentas propias BICE" del menu "Transferencias"
    And completo flujo de "<accion>" en primera operacion
    And valido que se despliega comprobante de la operacion
    And retorno a la primera pestana
    And completo flujo de "<accion2>" en primera operacion
    Then visualizo mensaje No pudimos "firmar" la transferencia
    Examples:
      | rut        | password | empresa                                  | accion | accion2 |
      | 0153449198 | 5678     | Bice Inversiones Corredores De Bolsa S A | anular | firmar  |
      | 0153449198 | 5678     | Bice Inversiones Corredores De Bolsa S A | firmar | firmar  |

  @TestCase=324057
  @tagADO=transferencias
  @tc:324057
  Scenario Outline: TEF Cuentas propias - Validar redireccionamiento desde comprobante de firma
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<pass>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Firmas pendientes" del submenu "Entre cuentas propias BICE" del menu "Transferencias"
    And completo flujo de "firmar" en primera operacion
    And valido comprobante indicando que la operacion fue firmada exitosamente y no quedan firmas pendientes
    Then valido que boton "<boton>" me redigire a vista "<vista>"
    Examples:
      | rut        | pass | empresa                                  | boton                        | vista                                 |
      | 0153449198 | 5678 | Bice Inversiones Corredores De Bolsa S A | Ir al panel                  | Firma de operaciones                  |
      | 0153449198 | 5678 | Bice Inversiones Corredores De Bolsa S A | Registrar otra transferencia | Transferir entre cuentas propias BICE |

  @TestCase=324058
  @tagADO=transferencias
  @tc:324058
  Scenario Outline: TEF Cuentas propias - Validar redireccionamiento desde comprobante de firmado con firmas pendientes
    Given ingreso al portal empresas
    When inicio sesion con rut "<rut>" y contrasena "<pass>"
    And selecciono la empresa "<empresa>"
    And ingreso a la opcion "Firmas pendientes" del submenu "Entre cuentas propias BICE" del menu "Transferencias"
    And completo flujo de "firmar" en primera operacion
    And valido comprobante indicando que la operacion fue firmada pero aun quedan firmas pendientes
    Then valido que boton "<boton>" me redigire a vista "<vista>"
    Examples:
      | rut        | pass | empresa                                  | boton                        | vista                                 |
      | 0131293038 | 5678 | Bice Inversiones Corredores De Bolsa S A | Ir al panel                  | Firma de operaciones                  |
      | 0131293038 | 5678 | Bice Inversiones Corredores De Bolsa S A | Registrar otra transferencia | Transferir entre cuentas propias BICE |
