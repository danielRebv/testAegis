WITH detalle AS (
    SELECT o.rut_cliente,
           o.num_oper_prog,
           o.nom_cliente,
           o.rut_registro,
           o.fec_registro,
           c.nom_campo,
           d.val_campo
    FROM (
             SELECT * FROM tbl_oper_prog
             UNION ALL
             SELECT * FROM tbl_oper_prog_his
         ) o
             JOIN (
        SELECT * FROM tbl_detalle_camp
        UNION ALL
        SELECT * FROM tbl_detalle_camp_his
    ) d ON o.num_oper_prog = d.num_oper_prog
             JOIN tbl_campos_op c
                  ON d.cod_campo = c.cod_campo
    WHERE o.nom_cliente = '%s'
)
SELECT d1.num_oper_prog,
       d1.rut_cliente,
       d1.nom_cliente,
       d1.rut_registro,
       d1.fec_registro,
       d1.val_campo AS cuenta_cargo,
       d2.val_campo AS monto,
       d3.val_campo AS nombre_beneficiario
FROM detalle d1
         JOIN detalle d2
              ON d1.num_oper_prog = d2.num_oper_prog
         JOIN detalle d3
              ON d1.num_oper_prog = d3.num_oper_prog
WHERE d1.nom_campo = 'Cuenta Cargo'
  AND d2.nom_campo = 'Monto'
  AND d3.nom_campo = 'Nombre Beneficiario'
ORDER BY d1.num_oper_prog DESC