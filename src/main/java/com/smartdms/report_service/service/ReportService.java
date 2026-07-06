package com.smartdms.report_service.service;

import com.smartdms.report_service.dto.*;

import java.time.LocalDate;
import java.util.List;

public interface ReportService {
    List<SalesSummaryReport> getSalesSummary(LocalDate fromDate, LocalDate toDate);
    List<TopCustomerReport> getTopCustomers(LocalDate fromDate, LocalDate toDate, int limit);
    List<TopProductReport> getTopProducts(LocalDate fromDate, LocalDate toDate, int limit);
    List<SalesmanSalesReport> getSalesmanSales(LocalDate fromDate, LocalDate toDate);
    List<OutstandingInvoiceReport> getOutstandingInvoices();
    List<StockOnHandReport> getStockOnHand(Long sdId);
    List<CollectionSummaryReport> getCollectionSummary(LocalDate fromDate, LocalDate toDate);
    List<CollectorCollectionReport> getCollectionsByCollector(LocalDate fromDate, LocalDate toDate);
    List<DeliveryStatusReport> getDeliveryStatusSummary(LocalDate fromDate, LocalDate toDate);
    List<DriverPerformanceReport> getDriverPerformance(LocalDate fromDate, LocalDate toDate);
    List<CustomerBalanceReport> getCustomerBalances();
    List<CategorySalesReport> getSalesByCategory(LocalDate fromDate, LocalDate toDate);
    List<WarehouseStockReport> getWarehouseStock(Long warehouseId);
    List<LowStockReport> getLowStock();
    List<CustomerCheckinReport> getCustomerCheckins(LocalDate fromDate, LocalDate toDate);
}
