package com.smartdms.report_service.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SalesmanSalesReport {
    private Long salesmanId;
    private String salesmanName;
    private Long totalOrders;
    private BigDecimal totalAmount;
}