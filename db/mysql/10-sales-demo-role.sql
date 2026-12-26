USE db_vee_erp_wf;
SET NAMES utf8mb4;

-- A 同学：销售演示角色权限补齐
-- 销售单出库（发出发货申请）需要 SALESORDER_OUTBOUND 权限，
-- 原库只把它授给了销售经理和仓管员，销售员登录后订单详情里看不到「出库」按钮。
-- 这里按角色名 + 权限码关联，不依赖固定的自增 id；
-- sys_role_menu 没有 (role_id, menu_id) 唯一约束，所以用 NOT EXISTS 保证重复执行不会重复插入。

INSERT INTO sys_role_menu (role_id, menu_id, tenant_id)
SELECT r.id, m.id, r.tenant_id
FROM sys_role r
JOIN sys_menu m ON m.permission = 'SALESORDER_OUTBOUND' AND m.type = 2
WHERE r.name = '销售人员'
  AND NOT EXISTS (
      SELECT 1 FROM sys_role_menu rm WHERE rm.role_id = r.id AND rm.menu_id = m.id
  );
