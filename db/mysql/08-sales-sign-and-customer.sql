USE db_vee_erp_wf;
SET NAMES utf8mb4;

-- A 同学：销售单签收结单
-- 出库由仓库确认后，销售员签收，订单置为完成；签收人与签收时间留痕
ALTER TABLE wms_sales_order
    ADD COLUMN sign_time DATETIME NULL DEFAULT NULL COMMENT '签收时间',
    ADD COLUMN sign_user_name VARCHAR(50) NULL DEFAULT NULL COMMENT '签收人';

-- 客户档案：按《基础数据清单》补入演示客户，已存在同名客户时跳过
INSERT INTO maindata_customer (name, contact_people, phone, address, level, type, account_period, status, is_deleted, sort_by, tenant_id, dept_id)
SELECT '索菲雅日化有限公司', '王经理', '020-8888-1001', '广州市天河区天河路123号', 4, 0, 30, 1, 0, 1, 1, 1
WHERE NOT EXISTS (SELECT 1 FROM maindata_customer WHERE name = '索菲雅日化有限公司' AND is_deleted = 0);

INSERT INTO maindata_customer (name, contact_people, phone, address, level, type, account_period, status, is_deleted, sort_by, tenant_id, dept_id)
SELECT 'DAX化工贸易公司', '李总', '0755-8888-2001', '深圳市南山区科技园南路456号', 3, 0, 60, 1, 0, 2, 1, 1
WHERE NOT EXISTS (SELECT 1 FROM maindata_customer WHERE name = 'DAX化工贸易公司' AND is_deleted = 0);

INSERT INTO maindata_customer (name, contact_people, phone, address, level, type, account_period, status, is_deleted, sort_by, tenant_id, dept_id)
SELECT '美洁日用品连锁', '张采购', '021-8888-3001', '上海市浦东新区张江路789号', 2, 0, 30, 1, 0, 3, 1, 1
WHERE NOT EXISTS (SELECT 1 FROM maindata_customer WHERE name = '美洁日用品连锁' AND is_deleted = 0);

INSERT INTO maindata_customer (name, contact_people, phone, address, level, type, account_period, status, is_deleted, sort_by, tenant_id, dept_id)
SELECT '清洁大师商贸', '刘主管', '0571-8888-4001', '杭州市西湖区文一路321号', 2, 0, 0, 1, 0, 4, 1, 1
WHERE NOT EXISTS (SELECT 1 FROM maindata_customer WHERE name = '清洁大师商贸' AND is_deleted = 0);

INSERT INTO maindata_customer (name, contact_people, phone, address, level, type, account_period, status, is_deleted, sort_by, tenant_id, dept_id)
SELECT '绿色家园生活馆', '陈老板', '0755-8888-5001', '深圳市福田区华强北路654号', 1, 0, 0, 1, 0, 5, 1, 1
WHERE NOT EXISTS (SELECT 1 FROM maindata_customer WHERE name = '绿色家园生活馆' AND is_deleted = 0);
