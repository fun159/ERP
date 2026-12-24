USE db_vee_erp_wf;

CREATE TABLE IF NOT EXISTS wms_product_plan_result (
    product_plan_item_id BIGINT NOT NULL,
    actual_quantity DECIMAL(30,4) NOT NULL,
    qualified_quantity DECIMAL(30,4) NOT NULL,
    rejected_quantity DECIMAL(30,4) NOT NULL,
    remark VARCHAR(200) DEFAULT NULL,
    PRIMARY KEY (product_plan_item_id),
    CONSTRAINT fk_product_plan_result_item FOREIGN KEY (product_plan_item_id)
        REFERENCES wms_product_plan_item (id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
