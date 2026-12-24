-- 菜单SQL
INSERT INTO `sys_menu` (`pid`, `is_frame`, `name`, `component`, `component_name`, `path`, `sort_by`, `icon`, `cache`, `hidden`, `permission`, `type`, `create_time`, `update_time`, `create_user_name`, `update_user_name`)
    VALUES (0, 0, '${tableNameCn}管理', '${moduleName}/${changeClassName}/index', '${className}', '${changeClassName}', 2, '', 0, 0, '${upperClassName}_SELECT', 1, '${currentTime}', '${currentTime}', 'superadmin', 'superadmin');



-- 按钮父菜单ID
set @parentId = @@identity;

-- 菜单对应按钮SQL
INSERT INTO `sys_menu` (`pid`, `is_frame`, `name`, `component`, `component_name`, `path`, `sort_by`, `icon`, `cache`, `hidden`, `permission`, `type`, `create_time`, `update_time`, `create_user_name`, `update_user_name`)
    SELECT @parentId, 0, '查询', NULL, '-', NULL, 1, NULL, 0, 0, '${upperClassName}_SELECT', 2, '${currentTime}', '${currentTime}', 'superadmin', 'superadmin';
set @selectMenuId = @@identity;
<#if dialogOrTab == 'dialog'>
INSERT INTO `sys_menu` (`pid`, `is_frame`, `name`, `component`, `component_name`, `path`, `sort_by`, `icon`, `cache`, `hidden`, `permission`, `type`, `create_time`, `update_time`, `create_user_name`, `update_user_name`)
    SELECT @parentId, 0, '新增', NULL, '-', NULL, 2, NULL, 0, 0, '${upperClassName}_ADD', 2, '${currentTime}', '${currentTime}', 'superadmin', 'superadmin';
<#else>
INSERT INTO `sys_menu` (`pid`, `is_frame`, `name`, `component`, `component_name`, `path`, `sort_by`, `icon`, `cache`, `hidden`, `permission`, `type`, `create_time`, `update_time`, `create_user_name`, `update_user_name`)
    SELECT @parentId, 0, '新增', '${moduleName}/${changeClassName}/info', '${className}Info', '${changeClassName}Info', 2, NULL, 0, 0, '${upperClassName}_ADD', 2, '${currentTime}', '${currentTime}', 'superadmin', 'superadmin';
</#if>
set @addMenuId = @@identity;
INSERT INTO `sys_menu` (`pid`, `is_frame`, `name`, `component`, `component_name`, `path`, `sort_by`, `icon`, `cache`, `hidden`, `permission`, `type`, `create_time`, `update_time`, `create_user_name`, `update_user_name`)
    SELECT @parentId, 0, '修改', NULL, '-', NULL, 3, NULL, 0, 0, '${upperClassName}_EDIT', 2, '${currentTime}', '${currentTime}', 'superadmin', 'superadmin';
set @editMenuId = @@identity;
INSERT INTO `sys_menu` (`pid`, `is_frame`, `name`, `component`, `component_name`, `path`, `sort_by`, `icon`, `cache`, `hidden`, `permission`, `type`, `create_time`, `update_time`, `create_user_name`, `update_user_name`)
    SELECT @parentId, 0, '删除', NULL, '-', NULL, 4, NULL, 0, 0, '${upperClassName}_DELETE', 2, '${currentTime}', '${currentTime}', 'superadmin', 'superadmin';
set @deleteMenuId = @@identity;

-- 配置超级管理员角色菜单权限
INSERT INTO `sys_role_menu` (`role_id`, `menu_id`, `tenant_id`)
    SELECT 1, @parentId, 1;

INSERT INTO `sys_role_menu` (`role_id`, `menu_id`, `tenant_id`)
SELECT 1, @selectMenuId, 1;

INSERT INTO `sys_role_menu` (`role_id`, `menu_id`, `tenant_id`)
SELECT 1, @addMenuId, 1;

INSERT INTO `sys_role_menu` (`role_id`, `menu_id`, `tenant_id`)
SELECT 1, @editMenuId, 1;

INSERT INTO `sys_role_menu` (`role_id`, `menu_id`, `tenant_id`)
SELECT 1, @deleteMenuId, 1;