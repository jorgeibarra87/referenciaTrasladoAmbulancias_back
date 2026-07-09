-- ============================================================
-- SCRIPT DE MIGRACIÓN COMPLETO
-- ============================================================
-- PROPÓSITO:
--   Ejecutar DESPUÉS de restaurar el backup viejo (.dump original)
--   sobre una base vacía.
--
-- ORDEN CORRECTO:
--   1. DROP SCHEMA public CASCADE; CREATE SCHEMA public;
--   2. pg_restore -d db_referencia -U postgres backup.dump
--   3. psql -d db_referencia -U postgres -f migracion_catalogos.sql
--   4. Iniciar Spring Boot
-- ============================================================

BEGIN;

-- ============================================================
-- 1. CATÁLOGOS
-- ============================================================
CREATE TABLE IF NOT EXISTS cat_tipo_traslado (
    ID SERIAL PRIMARY KEY,
    CODIGO VARCHAR(10) NOT NULL UNIQUE,
    NOMBRE VARCHAR(100)
);

CREATE TABLE IF NOT EXISTS cat_archivo (
    ID SERIAL PRIMARY KEY,
    CODIGO VARCHAR(50) NOT NULL UNIQUE,
    NOMBRE VARCHAR(100)
);

CREATE TABLE IF NOT EXISTS cat_auxiliar_referencia (
    ID SERIAL PRIMARY KEY,
    NOMBRE VARCHAR(255) NOT NULL UNIQUE
);

CREATE TABLE IF NOT EXISTS cat_auxiliar_ambulancia (
    ID SERIAL PRIMARY KEY,
    NOMBRE VARCHAR(255) NOT NULL UNIQUE
);

-- ============================================================
-- 2. DATOS DE CATÁLOGOS
-- ============================================================
INSERT INTO cat_tipo_traslado (CODIGO, NOMBRE) VALUES
    ('TBS', 'Traslado Básico Simple'),
    ('TBR', 'Traslado Básico con Referencia'),
    ('TMS', 'Traslado Medicalizado Simple'),
    ('TMR', 'Traslado Medicalizado con Referencia')
ON CONFLICT (CODIGO) DO NOTHING;

INSERT INTO cat_archivo (CODIGO, NOMBRE) VALUES
    ('REFERENCIA_Y_SOLICITUDES', 'Referencia y Solicitudes'),
    ('CONSULTAR_ARCHIVOS_ADJUNTOS', 'Consultar Archivos Adjuntos')
ON CONFLICT (CODIGO) DO NOTHING;

INSERT INTO cat_auxiliar_referencia (NOMBRE) VALUES
    ('MAILY BASTIDAS'),
    ('PAOLA ORTIZ'),
    ('DANIELA GALINDO'),
    ('XIMENA ORDOÑEZ'),
    ('SANDRA MORCILLO'),
    ('ALEXIS HOYOS'),
    ('ADRIANA MANCHOLA'),
    ('VIVIANA RUBIO'),
    ('DEIVY CASTILLO')
ON CONFLICT (NOMBRE) DO NOTHING;

INSERT INTO cat_auxiliar_ambulancia (NOMBRE) VALUES
    ('MAURICIO MACIAS'),
    ('STEVEN SARRIA'),
    ('NATALIA BASTIDAS'),
    ('VIVIANA SANCHEZ'),
    ('LORENA RIVERA'),
    ('YENNY CAMAYO COMETA')
ON CONFLICT (NOMBRE) DO NOTHING;

-- ============================================================
-- 3. AGREGAR COLUMNAS FALTANTES A TABLAS EXISTENTES
-- ============================================================

-- 3a. Traslado: columnas FK para catálogos
ALTER TABLE traslado
    ADD COLUMN IF NOT EXISTS ID_TIPO_TRASLADO INT,
    ADD COLUMN IF NOT EXISTS ID_ARCHIVO INT,
    ADD COLUMN IF NOT EXISTS ID_AUXILIAR_REFERENCIA INT,
    ADD COLUMN IF NOT EXISTS ID_AUXILIAR_AMBULANCIA INT;

