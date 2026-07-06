package com.smartdms.report_service.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CustomerCheckinReport {
    private Long salesmanId;
    private String salesmanName;
    private Long totalCheckins;
    private Long uniqueCustomers;
}
