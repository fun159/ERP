USE db_vee_erp_wf;

CREATE TABLE IF NOT EXISTS wms_product_plan_inbound_request (
    id BIGINT NOT NULL AUTO_INCREMENT,
    product_plan_item_id BIGINT NOT NULL,
    quantity DECIMAL(30,4) NOT NULL,
    qualified_quantity DECIMAL(30,4) NOT NULL,
    requested_by BIGINT NOT NULL,
    requested_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    confirmed_at TIMESTAMP NULL DEFAULT NULL,
    PRIMARY KEY (id),
    INDEX idx_product_plan_inbound_request_item (product_plan_item_id, id),
    CONSTRAINT fk_product_plan_inbound_request_result FOREIGN KEY (product_plan_item_id)
        REFERENCES wms_product_plan_result (product_plan_item_id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