-- 3b. Facturacion: columnas faltantes (no estaban en el dump viejo)
ALTER TABLE facturacion
    ADD COLUMN IF NOT EXISTS FECHA_PREFACTURA TIMESTAMP;
ALTER TABLE facturacion
    ADD COLUMN IF NOT EXISTS PREFACTURA VARCHAR(255);

-- ============================================================
-- 4. MIGRAR DATOS: viejo texto -> nuevo FK
-- ============================================================
UPDATE traslado t
SET ID_TIPO_TRASLADO = c.ID
FROM cat_tipo_traslado c
WHERE c.CODIGO = t.TIPO_TRASLADO
  AND t.ID_TIPO_TRASLADO IS NULL;

UPDATE traslado t
SET ID_ARCHIVO = c.ID
FROM cat_archivo c
WHERE c.CODIGO = t.ARCHIVO
  AND t.ID_ARCHIVO IS NULL;

UPDATE traslado t
SET ID_AUXILIAR_REFERENCIA = c.ID
FROM cat_auxiliar_referencia c
WHERE c.NOMBRE = t.AUXILIAR_REFERENCIA
  AND t.ID_AUXILIAR_REFERENCIA IS NULL;

UPDATE traslado t
SET ID_AUXILIAR_AMBULANCIA = c.ID
FROM cat_auxiliar_ambulancia c
WHERE c.NOMBRE = t.AUXILIAR_AMBULANCIA
  AND t.ID_AUXILIAR_AMBULANCIA IS NULL;

-- 4b. Asignar valores por defecto a columnas nuevas de facturacion
UPDATE facturacion SET FECHA_PREFACTURA = FECHA_FACTURA WHERE FECHA_PREFACTURA IS NULL;
UPDATE facturacion SET PREFACTURA = FACTURA WHERE PREFACTURA IS NULL;

-- ============================================================
-- 5. RESTRICCIONES NOT NULL
-- ============================================================
ALTER TABLE traslado
    ALTER COLUMN ID_TIPO_TRASLADO SET NOT NULL,
    ALTER COLUMN ID_ARCHIVO SET NOT NULL;

ALTER TABLE facturacion
    ALTER COLUMN FECHA_PREFACTURA SET NOT NULL,
    ALTER COLUMN PREFACTURA SET NOT NULL;

-- ============================================================
-- 6. FK CONSTRAINTS (eliminar viejas si existen, crear nuevas)
-- ============================================================
ALTER TABLE traslado DROP CONSTRAINT IF EXISTS fk_traslado_tipo_traslado;
ALTER TABLE traslado DROP CONSTRAINT IF EXISTS fk_traslado_archivo;
ALTER TABLE traslado DROP CONSTRAINT IF EXISTS fk_traslado_aux_ref;
ALTER TABLE traslado DROP CONSTRAINT IF EXISTS fk_traslado_aux_amb;

ALTER TABLE traslado
    ADD CONSTRAINT fk_traslado_tipo_traslado FOREIGN KEY (ID_TIPO_TRASLADO) REFERENCES cat_tipo_traslado(ID),
    ADD CONSTRAINT fk_traslado_archivo FOREIGN KEY (ID_ARCHIVO) REFERENCES cat_archivo(ID),
    ADD CONSTRAINT fk_traslado_aux_ref FOREIGN KEY (ID_AUXILIAR_REFERENCIA) REFERENCES cat_auxiliar_referencia(ID),
    ADD CONSTRAINT fk_traslado_aux_amb FOREIGN KEY (ID_AUXILIAR_AMBULANCIA) REFERENCES cat_auxiliar_ambulancia(ID);

-- ============================================================
-- 7. ELIMINAR CHECK CONSTRAINTS VIEJOS
-- ============================================================
ALTER TABLE traslado DROP CONSTRAINT IF EXISTS traslado_tipo_traslado_check;
ALTER TABLE traslado DROP CONSTRAINT IF EXISTS traslado_archivo_check;

COMMIT;
