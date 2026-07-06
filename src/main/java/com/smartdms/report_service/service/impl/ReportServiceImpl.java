package com.smartdms.report_service.service.impl;

import com.smartdms.report_service.dto.*;
import com.smartdms.report_service.repository.ReportRepository;
import com.smartdms.report_service.service.ReportService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReportServiceImpl implements ReportService {

    private final ReportRepository reportRepository;

    private void validateDateRange(LocalDate fromDate, LocalDate toDate) {
        if (fromDate.isAfter(toDate)) {
            throw new IllegalArgumentException("fromDate must be before or equal to toDate");
        }
    }

    @Override
    public List<SalesSummaryReport> getSalesSummary(LocalDate fromDate, LocalDate toDate) {
        validateDateRange(fromDate, toDate);
        return reportRepository.getSalesSummary(fromDate, toDate);
    }

    @Override
    public List<TopCustomerReport> getTopCustomers(LocalDate fromDate, LocalDate toDate, int limit) {
        validateDateRange(fromDate, toDate);
        return reportRepository.getTopCustomers(fromDate, toDate, limit);
    }

    @Override
    public List<TopProductReport> getTopProducts(LocalDate fromDate, LocalDate toDate, int limit) {
        validateDateRange(fromDate, toDate);
        return reportRepository.getTopProducts(fromDate, toDate, limit);
    }

    @Override
    public List<SalesmanSalesReport> getSalesmanSales(LocalDate fromDate, LocalDate toDate) {
        validateDateRange(fromDate, toDate);
        return reportRepository.getSalesmanSales(fromDate, toDate);
    }

    @Override
    public List<OutstandingInvoiceReport> getOutstandingInvoices() {
        return reportRepository.getOutstandingInvoices();
    }

    @Override
    public List<StockOnHandReport> getStockOnHand(Long sdId) {
        return reportRepository.getStockOnHand(sdId);
    }

    @Override
    public List<CollectionSummaryReport> getCollectionSummary(LocalDate fromDate, LocalDate toDate) {
        validateDateRange(fromDate, toDate);
        return reportRepository.getCollectionSummary(fromDate, toDate);
    }

    @Override
    public List<CollectorCollectionReport> getCollectionsByCollector(LocalDate fromDate, LocalDate toDate) {
        validateDateRange(fromDate, toDate);
        return reportRepository.getCollectionsByCollector(fromDate, toDate);
    }

    @Override
    public List<DeliveryStatusReport> getDeliveryStatusSummary(LocalDate fromDate, LocalDate toDate) {
        validateDateRange(fromDate, toDate);
        return reportRepository.getDeliveryStatusSummary(fromDate, toDate);
    }

    @Override
    public List<DriverPerformanceReport> getDriverPerformance(LocalDate fromDate, LocalDate toDate) {
        validateDateRange(fromDate, toDate);
        return reportRepository.getDriverPerformance(fromDate, toDate);
    }

    @Override
    public List<CustomerBalanceReport> getCustomerBalances() {
        return reportRepository.getCustomerBalances();
    }

    @Override
    public List<CategorySalesReport> getSalesByCategory(LocalDate fromDate, LocalDate toDate) {
        validateDateRange(fromDate, toDate);
        return reportRepository.getSalesByCategory(fromDate, toDate);
    }

    @Override
    public List<WarehouseStockReport> getWarehouseStock(Long warehouseId) {
        return reportRepository.getWarehouseStock(warehouseId);
    }

    @Override
    public List<LowStockReport> getLowStock() {
        return reportRepository.getLowStock();
    }

    @Override
    public List<CustomerCheckinReport> getCustomerCheckins(LocalDate fromDate, LocalDate toDate) {
        validateDateRange(fromDate, toDate);
        return reportRepository.getCustomerCheckins(fromDate, toDate);
    }
}
