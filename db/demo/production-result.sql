-- Run only in a local development database. This creates a quality-check fixture.
USE db_vee_erp_wf;
SET NAMES utf8mb4;

INSERT INTO wms_product_plan
    (order_sn, producer_id, producer, plan_time, status, tenant_id, dept_id, inbound_status, outbound_status, sort_by, remark)
SELECT 'DEMO-C-QC-01', u.id, u.real_name, NOW(), 30, u.tenant_id, u.dept_id, 0, 1, 99, '质检独立验证'
FROM sys_user u
WHERE u.user_name = 'superadmin' AND u.tenant_id = 1
  AND NOT EXISTS (SELECT 1 FROM wms_product_plan WHERE order_sn = 'DEMO-C-QC-01' AND tenant_id = 1);

INSERT INTO wms_product_plan_item
    (plan_id, order_sn, spu_id, goods_unit, sku_sn, specification, price, quantity, tenant_id, inbound_quantity)
SELECT p.id, p.order_sn, s.spu_id, a.goods_unit, s.sku_sn, s.specification, s.retail_price, 5000, p.tenant_id, 0
FROM wms_product_plan p
JOIN wms_sku s ON s.sku_sn = 'F001' AND s.tenant_id = p.tenant_id
JOIN wms_spu a ON a.id = s.spu_id
WHERE p.order_sn = 'DEMO-C-QC-01' AND p.tenant_id = 1
  AND NOT EXISTS (SELECT 1 FROM wms_product_plan_item WHERE plan_id = p.id AND sku_sn = s.sku_sn);
