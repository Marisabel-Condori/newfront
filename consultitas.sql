
SELECT DISTINCT NEGOCIO from GSVNT_ALTAS_GESTOR ;

SELECT * from GSVNT_ALTAS_GESTOR WHERE NEGOCIO is NULL;

SELECT DISTINCT DESCRIPCION, negocio from COMGES_SERVICIO_TARIFAS order by negocio;

-- filtro por negocio todos
SELECT distinct negocio from COMGES_SERVICIO_TARIFAS;


-- filtro regional con negocios todos
SELECT 
    regional,
    Negocio,
    COUNT(*) AS total_negocio,
    SUM(tarifa) as total_tarifa
FROM GSVNT_ALTAS_GESTOR
WHERE FECHA_INSTALACION >= TO_DATE ('01/06/2025', 'dd/mm/yyyy') 
AND FECHA_INSTALACION < TO_DATE ('01/07/2025', 'dd/mm/yyyy')
GROUP BY regional, negocio
ORDER BY regional, negocio;

-- filtro regional con negocio 1 a N
SELECT distinct negocio from COMGES_SERVICIO_TARIFAS;
SELECT 
    regional,
    Negocio,
    COUNT(*) AS total_negocio,
    SUM(tarifa) as total_tarifa
FROM GSVNT_ALTAS_GESTOR
WHERE FECHA_INSTALACION >= TO_DATE ('01/06/2025', 'dd/mm/yyyy') 
AND FECHA_INSTALACION < TO_DATE ('01/07/2025', 'dd/mm/yyyy')
and negocio IN ('IPTV')
GROUP BY regional, negocio
ORDER BY regional, negocio;

-- filtro regional con negocio 1 a N y regional 1 a N
SELECT distinct negocio from COMGES_SERVICIO_TARIFAS;
SELECT * from GSVNT_ALTAS_INSTANCIAS where NEGOCIO not like ' ';
select distinct canal_venta from GSVNT_ALTAS_INSTANCIAS;

select tarifa, COMBO_PLAY FROM COMGES_SERVICIO_TARIFAS;
SELECT 
    a.regional,
    a.Negocio,
    a.CANAL_VENTA,
    COUNT(*) AS total_negocio,
    SUM(b.tarifa) as total_tarifa
FROM GSVNT_ALTAS_INSTANCIAS a JOIN COMGES_SERVICIO_TARIFAS b ON a.COMBO_PLAY=b.COMBO_PLAY
WHERE a.FECHA_INSTALACION >= TO_DATE ('01/06/2025', 'dd/mm/yyyy') 
AND a.FECHA_INSTALACION < TO_DATE ('01/07/2025', 'dd/mm/yyyy')
and a.regional IN ('02')
and a.NEGOCIO in ('INTERNET FTTH','IPTV')
and a.CANAL_VENTA like 'GESTOR%'
GROUP BY a.regional,a.CANAL_VENTA, a.negocio
ORDER BY a.regional,a.CANAL_VENTA, a.negocio;

-- filtro por descripcion -comboplay - regional 1 a N
SELECT 
    regional,
    DESCRIPCION,
    negocio,
    COUNT(*) AS total_descripcion,
    SUM(tarifa) as total_tarifa
FROM GSVNT_ALTAS_GESTOR
WHERE FECHA_INSTALACION >= TO_DATE ('01/06/2025', 'dd/mm/yyyy') 
AND FECHA_INSTALACION < TO_DATE ('01/07/2025', 'dd/mm/yyyy')
AND regional IN ('BENI') 
AND negocio IN ('INTERNET FTTH')
AND DESCRIPCION IN ('FIBRA - 30','FIBRA 60')
GROUP BY regional, NEGOCIO, DESCRIPCION
ORDER BY regional, NEGOCIO, DESCRIPCION;

-- filtro por descripcion -comboplay 1 a N - regional 1 a N
SELECT 
    regional,
    DESCRIPCION,
    negocio,
    COUNT(*) AS total_descripcion,
    SUM(tarifa) as total_tarifa
FROM GSVNT_ALTAS_GESTOR
WHERE FECHA_INSTALACION >= TO_DATE ('01/06/2025', 'dd/mm/yyyy') 
AND FECHA_INSTALACION < TO_DATE ('01/07/2025', 'dd/mm/yyyy')
and DESCRIPCION in ('FIBRA 60')
AND regional IN ('BENI') 
GROUP BY regional, NEGOCIO, DESCRIPCION
ORDER BY regional, NEGOCIO, DESCRIPCION;

-- filtro por descripcion -comboplay todos
SELECT 
    regional,
    DESCRIPCION,
    negocio,
    COUNT(*) AS total_descripcion,
    SUM(tarifa) as total_tarifa
