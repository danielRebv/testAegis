SELECT prod.nom_producto       AS NOM_PRODUCTO,
       caae1_0.cod_ban_abono,
       caae1_0.rut_cliente,
       caae1_0.rut_cta_abono,
       caae1_0.numero_prod_abo,
       caae1_0.rut_usuario,
       caae1_0.titular_cta_abono
FROM por_admin.tbl_cuenta_abono caae1_0
         LEFT JOIN tbl_prodcodes prod
                   ON prod.cod_producto = caae1_0.codigo_prod_abo
WHERE caae1_0.rut_cliente = '%s'
  AND caae1_0.cod_estado = 1
ORDER BY caae1_0.titular_cta_abono