-- Coursework seed for BF-XSY-001 V1.1 from the supplied basic data list.
USE db_vee_erp_wf;
SET NAMES utf8mb4 COLLATE utf8mb4_unicode_ci;

CREATE TEMPORARY TABLE demo_handwash_catalog (
    sku_sn VARCHAR(50) NOT NULL PRIMARY KEY,
    goods_name VARCHAR(128) NOT NULL,
    goods_unit VARCHAR(50) NOT NULL,
    specification VARCHAR(128) NOT NULL,
    buy_price DECIMAL(11,2) NOT NULL,
    retail_price DECIMAL(11,2) NOT NULL,
    opening_stock DECIMAL(30,4) NOT NULL
) DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

INSERT INTO demo_handwash_catalog VALUES
    ('F001-BOM', '索菲雅洗手液-玫瑰香型（完整配方演示）', '瓶', '500ml/瓶', 3.80, 8.50, 1200),
    ('M001', '去离子水', 'L', '纯度99.9%', 2.00, 2.00, 500),
    ('M003', '烷基糖苷（APG）', 'L', '工业级', 12.00, 12.00, 150),
    ('M004', '香精-玫瑰香型', 'L', '日化级', 80.00, 80.00, 30),
    ('M007', '防腐剂-卡松', 'L', '工业级', 50.00, 50.00, 8),
    ('P003', '泵头（按压式）', '个', '28/410规格', 0.30, 0.30, 1000),
    ('P005', '不干胶标签-索菲雅洗手液', '张', '7cm×10cm', 0.08, 0.08, 500);

START TRANSACTION;

INSERT INTO wms_spu (name, goods_unit, goods_sn, spu_sn, is_deleted, tenant_id, dept_id, remark)
SELECT d.goods_name, d.goods_unit, d.sku_sn, d.sku_sn, 0, 1, 1,
       IF(d.sku_sn = 'F001-BOM', 'BF-XSY-001 V1.1 课程演示', '课程演示物料')
FROM demo_handwash_catalog d
WHERE NOT EXISTS (SELECT 1 FROM wms_spu p WHERE p.tenant_id = 1 AND p.goods_sn = d.sku_sn);

INSERT INTO wms_sku (sku_sn, spu_id, goods_name, barcode, specification, buy_price, retail_price, tenant_id)
SELECT d.sku_sn, p.id, p.name, d.sku_sn, d.specification, d.buy_price, d.retail_price, 1
FROM demo_handwash_catalog d
JOIN wms_spu p ON p.tenant_id = 1 AND p.goods_sn = d.sku_sn
WHERE NOT EXISTS (SELECT 1 FROM wms_sku s WHERE s.tenant_id = 1 AND s.sku_sn = d.sku_sn);

INSERT INTO wms_stockpile
    (storehouse_id, storehouse_name, spu_id, goods_sn, goods_name, goods_unit, sku_sn, barcode, specification, stock, tenant_id)
SELECT h.id, h.name, p.id, p.goods_sn, p.name, p.goods_unit, s.sku_sn, s.barcode, s.specification, d.opening_stock, 1
FROM demo_handwash_catalog d
JOIN wms_sku s ON s.sku_sn = d.sku_sn AND s.tenant_id = 1
JOIN wms_spu p ON p.id = s.spu_id
JOIN maindata_storehouse h ON h.id = 1 AND h.tenant_id = 1
WHERE NOT EXISTS (SELECT 1 FROM wms_stockpile stock WHERE stock.storehouse_id = h.id AND stock.sku_sn = s.sku_sn);

INSERT INTO wms_product_config (spu_id, sku_sn, specification, goods_unit, tenant_id, dept_id)
SELECT s.spu_id, s.sku_sn, s.specification, p.goods_unit, 1, 1
FROM wms_sku s JOIN wms_spu p ON p.id = s.spu_id
WHERE s.tenant_id = 1 AND s.sku_sn = 'F001-BOM'
  AND NOT EXISTS (SELECT 1 FROM wms_product_config c WHERE c.sku_sn = s.sku_sn);

INSERT INTO wms_product_config_item (config_id, spu_id, sku_sn, specification, goods_unit, quantity, technology, tenant_id)
SELECT c.id, s.spu_id, s.sku_sn, s.specification, p.goods_unit, recipe.quantity, recipe.technology, 1
FROM (
    SELECT 'M001' AS sku_sn, 0.455 AS quantity, '基液' AS technology
    UNION ALL SELECT 'M003', 0.035, '表面活性剂'
    UNION ALL SELECT 'M004', 0.008, '增香'
    UNION ALL SELECT 'M007', 0.002, '防腐'
    UNION ALL SELECT 'P001', 1, '灌装'
    UNION ALL SELECT 'P003', 1, '封盖'
    UNION ALL SELECT 'P005', 1, '贴标'
) recipe
JOIN wms_sku s ON s.tenant_id = 1 AND s.sku_sn = recipe.sku_sn
JOIN wms_spu p ON p.id = s.spu_id
JOIN wms_product_config c ON c.tenant_id = 1 AND c.sku_sn = 'F001-BOM'
WHERE NOT EXISTS (
    SELECT 1 FROM wms_product_config_item i WHERE i.config_id = c.id AND i.sku_sn = s.sku_sn
);

COMMIT;
DROP TEMPORARY TABLE demo_handwash_catalog;
