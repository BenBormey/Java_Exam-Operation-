package com.smartdms.report_service.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TopCustomerReport {
    private Long customerId;
    private String customerCode;
    private String customerName;
    private Long totalOrders;
    private BigDecimal totalAmount;
}