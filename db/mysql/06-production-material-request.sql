USE db_vee_erp_wf;
SET NAMES utf8mb4;

INSERT INTO sys_dict_detail (label, value, sort_by, dict_id, tenant_id)
SELECT '领料待仓库确认', '25', 25, d.id, d.tenant_id
FROM sys_dict d
WHERE d.name = 'productPlan_status'
  AND NOT EXISTS (SELECT 1 FROM sys_dict_detail dd WHERE dd.dict_id = d.id AND dd.value = '25');
