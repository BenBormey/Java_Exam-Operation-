package com.smartdms.report_service.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter

@NoArgsConstructor
@AllArgsConstructor
public class SalesSummaryReport {

    private LocalDate orderDate;
    private Long totalOrders;
    private BigDecimal totalAmount;

}
