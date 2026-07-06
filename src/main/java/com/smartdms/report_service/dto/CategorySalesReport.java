package com.smartdms.report_service.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CategorySalesReport {
    private Long categoryId;
    private String categoryName;
    private Long totalQty;
    private BigDecimal totalAmount;
}
