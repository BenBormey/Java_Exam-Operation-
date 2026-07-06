package com.smartdms.report_service.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CollectionSummaryReport {
    private LocalDate collectionDate;
    private Long totalCollections;
    private BigDecimal totalAmount;
}
