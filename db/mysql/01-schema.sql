CREATE DATABASE /*!32312 IF NOT EXISTS*/ `db_vee_erp_wf` /*!40100 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci */;

USE `db_vee_erp_wf`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `contract_contract` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `contract_sn` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '合同编号',
  `name` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '合同名称',
  `type` tinyint(4) DEFAULT NULL COMMENT '合同类别',
  `total_amount` decimal(11,2) DEFAULT '0.00' COMMENT '合同总金额',
  `payed_amount` decimal(11,2) DEFAULT '0.00' COMMENT '已收款金额',
  `should_pay_amount` decimal(11,2) DEFAULT '0.00' COMMENT '未收款金额',
  `dept_id` bigint(20) DEFAULT NULL COMMENT '负责部门id',
  `dept_name` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '负责部门名称',
  `user_id` bigint(20) DEFAULT NULL COMMENT '负责人id',
  `user_name` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '负责人',
  `partya` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '合同甲方',
  `partyb` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '合同乙方',
  `partya_manager` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '甲方负责人',
  `partya_phone` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '甲方联系电话',
  `partyb_manager` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '乙方负责人',
  `partyb_phome` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '乙方联系电话',
  `receive_deadline` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '收款期限',
  `sign_time` datetime DEFAULT NULL COMMENT '签定时间',
  `contract_content` longtext COLLATE utf8mb4_unicode_ci COMMENT '合同内容',
  `phone` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '联系电话',
  `status` tinyint(4) DEFAULT NULL COMMENT '状态',
  `first_pinyin` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '首字母拼音',
  `full_pinyin` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '全拼音',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_user_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '创建人',
  `update_user_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '更新人',
  `tenant_id` bigint(20) DEFAULT NULL COMMENT '租户id',
  `dept_id2` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '创建部门',
  `sales_order_sn` varchar(64) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '销售单号',
  `final_user_name` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '最终用户',
  `sales_or_purchase` tinyint(4) DEFAULT '0' COMMENT '销售/采购（0：销售，1：采购）',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=43 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='合同';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `contract_contract_pay_plan` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `contract_id` bigint(20) DEFAULT NULL COMMENT '合同id',
  `contract_sn` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '合同编号',
  `name` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '计划名称',
  `settlement_rate` decimal(30,4) DEFAULT NULL COMMENT '结算比例',
  `settlement_amount` decimal(11,2) DEFAULT NULL COMMENT '结算金额',
  `pay_type` tinyint(4) DEFAULT NULL COMMENT '收付方式(0：收款，1：付款)',
  `settlement_time` datetime DEFAULT NULL COMMENT '结算日期',
  `settlement_type` tinyint(4) DEFAULT NULL COMMENT '结算方式（0：现金，1：银行卡）',
  `sort_by` int(11) DEFAULT NULL COMMENT '排序',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_user_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '创建人',
  `update_user_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '更新人',
  `tenant_id` bigint(20) DEFAULT NULL COMMENT '租户id',
  `status` tinyint(4) DEFAULT '0' COMMENT '状态（0：未收款，1：已收款）',
  `received_amount` decimal(30,4) DEFAULT '0.0000' COMMENT '已收款金额',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=79 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='合同结算计划';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `contract_contract_receipt` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `contract_id` bigint(20) DEFAULT NULL COMMENT '合同id',
  `contract_sn` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '合同编号',
  `receive_amount` decimal(11,2) DEFAULT NULL COMMENT '本次收款金额',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_user_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '创建人',
  `update_user_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '更新人',
  `tenant_id` bigint(20) DEFAULT NULL COMMENT '租户id',
  `contract_pay_plan_id` bigint(20) DEFAULT NULL COMMENT '收款计划id',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=61 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='合同收款';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `contract_contract_rent` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `contract_id` bigint(20) DEFAULT NULL COMMENT '合同id',
  `contract_name` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '合同名称',
  `year` int(11) DEFAULT NULL COMMENT '年份',
  `month` int(11) DEFAULT NULL COMMENT '月份',
  `name` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '名称',
  `rent_amount` decimal(30,4) DEFAULT NULL COMMENT '租金',
  `warter_fee` decimal(30,4) DEFAULT NULL COMMENT '水费',
  `electricity_fee` decimal(30,4) DEFAULT NULL COMMENT '电费',
  `pay_time` datetime DEFAULT NULL COMMENT '日期',
  `remark` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '备注',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_user_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '创建人',
  `update_user_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '更新人',
  `tenant_id` bigint(20) DEFAULT NULL COMMENT '租户id',
  `hot_water_fee` decimal(30,4) DEFAULT NULL COMMENT '热水费',
  `tax_fee` decimal(30,4) DEFAULT NULL COMMENT '税费',
  `manager_fee` decimal(30,4) DEFAULT NULL COMMENT '物业管理费',
  `other_fee` decimal(30,4) DEFAULT NULL COMMENT '其他费用',
  `total` decimal(30,4) DEFAULT NULL COMMENT '合计',
  `pay_status` int(11) DEFAULT '0' COMMENT '收款状态（0：未收款，1：已收款）',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=32 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='租金管理';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `demo_demo` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `name` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '名称',
  `contact_people` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '联络人',
  `status` tinyint(4) DEFAULT NULL COMMENT '状态(0：草稿，1：正式)',
  `img_url` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '单图',
  `img_url_list` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '列表图',
  `remark` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '备注',
  `product_date` datetime DEFAULT NULL COMMENT '生产日期',
  `quantity` int(11) DEFAULT NULL COMMENT '数量',
  `price` decimal(11,2) DEFAULT NULL COMMENT '价格',
  `type` tinyint(4) DEFAULT NULL COMMENT '类型（0：最终客户，1：中间商，2：外贸公司）',
  `sort_by` int(11) DEFAULT NULL COMMENT '排序',
  `content` longtext COLLATE utf8mb4_unicode_ci COMMENT '文章内容',
  `is_deleted` tinyint(4) DEFAULT '0' COMMENT '是否删除',
  `first_pinyin` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '首字母拼音',
  `full_pinyin` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '全拼音',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_user_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '创建人',
  `update_user_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '更新人',
  `tenant_id` bigint(20) DEFAULT NULL COMMENT '租户id',
  `dept_id` bigint(128) DEFAULT NULL COMMENT '创建部门',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='生成案例';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `demo_demo_copy` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `name` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '名称',
  `contact_people` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '联络人',
  `status` tinyint(4) DEFAULT NULL COMMENT '状态(0：草稿，1：正式)',
  `img_url` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '单图',
  `img_url_list` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '列表图',
  `remark` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '备注',
  `product_date` datetime DEFAULT NULL COMMENT '生产日期',
  `quantity` int(11) DEFAULT NULL COMMENT '数量',
  `price` decimal(11,2) DEFAULT NULL COMMENT '价格',
  `type` tinyint(4) DEFAULT NULL COMMENT '类型（0：最终客户，1：中间商，2：外贸公司）',
  `sort_by` int(11) DEFAULT NULL COMMENT '排序',
  `content` longtext COLLATE utf8mb4_unicode_ci COMMENT '文章内容',
  `is_deleted` tinyint(4) DEFAULT '0' COMMENT '是否删除',
  `first_pinyin` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '首字母拼音',
  `full_pinyin` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '全拼音',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_user_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '创建人',
  `update_user_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '更新人',
  `tenant_id` bigint(20) DEFAULT NULL COMMENT '租户id',
  `dept_id` bigint(128) DEFAULT NULL COMMENT '创建部门',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='生成案例';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `maindata_brand` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `name` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '名称',
  `sort_by` int(11) DEFAULT NULL COMMENT '排序',
  `is_deleted` tinyint(4) DEFAULT '0' COMMENT '是否删除',
  `first_pinyin` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '首字母拼音',
  `full_pinyin` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '全拼音',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_user_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '创建人',
  `update_user_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '更新人',
  `tenant_id` bigint(20) DEFAULT NULL COMMENT '租户id',
  `dept_id` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '创建部门',
  `img_url` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '品牌图片',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=32 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='品牌';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `maindata_capital_account` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `name` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '名称',
  `balance` decimal(11,2) DEFAULT '0.00' COMMENT '余额',
  `type` tinyint(4) DEFAULT NULL COMMENT '类型（1：微信，2：支付宝，3：银行卡，4：现金）',
  `inital_balance` decimal(11,2) DEFAULT '0.00' COMMENT '期初余额',
  `card_no` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '银行卡号',
  `card_name` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '开户名称',
  `card_bank` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '开户行',
  `sort_by` int(11) DEFAULT NULL COMMENT '排序',
  `is_deleted` tinyint(4) DEFAULT '0' COMMENT '是否删除',
  `first_pinyin` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '首字母拼音',
  `full_pinyin` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '全拼音',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_user_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '创建人',
  `update_user_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '更新人',
  `tenant_id` bigint(20) DEFAULT NULL COMMENT '租户id',
  `dept_id` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '创建部门',
  `currency_type_id` bigint(20) DEFAULT NULL COMMENT '币种id',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=23 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='资金账户';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `maindata_capital_account_log` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `account_id` bigint(20) DEFAULT NULL COMMENT '账户id',
  `account_name` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '账户名称',
  `account_type` tinyint(4) DEFAULT NULL COMMENT '账户类型',
  `change_amount` decimal(11,2) DEFAULT NULL COMMENT '变更金额',
  `balance` decimal(11,2) DEFAULT NULL COMMENT '变更后余额',
  `operate_type` tinyint(4) DEFAULT NULL COMMENT '增加_减少',
  `operate_time` datetime DEFAULT NULL COMMENT '操作时间',
  `relate_id` bigint(20) DEFAULT NULL COMMENT '关联单据id',
  `remark` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '备注',
  `tenant_id` bigint(20) DEFAULT NULL COMMENT '租户id',
  `dept_id` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '创建部门',
  `currency_type_id` bigint(20) DEFAULT NULL COMMENT '币种id',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=118 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='资金变更日志';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `maindata_category` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `code` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '编码',
  `pid` bigint(20) DEFAULT '0' COMMENT '父id',
  `name` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '名称',
  `is_deleted` tinyint(4) DEFAULT '0' COMMENT '是否删除',
  `first_pinyin` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '首字母拼音',
  `full_pinyin` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '全拼音',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_user_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '创建人',
  `update_user_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '更新人',
  `tenant_id` bigint(20) DEFAULT NULL COMMENT '租户id',
  `dept_id` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '创建部门',
  `is_public` tinyint(4) DEFAULT '1' COMMENT '是否公共类目（1：是，0：否）',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=68 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='类目';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `maindata_company` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `name` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '公司名称',
  `logo` varchar(1024) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT 'logo',
  `phone` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '电话',
  `fax` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '传真',
  `weixin` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '微信',
  `email` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '邮箱',
  `website` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '网址',
  `address` varchar(512) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '地址',
  `remark` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '备注',
  `sort_by` int(11) DEFAULT NULL COMMENT '排序',
  `is_deleted` tinyint(4) DEFAULT '0' COMMENT '是否删除',
  `first_pinyin` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '首字母拼音',
  `full_pinyin` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '全拼音',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_user_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '创建人',
  `update_user_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '更新人',
  `tenant_id` bigint(20) DEFAULT NULL COMMENT '租户id',
  `dept_id` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '创建部门',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=7 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='公司';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `maindata_currency_type` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `name` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '名称',
  `currency_type` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '货币简写（如：CNY）',
  `currency_flag` varchar(64) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '币种标记',
  `is_default` tinyint(4) DEFAULT '0' COMMENT '是否默认币种',
  `sort_by` int(11) DEFAULT NULL COMMENT '排序',
  `is_deleted` tinyint(4) DEFAULT '0' COMMENT '是否删除',
  `first_pinyin` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '首字母拼音',
  `full_pinyin` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '全拼音',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_user_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '创建人',
  `update_user_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '更新人',
  `tenant_id` bigint(20) DEFAULT NULL COMMENT '租户id',
  `dept_id` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '创建部门',
  `exchangerate` decimal(30,10) DEFAULT NULL COMMENT '汇率',
  PRIMARY KEY (`id`),
  UNIQUE KEY `maindata_currency_type_currency_type_uindex` (`currency_type`)
) ENGINE=InnoDB AUTO_INCREMENT=20 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='币种';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `maindata_customer` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `name` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '名称',
  `contact_people` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '联络人',
  `phone` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '电话',
  `weixin` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '微信',
  `email` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '邮箱',
  `website` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '网址',
  `credit_amount` decimal(11,2) DEFAULT NULL COMMENT '授信额',
  `account_period` int(11) DEFAULT '30' COMMENT '数期',
  `address` varchar(512) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '地址',
  `status` tinyint(4) DEFAULT NULL COMMENT '状态(0:禁用，1：启用)',
  `remark` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '备注',
  `level` tinyint(4) DEFAULT NULL COMMENT '等级(1：一般客户，2：中级客户，3：大客户，4：vip客户)',
  `type` tinyint(4) DEFAULT NULL COMMENT '类型（0：最终客户，1：中间商，2：外贸公司）',
  `sort_by` int(11) DEFAULT NULL COMMENT '排序',
  `is_deleted` tinyint(4) DEFAULT '0' COMMENT '是否删除',
  `first_pinyin` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '首字母拼音',
  `full_pinyin` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '全拼音',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_user_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '创建人',
  `update_user_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '更新人',
  `tenant_id` bigint(20) DEFAULT NULL COMMENT '租户id',
  `dept_id` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '创建部门',
  `belong` int(3) DEFAULT '0' COMMENT '客户归属（\r\n0：公司共享，\r\n2：仅设置的销售员可见，\r\n3：仅设置的绑定人员可见）',
  `sales_id` bigint(20) DEFAULT NULL COMMENT '所属销售员id',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=64 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='客户';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `maindata_storehouse` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `name` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '名称',
  `handler` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '负责人',
  `phone` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '电话',
  `address` varchar(512) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '地址',
  `status` tinyint(4) DEFAULT NULL COMMENT '状态(0:禁用，1：启用)',
  `remark` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '备注',
  `sort_by` int(11) DEFAULT NULL COMMENT '排序',
  `is_deleted` tinyint(4) DEFAULT '0' COMMENT '是否删除',
  `first_pinyin` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '首字母拼音',
  `full_pinyin` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '全拼音',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_user_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '创建人',
  `update_user_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '更新人',
  `tenant_id` bigint(20) DEFAULT NULL COMMENT '租户id',
  `dept_id` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '创建部门',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=51 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='仓库';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `maindata_supplier` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `name` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '名称',
  `contact_people` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '联络者',
  `phone` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '电话',
  `weixin` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '微信',
  `email` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '邮箱',
  `website` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '网址',
  `address` varchar(512) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '地址',
  `status` tinyint(4) DEFAULT NULL COMMENT '状态(0:禁用，1：启用)',
  `remark` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '备注',
  `sort_by` int(11) DEFAULT NULL COMMENT '排序',
  `is_deleted` tinyint(4) DEFAULT '0' COMMENT '是否删除',
  `first_pinyin` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '首字母拼音',
  `full_pinyin` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '全拼音',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_user_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '创建人',
  `update_user_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '更新人',
  `tenant_id` bigint(20) DEFAULT NULL COMMENT '租户id',
  `dept_id` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '创建部门',
  `period_months` int(11) DEFAULT '30' COMMENT '数期(月)',
  `header` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '头像',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=42 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='供应商';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `maindata_unit` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `name` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '名称',
  `sort_by` int(11) DEFAULT NULL COMMENT '排序',
  `tenant_id` bigint(20) DEFAULT NULL COMMENT '租户id',
  `first_pinyin` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '首字母拼音',
  `full_pinyin` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '全拼音',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_user_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '创建人',
  `update_user_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '更新人',
  `is_deleted` tinyint(4) DEFAULT '0' COMMENT '是否删除',
  `dept_id` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '创建部门',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=596 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='单位';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `oa_attendance` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `user_id` bigint(20) DEFAULT NULL COMMENT '用户id',
  `user_name` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '用户账号',
  `dept_id` bigint(20) DEFAULT NULL COMMENT '部门id',
  `dept_name` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '部门名称',
  `sign_date` date DEFAULT NULL COMMENT '签到日期',
  `on_sign_time` datetime DEFAULT NULL COMMENT '上班签到时间',
  `off_sign_time` datetime DEFAULT NULL COMMENT '下班签到时间',
  `address` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '地址',
  `is_late` tinyint(1) DEFAULT NULL COMMENT '是否迟到',
  `is_leave_early` tinyint(1) DEFAULT NULL COMMENT '是否早退',
  `is_ask_leave` tinyint(1) DEFAULT NULL COMMENT '是否请假',
  `remark` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '备注',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_user_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '创建人',
  `update_user_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '更新人',
  `tenant_id` bigint(20) DEFAULT NULL COMMENT '租户id',
  `leave_duration` int(11) DEFAULT '0' COMMENT '请假时长',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='签到';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `oa_attendance_sign_record` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `user_id` bigint(20) DEFAULT NULL COMMENT '用户id',
  `user_name` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '用户账号',
  `sign_time` datetime DEFAULT NULL COMMENT '签到时间',
  `tenant_id` bigint(20) DEFAULT NULL COMMENT '租户id',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='签到记录';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `oa_bid_apply` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `tender_company` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '招标单位',
  `contacter` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '联系人',
  `contacter_phone` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '联系电话',
  `tender_sn` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '招标编号',
  `project_name` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '项目名称',
  `tender_term` datetime DEFAULT NULL COMMENT '招标期限',
  `apply_user_id` bigint(20) DEFAULT NULL COMMENT '申请人id',
  `apply_user_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '申请人',
  `remark` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '备注',
  `status` tinyint(4) DEFAULT NULL COMMENT '状态(0：草稿，1：待审核，2：审核通过，3：审核不通过)',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_user_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '创建人',
  `update_user_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '更新人',
  `tenant_id` bigint(20) DEFAULT NULL COMMENT '租户id',
  `goods_name` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '招标产品',
  `specification` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '招标产品规格',
  `spu_sn` varchar(64) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT 'spu_sn',
  `sku_sn` varchar(64) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT 'sku_sn',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=10 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='投标申请 ';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `oa_bid_apply_detail` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `apply_id` bigint(20) DEFAULT NULL COMMENT '申请id',
  `company_name` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '公司名',
  `goods_name` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '产品名称',
  `specification` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '规格',
  `goods_unit` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '单位',
  `quantity` decimal(30,4) DEFAULT NULL COMMENT '数量',
  `price` decimal(11,2) DEFAULT NULL COMMENT '单价',
  `amount` decimal(11,2) DEFAULT NULL COMMENT '总金额',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_user_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '创建人',
  `update_user_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '更新人',
  `tenant_id` bigint(20) DEFAULT NULL COMMENT '租户id',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=10 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='投标申请明细';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `oa_lent_machine` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `type` tinyint(4) DEFAULT NULL COMMENT '类型(0：客户，1：供应商)',
  `customer_id` bigint(20) DEFAULT NULL COMMENT '客户id',
  `supplier_id` bigint(20) DEFAULT NULL COMMENT '供应商id',
  `dept_id` bigint(20) DEFAULT NULL COMMENT '部门id',
  `dept_name` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '部门名称',
  `contacter` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '联系人',
  `contacter_phone` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '电话',
  `apply_user_id` bigint(20) DEFAULT NULL COMMENT '申请人id',
  `apply_user_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '申请人',
  `begin_time` datetime DEFAULT NULL COMMENT '起借时间',
  `end_time` datetime DEFAULT NULL COMMENT '归还时间',
  `remark` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '备注',
  `outbound_status` tinyint(4) DEFAULT NULL COMMENT '出库状态',
  `inbound_status` tinyint(4) DEFAULT NULL COMMENT '入库状态',
  `status` tinyint(4) DEFAULT NULL COMMENT '状态',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_user_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '创建人',
  `update_user_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '更新人',
  `tenant_id` bigint(20) DEFAULT NULL COMMENT '租户id',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=13 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='借机';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `oa_lent_machine_detail` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `lent_id` bigint(20) DEFAULT NULL COMMENT '借机单id',
  `spu_id` bigint(20) DEFAULT NULL COMMENT '商品id',
  `goods_name` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '商品名称',
  `goods_sn` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '货号',
  `specification` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '规格',
  `sku_sn` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT 'sku_sn',
  `price` decimal(11,2) DEFAULT NULL COMMENT '单价',
  `quantity` decimal(30,4) DEFAULT NULL COMMENT '数量',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_user_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '创建人',
  `update_user_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '更新人',
  `tenant_id` bigint(20) DEFAULT NULL COMMENT '租户id',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=22 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='借机明细';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `oa_post_sale` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `sales_order_sn` varchar(64) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '订单号',
  `customer_id` bigint(20) DEFAULT NULL COMMENT '客户id',
  `customer_name` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '客户名称',
  `customer_contacter` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '联系人',
  `customer_contacter_phone` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '电话',
  `buy_time` datetime DEFAULT NULL COMMENT '购买时间',
  `effective_time_str` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '有效维修时间',
  `repair_times` int(11) DEFAULT NULL COMMENT '维修次数',
  `spu_id` bigint(20) DEFAULT NULL COMMENT '商品id',
  `goods_sn` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '货号',
  `goods_name` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '商品名称',
  `address` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '地址',
  `specification` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '规格',
  `sku_sn` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT 'sku_sn',
  `quantity` decimal(30,4) DEFAULT NULL COMMENT '购买数量',
  `remark` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '备注',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_user_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '创建人',
  `update_user_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '更新人',
  `tenant_id` bigint(20) DEFAULT NULL COMMENT '租户id',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=10 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='售后服务';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `oa_post_sale_item` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `post_sale_id` bigint(20) DEFAULT NULL COMMENT '售后服务id',
  `repair_nature` tinyint(4) DEFAULT NULL COMMENT '维修性质（0：保修期内，1、保修期外，2：保修范围外）',
  `service_type` tinyint(4) DEFAULT NULL COMMENT '服务方式（0：送修，2：上门）',
  `bug_desc` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '故障描述',
  `repair_desc` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '处理描述',
  `report_bug_time` datetime DEFAULT NULL COMMENT '报障时间',
  `remark` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '备注',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_user_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '创建人',
  `update_user_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '更新人',
  `tenant_id` bigint(20) DEFAULT NULL COMMENT '租户id',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=12 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='报修单';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `oa_seal_apply` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `dept_id` bigint(20) DEFAULT NULL COMMENT '部门id',
  `dept_name` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '部门名称',
  `user_id` bigint(20) DEFAULT NULL COMMENT '申请人',
  `user_name` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '申请人姓名',
  `use_seal_type` tinyint(4) DEFAULT NULL COMMENT '用章类型(0：公章)',
  `begin_time` datetime DEFAULT NULL COMMENT '用章开始时间',
  `end_time` datetime DEFAULT NULL COMMENT '用章结束时间',
  `reason` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '用章理由',
  `status` tinyint(4) DEFAULT NULL COMMENT '状态（0：待提交 ，1：待审核，2：审核通过，3：审核不通过 ）',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_user_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '创建人',
  `update_user_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '更新人',
  `tenant_id` bigint(20) DEFAULT NULL COMMENT '租户id',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='用章申请';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `quartz_job` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'ID',
  `bean_name` varchar(255) DEFAULT NULL COMMENT 'Spring Bean名称',
  `cron_expression` varchar(255) DEFAULT NULL COMMENT 'cron 表达式',
  `is_pause` bit(1) DEFAULT NULL COMMENT '状态：1暂停、0启用',
  `job_name` varchar(255) DEFAULT NULL COMMENT '任务名称',
  `method_name` varchar(255) DEFAULT NULL COMMENT '方法名称',
  `params` varchar(255) DEFAULT NULL COMMENT '参数',
  `remark` varchar(255) DEFAULT NULL COMMENT '备注',
  `create_time` datetime DEFAULT NULL COMMENT '创建日期',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=13 DEFAULT CHARSET=utf8 ROW_FORMAT=COMPACT;
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `quartz_job_copy1` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'ID',
  `bean_name` varchar(255) DEFAULT NULL COMMENT 'Spring Bean名称',
  `cron_expression` varchar(255) DEFAULT NULL COMMENT 'cron 表达式',
  `is_pause` bit(1) DEFAULT NULL COMMENT '状态：1暂停、0启用',
  `job_name` varchar(255) DEFAULT NULL COMMENT '任务名称',
  `method_name` varchar(255) DEFAULT NULL COMMENT '方法名称',
  `params` varchar(255) DEFAULT NULL COMMENT '参数',
  `remark` varchar(255) DEFAULT NULL COMMENT '备注',
  `create_time` datetime DEFAULT NULL COMMENT '创建日期',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8 ROW_FORMAT=COMPACT;
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `quartz_log` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `baen_name` varchar(255) DEFAULT NULL,
  `create_time` datetime DEFAULT NULL,
  `cron_expression` varchar(255) DEFAULT NULL,
  `exception_detail` text,
  `is_success` bit(1) DEFAULT NULL,
  `job_name` varchar(255) DEFAULT NULL,
  `method_name` varchar(255) DEFAULT NULL,
  `params` varchar(255) DEFAULT NULL,
  `time` bigint(20) DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=141715 DEFAULT CHARSET=utf8 ROW_FORMAT=COMPACT;
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `quartz_log_copy1` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `baen_name` varchar(255) DEFAULT NULL,
  `create_time` datetime DEFAULT NULL,
  `cron_expression` varchar(255) DEFAULT NULL,
  `exception_detail` text,
  `is_success` bit(1) DEFAULT NULL,
  `job_name` varchar(255) DEFAULT NULL,
  `method_name` varchar(255) DEFAULT NULL,
  `params` varchar(255) DEFAULT NULL,
  `time` bigint(20) DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=5009 DEFAULT CHARSET=utf8 ROW_FORMAT=COMPACT;
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `sys_admin_log` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `description` varchar(255) CHARACTER SET utf8 DEFAULT NULL COMMENT '调用方法说明',
  `exception_detail` text CHARACTER SET utf8 COMMENT '异常',
  `log_type` varchar(255) CHARACTER SET utf8 DEFAULT NULL COMMENT '日志类型',
  `method` varchar(255) CHARACTER SET utf8 DEFAULT NULL COMMENT '方法',
  `params` text CHARACTER SET utf8 COMMENT '入参',
  `request_ip` varchar(255) CHARACTER SET utf8 DEFAULT NULL COMMENT '客户端ip',
  `time` bigint(20) DEFAULT NULL COMMENT '耗时',
  `create_user_name` varchar(255) CHARACTER SET utf8 DEFAULT NULL COMMENT '操作账号',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `tenant_id` bigint(20) DEFAULT NULL COMMENT '商户id',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=164734 DEFAULT CHARSET=utf8mb4;
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `sys_app` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '应用名称',
  `app_code` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '应用编码',
  `secret` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '私钥',
  `status` tinyint(4) DEFAULT NULL COMMENT '状态   0：禁用   1：启用',
  `remark` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '备注',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_user_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '创建人',
  `update_user_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '更新人',
  PRIMARY KEY (`id`),
  UNIQUE KEY `idx_app_code` (`app_code`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='应用';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `sys_area` (
  `id` bigint(11) NOT NULL AUTO_INCREMENT COMMENT 'ID',
  `pid` bigint(11) DEFAULT NULL COMMENT '父id',
  `shortname` varchar(100) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '简称',
  `name` varchar(100) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '名称',
  `merger_name` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '全称',
  `level` tinyint(4) DEFAULT NULL COMMENT '层级 0 1 2 省市区县',
  `pinyin` varchar(100) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '拼音',
  `code` varchar(100) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '长途区号',
  `zip_code` varchar(100) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '邮编',
  `first` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '首字母',
  `lng` varchar(100) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '经度',
  `lat` varchar(100) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '纬度',
  `is_leaf` tinyint(4) DEFAULT '0' COMMENT '是否叶子（0：否，1：是）',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=3750 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `sys_attachment` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `relate_type` tinyint(4) DEFAULT NULL COMMENT '关联类型(0:租金附件)',
  `relate_id` bigint(20) DEFAULT NULL COMMENT '关联id',
  `name` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '附件名称',
  `url` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '附件url',
  `media_type` varchar(64) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '附件类型（img, video, file）',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_user_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '创建人',
  `update_user_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '更新人',
  `tenant_id` bigint(20) DEFAULT NULL COMMENT '租户id',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=50 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='附件';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `sys_config` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `config_key` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT 'key',
  `value` longtext COLLATE utf8mb4_unicode_ci COMMENT 'value',
  `status` tinyint(4) DEFAULT '1' COMMENT '状态   0：禁用   1：启用',
  `remark` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '备注',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_user_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '创建人',
  `update_user_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '更新人',
  `tenant_id` bigint(20) DEFAULT NULL COMMENT '租户id',
  `app_code` varchar(128) CHARACTER SET utf8mb4 DEFAULT NULL COMMENT '应用编码',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=51 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='系统配置';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `sys_dept` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `code` varchar(20) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '部门编码',
  `pid` bigint(20) DEFAULT NULL COMMENT '父部门id',
  `name` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '名称',
  `level` int(11) DEFAULT NULL COMMENT '层级',
  `sort_by` int(11) DEFAULT NULL COMMENT '排序',
  `remark` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '备注',
  `is_deleted` tinyint(4) DEFAULT '0' COMMENT '是否删除',
  `first_pinyin` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '首字母拼音',
  `full_pinyin` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '全拼音',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_user_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '创建人',
  `update_user_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '更新人',
  `tenant_id` bigint(20) DEFAULT NULL COMMENT '租户id',
  PRIMARY KEY (`id`),
  UNIQUE KEY `idx_code` (`code`)
) ENGINE=InnoDB AUTO_INCREMENT=53 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='部门';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `sys_dict` (
  `id` bigint(11) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `name` varchar(255) NOT NULL COMMENT '字典名称',
  `remark` varchar(255) DEFAULT NULL COMMENT '描述',
  `tenant_id` bigint(20) DEFAULT NULL COMMENT '商户id',
  `create_time` timestamp NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_user_name` varchar(50) DEFAULT NULL COMMENT '创建人',
  `update_user_name` varchar(50) DEFAULT NULL COMMENT '更新人',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=47 DEFAULT CHARSET=utf8mb4;
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `sys_dict_detail` (
  `id` bigint(11) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `label` varchar(255) NOT NULL COMMENT '字典标签',
  `value` varchar(255) NOT NULL COMMENT '字典值',
  `sort_by` int(10) DEFAULT NULL COMMENT '排序',
  `dict_id` bigint(11) DEFAULT NULL COMMENT '字典id',
  `tenant_id` bigint(20) DEFAULT NULL COMMENT '商户id',
  `create_time` timestamp NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_user_name` varchar(50) DEFAULT NULL COMMENT '创建人',
  `update_user_name` varchar(50) DEFAULT NULL COMMENT '更新人',
  `test` varchar(255) CHARACTER SET utf8 DEFAULT NULL COMMENT 'ff',
  PRIMARY KEY (`id`) USING BTREE,
  KEY `FK5tpkputc6d9nboxojdbgnpmyb` (`dict_id`) USING BTREE,
  CONSTRAINT `sys_dict_detail_ibfk_1` FOREIGN KEY (`dict_id`) REFERENCES `sys_dict` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=193 DEFAULT CHARSET=utf8mb4;
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `sys_feeback` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `user_id` bigint(20) NOT NULL COMMENT '用户id',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `content` text COLLATE utf8mb4_unicode_ci COMMENT '反馈内容',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='反馈吐槽';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `sys_gen_config` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'ID',
  `author` varchar(255) CHARACTER SET utf8 DEFAULT NULL COMMENT '作者',
  `cover` bit(1) DEFAULT NULL COMMENT '是否覆盖',
  `module_name` varchar(255) CHARACTER SET utf8 DEFAULT NULL COMMENT '模块名称',
  `pack` varchar(255) CHARACTER SET utf8 DEFAULT NULL COMMENT '至于哪个包下',
  `path` varchar(255) CHARACTER SET utf8 DEFAULT NULL COMMENT '前端代码生成的路径',
  `api_path` varchar(255) CHARACTER SET utf8 DEFAULT NULL,
  `prefix` varchar(255) CHARACTER SET utf8 DEFAULT NULL,
  `domain_model` varchar(255) DEFAULT NULL COMMENT 'domain模块名',
  `admin_api_model` varchar(255) DEFAULT NULL COMMENT 'admin_api模块名',
  `client_api_model` varchar(255) DEFAULT NULL COMMENT 'client_api模块名',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4;
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `sys_industry` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '名称',
  `ico` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT 'ico图片',
  `remark` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '备注',
  `sort_by` int(11) DEFAULT NULL COMMENT '排序',
  `is_deleted` tinyint(4) DEFAULT '0' COMMENT '是否删除',
  `first_pinyin` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '首字母拼音',
  `full_pinyin` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '全拼音',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_user_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '创建人',
  `update_user_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '更新人',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='行业';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `sys_menu` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'ID',
  `pid` bigint(20) NOT NULL COMMENT '上级菜单ID',
  `is_frame` tinyint(1) DEFAULT '0' COMMENT '是否外链（0:否， 1：是）',
  `name` varchar(255) DEFAULT NULL COMMENT '菜单名称',
  `component` varchar(255) DEFAULT NULL COMMENT '组件路径',
  `component_name` varchar(20) DEFAULT '' COMMENT '组件',
  `path` varchar(255) DEFAULT NULL COMMENT '链接地址',
  `sort_by` bigint(20) NOT NULL DEFAULT '0' COMMENT '排序',
  `icon` varchar(255) DEFAULT NULL COMMENT '图标',
  `cache` tinyint(1) DEFAULT '0' COMMENT '是否缓存（0：否，1：是）',
  `hidden` tinyint(1) DEFAULT '0' COMMENT '是否隐藏（0：否，1：是）',
  `permission` varchar(255) DEFAULT NULL COMMENT '权限',
  `type` tinyint(1) DEFAULT NULL COMMENT '菜单类型（0：目录，1：菜单， 2：按钮）',
  `form_def_id` bigint(20) DEFAULT NULL COMMENT '表单定义id',
  `create_time` timestamp NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_user_name` varchar(50) DEFAULT NULL COMMENT '创建人',
  `update_user_name` varchar(50) DEFAULT NULL COMMENT '更新人',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=389 DEFAULT CHARSET=utf8mb4;
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `sys_role` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'ID',
  `create_time` datetime DEFAULT NULL COMMENT '创建日期',
  `name` varchar(255) CHARACTER SET utf8 NOT NULL COMMENT '名称',
  `remark` varchar(255) CHARACTER SET utf8 DEFAULT NULL COMMENT '备注',
  `tenant_id` bigint(20) DEFAULT NULL COMMENT '商户id',
  `is_publish` tinyint(2) DEFAULT '0' COMMENT '是否公开角色（1：是，0：否）',
  `level` tinyint(4) DEFAULT '2' COMMENT '层级（0：平台级别，1：商户管理员级别，2：商户普通角色）',
  `is_readonly` tinyint(4) DEFAULT '0' COMMENT '是否只读(0：否，1：是)',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=54 DEFAULT CHARSET=utf8mb4;
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `sys_role_menu` (
  `menu_id` bigint(20) NOT NULL COMMENT '菜单ID',
  `role_id` bigint(20) NOT NULL COMMENT '角色ID',
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `tenant_id` bigint(20) DEFAULT NULL COMMENT '商户id',
  PRIMARY KEY (`id`),
  KEY `FKcngg2qadojhi3a651a5adkvbq` (`role_id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=20755 DEFAULT CHARSET=utf8mb4;
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `sys_role_user` (
  `user_id` bigint(20) NOT NULL COMMENT '用户ID',
  `role_id` bigint(20) NOT NULL COMMENT '角色ID',
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `tenant_id` bigint(20) DEFAULT NULL COMMENT '商户id',
  PRIMARY KEY (`id`),
  KEY `FKq4eq273l04bpu4efj0jd0jb98` (`role_id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=304 DEFAULT CHARSET=utf8mb4;
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `sys_tenant` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `code` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '编码',
  `name` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '名称',
  `logo` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '公司logo',
  `industry_id` bigint(20) DEFAULT NULL COMMENT '行业id',
  `industry_name` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '行业名称',
  `address` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '地址',
  `company_phone` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '公司电话',
  `delegate` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '法人',
  `is_deleted` tinyint(4) DEFAULT '0' COMMENT '是否删除',
  `pay_account` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '汇款账号',
  `is_experience` tinyint(4) DEFAULT '0' COMMENT '是否体验账号(0：否，1：是)',
  `is_trial` tinyint(4) DEFAULT '1' COMMENT '是否试用账号(0：否，1：是)',
  `expired_at` datetime DEFAULT NULL COMMENT '试用过期时间',
  `pay_type` tinyint(4) DEFAULT NULL COMMENT '续费类型(1：按年，2：终身)',
  `sort_by` int(11) DEFAULT NULL COMMENT '排序',
  `remark` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '备注',
  `mobile` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '手机号',
  `first_pinyin` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '首字母拼音',
  `full_pinyin` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '全拼音',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_user_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '创建人',
  `update_user_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '更新人',
  `store_name` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '店铺名称',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=10 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='租户';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `sys_tenant_menu` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `tenant_id` bigint(20) DEFAULT NULL COMMENT '租户id',
  `menu_id` bigint(20) DEFAULT NULL COMMENT '菜单id',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=3424 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='租户菜单';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `sys_user` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'ID',
  `dept_id` bigint(20) DEFAULT NULL COMMENT '部门id',
  `user_name` varchar(50) DEFAULT NULL COMMENT '用户名',
  `password` varchar(255) DEFAULT NULL COMMENT '密码',
  `real_name` varchar(50) DEFAULT NULL COMMENT '真实姓名',
  `phone` varchar(50) DEFAULT NULL COMMENT '手机',
  `avatar` varchar(255) DEFAULT NULL COMMENT '头像地址',
  `email` varchar(255) DEFAULT NULL COMMENT '邮箱',
  `is_enabled` tinyint(1) DEFAULT NULL COMMENT '状态：1启用、0禁用',
  `sort_by` int(11) DEFAULT '99' COMMENT '排序',
  `tenant_id` bigint(20) unsigned DEFAULT NULL COMMENT '商户id',
  `create_time` timestamp NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `first_pinyin` varchar(255) DEFAULT NULL COMMENT '首字母拼音',
  `full_pinyin` varchar(255) DEFAULT NULL COMMENT '全拼音',
  `update_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_user_name` varchar(50) DEFAULT NULL COMMENT '创建人',
  `update_user_name` varchar(50) DEFAULT NULL COMMENT '更新人',
  `open_id` varchar(512) DEFAULT NULL COMMENT '微信openid',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE KEY `username` (`user_name`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=208 DEFAULT CHARSET=utf8mb4;
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `wf_task_done` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `user_id` bigint(20) DEFAULT NULL COMMENT '用户id',
  `process_instance_id` varchar(64) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '流程实例id',
  `task_instance_id` varchar(64) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '任务id',
  `arrive_time` datetime DEFAULT NULL COMMENT '到达时间',
  `receive_time` datetime DEFAULT NULL COMMENT '接收时间',
  `handle_time` datetime DEFAULT NULL COMMENT '处理时间',
  `is_received` tinyint(4) DEFAULT NULL COMMENT '是否已接收',
  `approval_comment` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '审批意见',
  `is_agreed` tinyint(4) DEFAULT NULL COMMENT '是否同意',
  `tenant_id` bigint(20) DEFAULT NULL COMMENT '租户id',
  `url` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '页面连接',
  `order_sn` varchar(64) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '单号',
  `process_instance_name` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '流程名称',
  `task_name` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '节点名称',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=40 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='已办';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `wf_task_todo` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `user_id` bigint(20) DEFAULT NULL COMMENT '用户id',
  `process_instance_id` varchar(64) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '流程实例id',
  `task_instance_id` varchar(64) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '任务id',
  `process_instance_name` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '流程名称',
  `arrive_time` datetime DEFAULT NULL COMMENT '到达时间',
  `receive_time` datetime DEFAULT NULL COMMENT '接收时间',
  `handle_time` datetime DEFAULT NULL COMMENT '处理时间',
  `is_received` tinyint(4) DEFAULT NULL COMMENT '是否已接收',
  `approval_comment` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '审批意见',
  `is_agreed` tinyint(4) DEFAULT NULL COMMENT '是否同意',
  `tenant_id` bigint(20) DEFAULT NULL COMMENT '租户id',
  `url` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '页面连接',
  `order_sn` varchar(64) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '单号',
  `task_name` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '节点名称',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=67 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='待办';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `wms_account_payable` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `supplier_id` bigint(20) DEFAULT NULL COMMENT '供应商id',
  `supplier_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '供应商名称',
  `purchaser_id` bigint(20) DEFAULT NULL COMMENT '采购员id',
  `purchaser_user_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '采购员',
  `contact_user_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '负责人',
  `contact_phone` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '联系方式',
  `period_months` int(11) DEFAULT NULL COMMENT '数期',
  `open_balance` decimal(30,4) DEFAULT NULL COMMENT '月初欠款',
  `close_balance` decimal(30,4) DEFAULT NULL COMMENT '月终欠款',
  `purchase_amount` decimal(30,4) DEFAULT NULL COMMENT '本期采购',
  `adjust_account` decimal(30,4) DEFAULT NULL COMMENT '调账',
  `current_payable` decimal(30,4) DEFAULT NULL COMMENT '本期应付',
  `two_month_payable` decimal(30,4) DEFAULT NULL COMMENT '2月内应付',
  `three_month_payable` decimal(30,4) DEFAULT NULL COMMENT '3月内应付',
  `over_period_month` int(11) DEFAULT NULL COMMENT '超欠款期',
  `account_period` datetime DEFAULT NULL COMMENT '账期',
  `remark` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '备注',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_user_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '创建人',
  `update_user_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '更新人',
  `tenant_id` bigint(20) DEFAULT NULL COMMENT '租户id',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=875 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='应付';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `wms_account_payable_detail` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `supplier_id` bigint(20) DEFAULT NULL COMMENT '供应商id',
  `supplier_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '供应商名称',
  `purchaser_id` bigint(20) DEFAULT NULL COMMENT '采购员id',
  `purchaser_user_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '采购员',
  `contact_user_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '负责人',
  `contact_phone` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '联系方式',
  `order_sn` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '订单编号',
  `order_date_time` datetime DEFAULT NULL COMMENT '订单日期',
  `payable_date_time` datetime DEFAULT NULL COMMENT '付款日期',
  `period_months` int(11) DEFAULT NULL COMMENT '数期(天)',
  `purchase_amount` decimal(30,4) DEFAULT NULL COMMENT '本期采购',
  `adjust_account` decimal(30,4) DEFAULT NULL COMMENT '调账',
  `current_payable` decimal(30,4) DEFAULT NULL COMMENT '本期应付',
  `over_period_month` int(11) DEFAULT NULL COMMENT '超欠款期',
  `account_period` datetime DEFAULT NULL COMMENT '账期',
  `remark` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '备注',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_user_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '创建人',
  `update_user_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '更新人',
  `tenant_id` bigint(20) DEFAULT NULL COMMENT '租户id',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=1488 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='应付明细';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `wms_account_receivable` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `customer_id` bigint(20) DEFAULT NULL COMMENT '客户id',
  `customer_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '客户名称',
  `sales_id` bigint(20) DEFAULT NULL COMMENT '业务员id',
  `sales_user_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '业务员',
  `contact_user_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '负责人',
  `contact_phone` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '联系方式',
  `perio_days` int(11) DEFAULT NULL COMMENT '数期(天)',
  `open_balance` decimal(30,4) DEFAULT NULL COMMENT '月初欠款',
  `close_balance` decimal(30,4) DEFAULT NULL COMMENT '月终欠款',
  `sales_amount` decimal(30,4) DEFAULT NULL COMMENT '本期销货',
  `adjust_account` decimal(30,4) DEFAULT NULL COMMENT '调账',
  `remain_amount` decimal(30,4) DEFAULT NULL COMMENT '剩余额度',
  `over_period_days` int(11) DEFAULT NULL COMMENT '超欠款期',
  `account_period` datetime DEFAULT NULL COMMENT '账期',
  `current_receive` decimal(30,4) DEFAULT NULL COMMENT '本期收款',
  `remark` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '备注',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_user_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '创建人',
  `update_user_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '更新人',
  `tenant_id` bigint(20) DEFAULT NULL COMMENT '租户id',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=22733 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='应收';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `wms_account_receivable_detail` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `customer_id` bigint(20) DEFAULT NULL COMMENT '客户id',
  `customer_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '客户名称',
  `sales_id` bigint(20) DEFAULT NULL COMMENT '业务员id',
  `sales_user_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '业务员',
  `contact_user_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '负责人',
  `contact_phone` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '联系方式',
  `order_sn` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '订单编号',
  `order_date_time` datetime DEFAULT NULL COMMENT '订单日期',
  `receivable_date_time` datetime DEFAULT NULL COMMENT '应收日期',
  `perio_days` int(11) DEFAULT NULL COMMENT '数期(天)',
  `sales_amount` decimal(30,4) DEFAULT NULL COMMENT '本期销货',
  `adjust_account` decimal(30,4) DEFAULT NULL COMMENT '调账',
  `remain_amount` decimal(30,4) DEFAULT NULL COMMENT '剩余额度',
  `over_period_days` int(11) DEFAULT NULL COMMENT '超欠款期',
  `account_period` datetime DEFAULT NULL COMMENT '账期',
  `current_receive` decimal(30,4) DEFAULT NULL COMMENT '本期收款',
  `remark` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '备注',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_user_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '创建人',
  `update_user_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '更新人',
  `tenant_id` bigint(20) DEFAULT NULL COMMENT '租户id',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=77462 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='应收明细';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `wms_allocation` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `out_storehouse_id` bigint(20) DEFAULT NULL COMMENT '移出仓库id',
  `out_storehouse_name` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '移出仓库名称',
  `in_storehouse_id` bigint(20) DEFAULT NULL COMMENT '移入仓库id',
  `in_storehouse_name` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '移入仓库名称',
  `allocation` decimal(30,4) DEFAULT '0.0000' COMMENT '调拨数量',
  `allocation_reason` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '调拨原因',
  `allocation_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '调拨时间',
  `allocation_user_id` bigint(20) DEFAULT NULL COMMENT '调拨人id',
  `allocation_user_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '调拨人姓名',
  `spu_id` bigint(20) DEFAULT NULL COMMENT '商品id',
  `goods_sn` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '货号',
  `goods_name` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '商品名称',
  `goods_unit` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '单位',
  `sku_sn` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT 'sku_sn',
  `barcode` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '条码',
  `specification` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '规格',
  `stock` decimal(30,4) DEFAULT '0.0000' COMMENT '库存',
  `remark` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '备注',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_user_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '创建人',
  `update_user_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '更新人',
  `tenant_id` bigint(20) DEFAULT NULL COMMENT '租户id',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=70 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='调拨';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `wms_category_user` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `category_id` bigint(20) DEFAULT NULL COMMENT '类目id',
  `user_id` bigint(20) DEFAULT NULL COMMENT '人员id',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_user_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '创建人',
  `update_user_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '更新人',
  `tenant_id` bigint(20) DEFAULT NULL COMMENT '租户id',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=88 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='类目人员表';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `wms_customer_user` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `customer_id` bigint(20) DEFAULT NULL COMMENT '客户id',
  `user_id` bigint(20) DEFAULT NULL COMMENT '人员id',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_user_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '创建人',
  `update_user_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '更新人',
  `tenant_id` bigint(20) DEFAULT NULL COMMENT '租户id',
  `dept_id` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '创建部门',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=35 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='客户人员表';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `wms_inbound` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `order_sn` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '单号',
  `relate_id` bigint(128) DEFAULT NULL COMMENT '业务单id',
  `relate_order_sn` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '业务单号',
  `relate_type` tinyint(4) DEFAULT NULL COMMENT '业务单类型（1：采购入库）',
  `storehouse_id` bigint(50) DEFAULT NULL COMMENT '仓库id',
  `occour_time` datetime DEFAULT NULL COMMENT '入库时间',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_user_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '创建人',
  `update_user_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '更新人',
  `tenant_id` bigint(20) DEFAULT NULL COMMENT '租户id',
  `dept_id` bigint(20) DEFAULT NULL COMMENT '创建部门',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='入库单';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `wms_inbound_detail` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `inbound_id` bigint(20) DEFAULT NULL COMMENT '入库单id',
  `order_sn` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '入库单号',
  `spu_id` bigint(20) DEFAULT NULL COMMENT '商品id',
  `goods_name` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '商品名称',
  `goods_unit` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '单位',
  `goods_sn` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '货号',
  `quantity` decimal(30,4) DEFAULT NULL COMMENT '数量',
  `sku_sn` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT 'sku_sn',
  `specification` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '规格',
  `storehouse_id` bigint(20) DEFAULT NULL COMMENT '仓库id',
  `tenant_id` bigint(20) DEFAULT NULL COMMENT '租户id',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='入库单明细';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `wms_income` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `relate_id` bigint(20) DEFAULT NULL COMMENT '业务单id',
  `relate_order_sn` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '业务单号',
  `relate_type` tinyint(4) DEFAULT NULL COMMENT '业务单类型',
  `account_id` bigint(20) DEFAULT NULL COMMENT '资金账户id',
  `account_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '资金账户名称',
  `occur_amount` decimal(11,2) DEFAULT NULL COMMENT '收入金额',
  `occur_time` datetime DEFAULT NULL COMMENT '收入时间',
  `remark` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '备注',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_user_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '创建人',
  `update_user_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '更新人',
  `tenant_id` bigint(20) DEFAULT NULL COMMENT '租户id',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=82 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='收入单';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `wms_inventory` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `inventory_sn` varchar(60) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '盘点号',
  `storehouse_id` bigint(20) NOT NULL COMMENT '所在仓库',
  `storehouse_name` varchar(60) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '仓库名称',
  `status` tinyint(1) DEFAULT '0' COMMENT '0：已盘点，未调库， 1：已调库',
  `remark` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '备注',
  `createby` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '创建者',
  `createdate` datetime DEFAULT NULL COMMENT '创建时间',
  `tenant_id` bigint(20) DEFAULT NULL COMMENT '租户',
  PRIMARY KEY (`id`),
  KEY `IDX_STOCKPILE_STOREHOUSE` (`storehouse_id`)
) ENGINE=InnoDB AUTO_INCREMENT=87 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='盘点';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `wms_inventory_detail` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `inventory_sn` varchar(60) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '盘点号',
  `inventory_id` bigint(20) DEFAULT NULL COMMENT '盘点id',
  `storehouse_id` bigint(20) NOT NULL COMMENT '所在仓库',
  `storehouse_name` varchar(60) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '仓库名称',
  `spu_id` bigint(20) DEFAULT NULL COMMENT 'spu_id',
  `goods_sn` varchar(60) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '货号',
  `goods_name` varchar(64) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '商品名称',
  `barcode` varchar(60) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '条码',
  `sku_sn` varchar(64) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT 'sku_sn',
  `specification` varchar(60) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '规格',
  `quantity1` decimal(30,6) DEFAULT NULL COMMENT '盘点数量1',
  `unit1` varchar(60) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '单位1',
  `quantity2` decimal(30,6) DEFAULT NULL COMMENT '盘点数量2',
  `unit2` varchar(60) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '单位2',
  `origin_quantity` decimal(30,6) DEFAULT NULL COMMENT '原库存',
  `different` decimal(30,6) DEFAULT NULL COMMENT '盘盈/盘亏数量',
  `sales_diff` decimal(30,0) DEFAULT NULL COMMENT '销售盘盈/亏金额',
  `cost_diff` decimal(30,6) DEFAULT NULL COMMENT '成本盘盈/亏金额',
  `type` tinyint(1) DEFAULT '0' COMMENT '1：盘盈 0： 盘亏',
  `tenant_id` bigint(20) DEFAULT NULL COMMENT '租户',
  PRIMARY KEY (`id`),
  KEY `IDX_STOCKPILE_BARCODE` (`barcode`),
  KEY `IDX_STOCKPILE_SPU` (`spu_id`),
  KEY `IDX_STOCKPILE_STOREHOUSE` (`storehouse_id`)
) ENGINE=InnoDB AUTO_INCREMENT=52 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='盘点明细';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `wms_order_relation` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `source_order_sn` varchar(64) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '源订单号',
  `relate_order_sn` varchar(64) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '关联订单号',
  `type` tinyint(4) DEFAULT NULL COMMENT '类型（1：销售_生产计划，2：生产计划_采购）',
  `tenant_id` bigint(20) DEFAULT NULL COMMENT '商户id',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='订单间的关系';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `wms_outbound` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `order_sn` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '单号',
  `relate_id` bigint(20) DEFAULT NULL COMMENT '业务单id',
  `relate_order_sn` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '业务单号',
  `relate_type` tinyint(4) DEFAULT NULL COMMENT '业务单类型（1：销售出库）（3：生产出库）',
  `storehouse_id` bigint(20) DEFAULT NULL COMMENT '仓库id',
  `occour_time` datetime DEFAULT NULL COMMENT '入库时间',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_user_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '创建人',
  `update_user_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '更新人',
  `tenant_id` bigint(20) DEFAULT NULL COMMENT '租户id',
  `dept_id` bigint(20) DEFAULT NULL COMMENT '创建部门',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='出库单';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `wms_outbound_detail` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `outbound_id` bigint(20) DEFAULT NULL COMMENT '出库单id',
  `order_sn` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '出库单号',
  `spu_id` bigint(20) DEFAULT NULL COMMENT '商品id',
  `goods_name` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '商品名称',
  `goods_sn` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '货号',
  `goods_unit` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '单位',
  `quantity` decimal(30,4) DEFAULT NULL COMMENT '数量',
  `sku_sn` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT 'sku_sn',
  `specification` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '规格',
  `storehouse_id` bigint(20) DEFAULT NULL COMMENT '仓库id',
  `tenant_id` bigint(20) DEFAULT NULL COMMENT '租户id',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='出库单明细';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `wms_payment` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `relate_id` bigint(20) DEFAULT NULL COMMENT '业务单id',
  `relate_order_sn` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '业务单号',
  `relate_type` tinyint(4) DEFAULT NULL COMMENT '业务单类型',
  `account_id` bigint(20) DEFAULT NULL COMMENT '资金账户id',
  `account_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '资金账户名称',
  `occur_amount` decimal(11,2) DEFAULT NULL COMMENT '支出金额',
  `occur_time` datetime DEFAULT NULL COMMENT '支出时间',
  `remark` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '备注',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_user_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '创建人',
  `update_user_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '更新人',
  `tenant_id` bigint(20) DEFAULT NULL COMMENT '租户id',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=33 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='付款单';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `wms_product_config` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `spu_id` bigint(20) DEFAULT NULL COMMENT '商品id',
  `sku_sn` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT 'sku_sn',
  `specification` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '规格',
  `goods_unit` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '单位',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_user_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '创建人',
  `update_user_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '更新人',
  `tenant_id` bigint(20) DEFAULT NULL COMMENT '租户id',
  `dept_id` bigint(128) DEFAULT NULL COMMENT '创建部门',
  PRIMARY KEY (`id`),
  UNIQUE KEY `idx_sku_sn` (`sku_sn`)
) ENGINE=InnoDB AUTO_INCREMENT=100 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='产品配方';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `wms_product_config_item` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `config_id` bigint(20) DEFAULT NULL COMMENT '配置id',
  `spu_id` bigint(20) DEFAULT NULL COMMENT '原材料id',
  `sku_sn` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT 'sku_sn',
  `specification` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '规格',
  `goods_unit` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '单位',
  `quantity` decimal(30,6) DEFAULT NULL COMMENT '数量',
  `technology` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '工艺',
  `tenant_id` bigint(20) DEFAULT NULL COMMENT '租户id',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=125 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='产品配方明细';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `wms_product_plan` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `order_sn` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '生产单号',
  `producer_id` bigint(20) DEFAULT NULL COMMENT '生产员id',
  `producer` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '生产员姓名',
  `plan_time` datetime DEFAULT NULL COMMENT '计划时间',
  `status` tinyint(4) DEFAULT '1' COMMENT '状态',
  `remark` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '备注',
  `sort_by` int(11) DEFAULT NULL COMMENT '排序',
  `first_pinyin` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '首字母拼音',
  `full_pinyin` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '全拼音',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_user_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '创建人',
  `update_user_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '更新人',
  `tenant_id` bigint(20) DEFAULT NULL COMMENT '租户id',
  `dept_id` bigint(128) DEFAULT NULL COMMENT '创建部门',
  `inbound_status` tinyint(4) DEFAULT '0' COMMENT '入库状态（0：未入库，1：已入库）',
  `total_amount` decimal(30,4) DEFAULT NULL COMMENT '总价格',
  `outbound_status` tinyint(4) DEFAULT '0' COMMENT '出库状态（0：未出库，1：已出库）',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=327 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='生产计划';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `wms_product_plan_item` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `plan_id` bigint(20) DEFAULT NULL COMMENT '生产计划id',
  `order_sn` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '生产单号',
  `spu_id` bigint(20) DEFAULT NULL COMMENT '商品id',
  `model` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '型号',
  `goods_unit` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '单位',
  `sku_sn` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT 'sku_sn',
  `specification` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '规格',
  `price` decimal(11,2) DEFAULT NULL COMMENT '价格',
  `quantity` decimal(30,4) DEFAULT NULL COMMENT '数量',
  `tenant_id` bigint(20) DEFAULT NULL COMMENT '租户id',
  `inbound_quantity` decimal(30,4) DEFAULT '0.0000' COMMENT '已入库数量',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=587 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='生产计划明细';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `wms_product_plan_material` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `order_sn` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '计划单号',
  `plan_item_id` bigint(20) DEFAULT NULL COMMENT '计划明细id',
  `goods_name` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '原材料名称',
  `spu_id` bigint(20) DEFAULT NULL COMMENT '原材料id',
  `sku_sn` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT 'sku_sn',
  `specification` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '规格',
  `goods_unit` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '单位',
  `standard_quantity` decimal(30,4) DEFAULT NULL COMMENT '标准数量',
  `add_quantity` decimal(30,4) DEFAULT NULL COMMENT '添加量',
  `technology` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '生产工艺',
  `tenant_id` bigint(20) DEFAULT NULL COMMENT '租户id',
  `stock` decimal(30,4) DEFAULT NULL COMMENT '库存',
  `purchase_quantity` decimal(30,4) DEFAULT '0.0000' COMMENT '采购量',
  `outbound_quantity` decimal(30,4) DEFAULT '0.0000' COMMENT '已出库数量',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=676 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='生产计划原材料';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `wms_purchase_detail` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `order_id` bigint(20) DEFAULT NULL COMMENT '名称',
  `order_sn` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '采购单单号',
  `spu_id` bigint(20) DEFAULT NULL COMMENT '商品id',
  `goods_name` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '商品名称',
  `goods_unit` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '单位',
  `sku_sn` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT 'sku_sn',
  `specification` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '规格',
  `price` decimal(11,2) DEFAULT NULL COMMENT '采购价格',
  `quantity` decimal(30,4) DEFAULT '0.0000' COMMENT '采购数量',
  `inbound_quantity` decimal(30,4) DEFAULT '0.0000' COMMENT '已入库数量',
  `technology` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '生产工艺',
  `remark` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '备注',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_user_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '创建人',
  `update_user_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '更新人',
  `tenant_id` bigint(20) DEFAULT NULL COMMENT '租户id',
  `is_main_product` tinyint(4) DEFAULT '1' COMMENT '是否主机（0：否，1：是）',
  `currency_type_id` bigint(20) DEFAULT NULL COMMENT '币种',
  `exchangerate` decimal(30,10) DEFAULT NULL COMMENT '汇率',
  `foreign_price` decimal(30,4) DEFAULT NULL COMMENT '外币价格',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=29 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='采购单明细';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `wms_purchase_order` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `order_sn` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '单号',
  `user_id` bigint(20) DEFAULT NULL COMMENT '采购员id',
  `user_name` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '采购员姓名',
  `occur_time` datetime DEFAULT NULL COMMENT '采购时间',
  `supplier_id` bigint(20) DEFAULT NULL COMMENT '供应商id',
  `supplier_name` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '供应商名称',
  `batch_sn` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '批次号',
  `status` tinyint(4) DEFAULT '1' COMMENT '状态',
  `inbound_status` tinyint(4) DEFAULT '0' COMMENT '入库状态（0：未入库，1：已入库）',
  `payment_status` tinyint(4) DEFAULT '0' COMMENT '付款状态（0：未付款，1：已 付款）',
  `remark` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '备注',
  `total_amount` decimal(30,2) DEFAULT '0.00' COMMENT '总金额',
  `payed_amount` decimal(30,2) DEFAULT '0.00' COMMENT '已付款金额',
  `sort_by` int(11) DEFAULT '999' COMMENT '排序',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_user_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '创建人',
  `update_user_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '更新人',
  `tenant_id` bigint(20) DEFAULT NULL COMMENT '租户id',
  `dept_id` bigint(20) DEFAULT NULL COMMENT '创建部门',
  `currency_type_id` bigint(20) DEFAULT NULL COMMENT '币种id',
  `exchangerate` decimal(30,10) DEFAULT NULL COMMENT '汇率',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=29 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='采购单';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `wms_sales_config_item` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `sales_order_detail_id` bigint(20) DEFAULT NULL COMMENT '销售明细id',
  `spu_id` bigint(20) DEFAULT NULL COMMENT '原材料SPU id',
  `sales_order_sn` varchar(64) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '销售订单号',
  `sku_sn` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT 'sku_sn',
  `goods_name` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '商品名称',
  `goods_sn` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '货号',
  `remark` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '描述',
  `specification` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '规格',
  `goods_unit` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '单位',
  `quantity` decimal(30,6) DEFAULT NULL COMMENT '数量',
  `tenant_id` bigint(20) DEFAULT NULL COMMENT '租户id',
  `type` tinyint(4) DEFAULT '0' COMMENT '类型（0：销售，1：采购）',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=178 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='产品配置清单';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `wms_sales_order` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `order_sn` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '单号',
  `user_id` bigint(20) DEFAULT NULL COMMENT '销售员id',
  `user_name` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '销售员姓名',
  `occur_time` datetime DEFAULT NULL COMMENT '销售时间',
  `relate_contract_id` bigint(20) DEFAULT NULL COMMENT '关联合同id',
  `relate_contract_name` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '关联合同名称',
  `customer_id` bigint(20) DEFAULT NULL COMMENT '客户id',
  `customer_name` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '客户名称',
  `is_middleman` tinyint(4) DEFAULT NULL COMMENT '是否中间商',
  `middleman_id` bigint(20) DEFAULT NULL COMMENT '中间商id',
  `is_foreign_trade_cop` tinyint(4) DEFAULT NULL COMMENT '是否有外贸公司',
  `foreign_trade_cop_name` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '外贸公司名称',
  `middleman_name` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '中间商名称',
  `foreign_trade_cop_id` bigint(20) DEFAULT NULL COMMENT '外贸公司id',
  `status` tinyint(4) DEFAULT '1' COMMENT '状态',
  `outbound_status` tinyint(4) DEFAULT '0' COMMENT '出库状态（0：未出库，1：已出库）',
  `payment_status` tinyint(4) DEFAULT '0' COMMENT '收款状态（0：未收款，1：已收款）',
  `total_amount` decimal(30,2) DEFAULT '0.00' COMMENT '总金额',
  `payed_amount` decimal(30,2) DEFAULT '0.00' COMMENT '已收款金额',
  `remark` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '备注',
  `sort_by` int(11) DEFAULT NULL COMMENT '排序',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_user_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '创建人',
  `update_user_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '更新人',
  `tenant_id` bigint(20) DEFAULT NULL COMMENT '租户id',
  `dept_id` bigint(20) DEFAULT NULL COMMENT '创建部门',
  `is_include_tax` tinyint(4) DEFAULT '1' COMMENT '是否含税（0：否，1：是）',
  `type` tinyint(4) DEFAULT '0' COMMENT '类型（0：销售，1：挂账，2：赠送）',
  `usage_info` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '用途',
  `currency_type_id` bigint(20) DEFAULT NULL COMMENT '币种id',
  `exchangerate` decimal(30,10) DEFAULT NULL COMMENT '汇率',
  `storehouse_id` bigint(20) DEFAULT NULL COMMENT '仓库id',
  `company_Id` bigint(20) DEFAULT NULL COMMENT '公司Id',
  `pay_day` int(11) DEFAULT NULL COMMENT '付款天数',
  `pack_number` int(11) DEFAULT NULL COMMENT '包装数量',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='销售单';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `wms_sales_order_detail` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `order_id` bigint(20) DEFAULT NULL COMMENT '销售单id',
  `order_sn` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '销售单单号',
  `spu_id` bigint(20) DEFAULT NULL COMMENT '商品id',
  `goods_name` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '商品名称',
  `goods_unit` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '单位',
  `sku_sn` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT 'sku_sn',
  `specification` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '规格',
  `price` decimal(30,4) DEFAULT NULL COMMENT '销售价格',
  `cost_price` decimal(30,4) DEFAULT NULL,
  `quantity` decimal(30,4) DEFAULT NULL COMMENT '销售数量',
  `outbound_quantity` decimal(30,4) DEFAULT '0.0000' COMMENT '已出库数量',
  `remark` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '备注',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_user_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '创建人',
  `update_user_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '更新人',
  `tenant_id` bigint(20) DEFAULT NULL COMMENT '租户id',
  `display_goods_name` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '显示商品名称',
  `is_main_product` tinyint(4) DEFAULT '1' COMMENT '是否主机（0：否，1：是）',
  `currency_type_id` bigint(20) DEFAULT NULL COMMENT '币种',
  `exchangerate` decimal(30,10) DEFAULT NULL COMMENT '汇率',
  `foreign_price` decimal(30,4) DEFAULT NULL COMMENT '外币价格',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='销售单明细';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `wms_sku` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `sku_sn` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT 'sku_sn',
  `spu_id` bigint(20) DEFAULT NULL COMMENT '商品id',
  `goods_name` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '商品名称',
  `barcode` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '条码',
  `specification` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '规格',
  `buy_price` decimal(11,2) DEFAULT '0.00' COMMENT '进价',
  `retail_price` decimal(11,2) DEFAULT '0.00' COMMENT '售价',
  `batch_price` decimal(11,2) DEFAULT '0.00' COMMENT '批发价',
  `weight` decimal(30,4) DEFAULT '0.0000' COMMENT '重量',
  `first_pinyin` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '首字母拼音',
  `full_pinyin` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '全拼音',
  `tenant_id` bigint(20) DEFAULT NULL COMMENT '租户id',
  `alert_stock_threshold` decimal(11,2) DEFAULT NULL COMMENT '库存预警阈值',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=1087 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='sku';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `wms_spu` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `name` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '名称',
  `goods_unit` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '单位',
  `category_id` bigint(20) DEFAULT NULL COMMENT '类目_id',
  `category_name` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '类目',
  `brand_id` bigint(20) DEFAULT NULL COMMENT '品牌id',
  `brand_name` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '品牌名称',
  `goods_sn` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '货号',
  `model` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '型号',
  `channel` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '渠道',
  `img_url` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '图片',
  `remark` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '备注',
  `is_deleted` tinyint(4) DEFAULT '0' COMMENT '是否删除',
  `first_pinyin` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '首字母拼音',
  `full_pinyin` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '全拼音',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `update_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_user_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '创建人',
  `update_user_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '更新人',
  `tenant_id` bigint(20) DEFAULT NULL COMMENT '租户id',
  `dept_id` bigint(128) DEFAULT NULL COMMENT '创建部门',
  `spu_sn` varchar(64) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT 'spuSn',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=768 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='spu';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `wms_spu_attribute` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `spu_id` bigint(20) DEFAULT NULL COMMENT '商品id',
  `attribute_def_id` bigint(20) DEFAULT NULL COMMENT '属性定义id',
  `attribute_type` tinyint(4) DEFAULT NULL COMMENT '属性类型（0：文本，1：textarea，2：日期，3：金额，4：数字）',
  `attribute_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '商品属性名',
  `text_value` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '文本属性值',
  `datetime_value` datetime DEFAULT NULL COMMENT '日期属性值',
  `amount_value` decimal(11,2) DEFAULT NULL COMMENT '金额属性值',
  `number_value` int(11) DEFAULT NULL COMMENT '数字属性值',
  `tenant_id` bigint(20) DEFAULT NULL COMMENT '租户id',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='商品属性';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `wms_stockpile` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `storehouse_id` bigint(20) DEFAULT NULL COMMENT '仓库id',
  `storehouse_name` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '仓库名称',
  `spu_id` bigint(20) DEFAULT NULL COMMENT '商品id',
  `goods_sn` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '货号',
  `goods_name` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '商品名称',
  `batch_sn` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '批次号',
  `batch_time` datetime DEFAULT NULL COMMENT '批次时间',
  `goods_unit` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '单位',
  `sku_sn` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT 'sku_sn',
  `barcode` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '条码',
  `specification` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '规格',
  `stock` decimal(30,4) DEFAULT '0.0000' COMMENT '库存',
  `remark` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '备注',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_user_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '创建人',
  `update_user_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '更新人',
  `tenant_id` bigint(20) DEFAULT NULL COMMENT '租户id',
  PRIMARY KEY (`id`),
  UNIQUE KEY `wms_stockpile_storehouse_id_sku_sn_uindex` (`storehouse_id`,`sku_sn`)
) ENGINE=InnoDB AUTO_INCREMENT=1028 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='库存';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `wms_stockpile_frozen` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `sku_sn` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT 'sku_sn',
  `spu_id` bigint(20) DEFAULT NULL COMMENT '商品id',
  `frozen_quantity` decimal(30,2) DEFAULT '0.00' COMMENT '冻结库存数量',
  `tenant_id` bigint(20) DEFAULT NULL COMMENT '租户id',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `wms_stockpile_log` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `stockpile_id` bigint(20) DEFAULT NULL COMMENT '库存id',
  `storehouse_id` bigint(20) DEFAULT NULL COMMENT '仓库id',
  `storehouse_name` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '仓库名称',
  `spu_id` bigint(20) DEFAULT NULL COMMENT '商品id',
  `goods_sn` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '货号',
  `goods_name` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '商品名称',
  `batch_sn` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '批次号',
  `goods_unit` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '单位',
  `sku_sn` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT 'sku_sn',
  `barcode` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '条码',
  `specification` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '规格',
  `change_stock` decimal(30,4) DEFAULT NULL COMMENT '变更库存',
  `stock` decimal(30,4) DEFAULT NULL COMMENT '变更后库存',
  `operate_type` tinyint(4) DEFAULT NULL COMMENT '增加_减少(0：减少，1：增加)',
  `operate_time` datetime DEFAULT NULL COMMENT '变更时间',
  `relate_id` bigint(20) DEFAULT NULL COMMENT '关联单据id',
  `remark` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '备注',
  `tenant_id` bigint(20) DEFAULT NULL COMMENT '租户id',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=638 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='库存变更日志';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `wms_storehouse_user` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `storehouse_id` bigint(20) DEFAULT NULL COMMENT '仓库id',
  `user_id` bigint(20) DEFAULT NULL COMMENT '人员id',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_user_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '创建人',
  `update_user_name` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '更新人',
  `tenant_id` bigint(20) DEFAULT NULL COMMENT '租户id',
  `dept_id` varchar(128) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '创建部门',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=24 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='仓库人员表';
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `wms_unit_conversion` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `spu_id` bigint(20) DEFAULT NULL COMMENT 'spuId',
  `unit` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '单位',
  `conversion` decimal(11,2) DEFAULT '1.00' COMMENT '转换',
  `is_min` tinyint(4) DEFAULT NULL COMMENT '是否最小单位',
  `tenant_id` bigint(20) DEFAULT NULL COMMENT '租户id',
  `spu_sn` varchar(64) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT 'spuSn',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=8 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='单位转换';
/*!40101 SET character_set_client = @saved_cs_client */;
