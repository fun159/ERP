USE db_vee_erp_wf;
SET NAMES utf8mb4;

START TRANSACTION;

-- Reuse the regular handwash category so both goods have the same catalog visibility.
SET @handwash_category_id = (
    SELECT c.id
    FROM wms_spu p
    JOIN maindata_category c ON c.id = p.category_id AND c.tenant_id = p.tenant_id
    WHERE p.tenant_id = 1 AND p.goods_sn = 'F001' AND p.is_deleted = 0 AND c.is_deleted = 0
    ORDER BY p.id
    LIMIT 1
);
SET @handwash_demo_category_id = (
    SELECT MIN(id) FROM maindata_category
    WHERE tenant_id = 1 AND code = 'ERP-TEAM-DEMO-FG' AND is_deleted = 0
);

-- The baseline demo database has no product categories. Give the demo SKU a public category there.
INSERT INTO maindata_category (code, pid, name, is_deleted, tenant_id, dept_id, is_public)
SELECT 'ERP-TEAM-DEMO-FG', 0, '实训成品', 0, 1, '1', 1
WHERE @handwash_category_id IS NULL AND @handwash_demo_category_id IS NULL
  AND EXISTS (
      SELECT 1 FROM wms_spu
      WHERE tenant_id = 1 AND goods_sn = 'F001-BOM' AND is_deleted = 0 AND category_id IS NULL
  );

SET @handwash_category_id = COALESCE(@handwash_category_id, (
    SELECT MIN(id) FROM maindata_category
    WHERE tenant_id = 1 AND code = 'ERP-TEAM-DEMO-FG' AND is_deleted = 0
));

UPDATE wms_spu p
JOIN maindata_category c ON c.id = @handwash_category_id AND c.tenant_id = p.tenant_id
SET p.category_id = c.id, p.category_name = c.name, p.update_time = CURRENT_TIMESTAMP
WHERE p.tenant_id = 1 AND p.goods_sn = 'F001-BOM' AND p.is_deleted = 0 AND p.category_id IS NULL;

COMMIT;
