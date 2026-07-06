package com.smartdms.report_service.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DriverPerformanceReport {
    private Long driverId;
    private String driverName;
    private Long totalDeliveries;
    private Long completedDeliveries;
    private Long pendingDeliveries;
}
