package com.smartdms.report_service.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class WarehouseStockReport {
    private Long warehouseId;
    private String warehouseName;
    private Long productId;
    private String productName;
    private String unit;
    private Integer qtyOnHand;
}
