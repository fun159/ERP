USE db_vee_erp_wf;
SET NAMES utf8mb4;

INSERT INTO sys_tenant (id, code, name, is_deleted) VALUES (1, 'ERP-TEAM', '新艺实训租户', 0);
INSERT INTO sys_dept (id, code, pid, name, level, sort_by, is_deleted, tenant_id)
VALUES (1, 'ERP-TEAM', 0, '实训小组', 1, 1, 0, 1);
INSERT INTO sys_user (id, dept_id, user_name, password, real_name, is_enabled, sort_by, tenant_id)
VALUES (1, 1, 'superadmin', SHA2('ErpTeamDemo!2026', 256), '实训管理员', 1, 1, 1);
INSERT INTO sys_role (id, name, tenant_id, is_publish, level, is_readonly)
VALUES (1, '实训管理员', 1, 1, 1, 0);
INSERT INTO sys_role_user (user_id, role_id, tenant_id) VALUES (1, 1, 1);
INSERT INTO sys_role_menu (role_id, menu_id) SELECT 1, id FROM sys_menu;
INSERT INTO sys_tenant_menu (tenant_id, menu_id) SELECT 1, id FROM sys_menu;

INSERT INTO maindata_storehouse (id, name, status, is_deleted, tenant_id, dept_id)
VALUES (1, '实训仓', 1, 0, 1, 1);
INSERT INTO wms_spu (id, name, goods_unit, goods_sn, spu_sn, is_deleted, tenant_id, dept_id)
VALUES (1, '索菲雅洗手液-玫瑰香型', '瓶', 'F001', 'F001', 0, 1, 1),
       (2, 'PET塑料瓶（500ml）', '个', 'P001', 'P001', 0, 1, 1);
INSERT INTO wms_sku (sku_sn, spu_id, goods_name, barcode, specification, buy_price, retail_price, tenant_id)
VALUES ('F001', 1, '索菲雅洗手液-玫瑰香型', 'F001', '500ml/瓶', 3.80, 8.50, 1),
       ('P001', 2, 'PET塑料瓶（500ml）', 'P001', '500ml透明', 0.50, 0.50, 1);
INSERT INTO wms_stockpile
    (storehouse_id, storehouse_name, spu_id, goods_sn, goods_name, goods_unit, sku_sn, barcode, specification, stock, tenant_id)
VALUES (1, '实训仓', 2, 'P001', 'PET塑料瓶（500ml）', '个', 'P001', 'P001', '500ml透明', 1000, 1);
INSERT INTO wms_product_config (id, spu_id, sku_sn, specification, goods_unit, tenant_id, dept_id)
VALUES (1, 1, 'F001', '500ml/瓶', '瓶', 1, 1);
INSERT INTO wms_product_config_item (config_id, spu_id, sku_sn, specification, goods_unit, quantity, technology, tenant_id)
VALUES (1, 2, 'P001', '500ml透明', '个', 1, '灌装', 1);
