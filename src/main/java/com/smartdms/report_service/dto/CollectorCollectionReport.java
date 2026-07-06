package com.smartdms.report_service.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CollectorCollectionReport {
    private Long collectorId;
    private String collectorName;
    private Long totalCollections;
    private BigDecimal totalAmount;
}
