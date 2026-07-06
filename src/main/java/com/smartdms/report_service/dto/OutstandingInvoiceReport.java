package com.smartdms.report_service.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OutstandingInvoiceReport {
    private Long invoiceId;
    private String invoiceNo;
    private String customerName;
    private OffsetDateTime invoiceDate;
    private BigDecimal totalAmount;
    private BigDecimal paidAmount;
    private BigDecimal outstanding;
    private String status;
}