FROM GSVNT_ALTAS_GESTOR
WHERE FECHA_INSTALACION >= TO_DATE ('01/06/2025', 'dd/mm/yyyy') 
AND FECHA_INSTALACION < TO_DATE ('01/07/2025', 'dd/mm/yyyy')
GROUP BY regional, NEGOCIO, DESCRIPCION
ORDER BY regional, NEGOCIO, DESCRIPCION;

-- filtro por descripcion -comboplay total gana x negocio
select sum(total_tarifa) from (
SELECT 
    regional,
    DESCRIPCION,
    negocio,
    COUNT(*) AS total_descripcion,
    SUM(tarifa) as total_tarifa
FROM GSVNT_ALTAS_GESTOR
WHERE FECHA_INSTALACION >= TO_DATE ('01/06/2025', 'dd/mm/yyyy') 
AND FECHA_INSTALACION < TO_DATE ('01/07/2025', 'dd/mm/yyyy')
GROUP BY regional, NEGOCIO, DESCRIPCION
ORDER BY regional, NEGOCIO, DESCRIPCION);


--lista de gestores por regionales
SELECT GESTOR, DESCRIPCION, NEGOCIO, COUNT(*) AS TOTAL_GESTOR, SUM(TARIFA) AS TOTAL_TARIFA, SUM(TARIFA*0.3) AS TOTAL_COMISION
FROM GSVNT_ALTAS_GESTOR
WHERE FECHA_INSTALACION >= TO_DATE ('01/06/2025', 'dd/mm/yyyy')
AND FECHA_INSTALACION < TO_DATE ('01/07/2025', 'dd/mm/yyyy')
AND REGIONAL IN ('BENI')
GROUP BY GESTOR, DESCRIPCION, NEGOCIO
order by GESTOR, DESCRIPCION, NEGOCIO;

SELECT ges.REGIONAL ,GES.ID_CLIENTE,GES.nombre_completo GESTOR,ALT.CUENTA_DES CUENTA,ALT.NOMBRE_CLIENTE, ALT.INSTANCIA_ftt,ALT.id_INSTANCIA,ALT.INSTANCIA,TAR.DESCRIPCION,TAR.NEGOCIO,ALT.FECHA_INSTALACION_INS FECHA_INSTALACION ,
    TAR.TARIFA,(TAR.TARIFA*0.3) COMISION_ADELANTADA,
    ALT.FECHA_ALTA_INS FECHA_SOLICITUD,
    CASE ALT.COMISIONA WHEN 'NO' THEN 'NO' ELSE 'SI' END CUMPLIO_META, 
    CASE ALT.COMISIONA WHEN 'NO' THEN 0 ELSE (TAR.TARIFA*0.3) END PAGO_COMISION
FROM COMGES_ALTA_SERVICIO ALT, COMGES_SERVICIO_TARIFAS TAR,COMGES_GESTORES GES
WHERE ALT.ID_SERVICIO_TARIFA = TAR.ID_SERVICIO_TARIFA AND TAR.TARIFA>0 
AND GES.ID_CLIENTE not in ('1000','171311487','171064362') --AND GES.ID_CLIENTE='172212794'
AND FECHA_INSTALACION_INS >= TO_DATE ('01/01/2025', 'dd/mm/yyyy') AND FECHA_INSTALACION_INS < TO_DATE ('01/02/2025', 'dd/mm/yyyy') 
and ALT.id_gestor=GES.id_cliente AND GES.FECHA_BAJA IS NULL
ORDER BY ges.REGIONAL,ges.nombre_completo, ALT.FECHA_INSTALACION_INS, ALT.CUENTA_DES, ALT.INSTANCIA;

select * from GSVNT_ALTAS_GESTOR where FECHA_INSTALACION is null;
select count(*) from GSVNT_ALTAS_GESTOR;
select count(*) from GSVNT_ALTAS_INSTANCIAS where FECHA_BAJA is null;

select count(*) from GSVNT_DEUDA_ADELANTO_BAJAS a, GSVNT_ALTAS_GESTOR c
where a.GESTOR=c.GESTOR 
and a.FECHA_INSTALACION >= TO_DATE ('01/06/2025', 'dd/mm/yyyy') 
AND a.FECHA_INSTALACION < TO_DATE ('01/07/2025', 'dd/mm/yyyy');

-- contar altas sin instalacion
SELECT COUNT(*) 
FROM GSVNT_ALTAS_GESTOR 
WHERE FECHA_INSTALACION_INS IS NULL 
AND FECHA_ALTA_INS >= TO_DATE ('01/06/2025', 'dd/mm/yyyy') AND FECHA_ALTA_INS < TO_DATE ('01/07/2025', 'dd/mm/yyyy');