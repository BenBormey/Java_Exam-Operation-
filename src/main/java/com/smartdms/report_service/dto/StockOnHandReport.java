package com.smartdms.report_service.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class StockOnHandReport {
    private Long sdId;
    private String sdName;
    private Long productId;
    private String productName;
    private String unit;
    private Integer qtyOnHand;
    private Integer reorderLevel;
    private Boolean lowStock;
}