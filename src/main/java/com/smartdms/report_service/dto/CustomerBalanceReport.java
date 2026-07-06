package com.smartdms.report_service.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CustomerBalanceReport {
    private Long customerId;
    private String customerCode;
    private String customerName;
    private BigDecimal creditLimit;
    private BigDecimal balanceDue;
    private Boolean overLimit;
}
