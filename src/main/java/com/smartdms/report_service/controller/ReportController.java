package com.smartdms.report_service.controller;

import com.smartdms.report_service.dto.*;
import com.smartdms.report_service.service.ReportService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/reports")
@RequiredArgsConstructor
public class ReportController {

    private final ReportService reportService;

    // 1. GET /api/reports/sales-summary?fromDate=2026-06-01&toDate=2026-07-05
    @GetMapping("/sales-summary")
    public ResponseEntity<List<SalesSummaryReport>> getSalesSummary(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fromDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate toDate) {
        return ResponseEntity.ok(reportService.getSalesSummary(fromDate, toDate));
    }

    // 2. GET /api/reports/top-customers?fromDate=...&toDate=...&limit=10
    @GetMapping("/top-customers")
    public ResponseEntity<List<TopCustomerReport>> getTopCustomers(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fromDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate toDate,
            @RequestParam(defaultValue = "10") int limit) {
        return ResponseEntity.ok(reportService.getTopCustomers(fromDate, toDate, limit));
    }

    // 3. GET /api/reports/top-products?fromDate=...&toDate=...&limit=10
    @GetMapping("/top-products")
    public ResponseEntity<List<TopProductReport>> getTopProducts(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fromDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate toDate,
            @RequestParam(defaultValue = "10") int limit) {
        return ResponseEntity.ok(reportService.getTopProducts(fromDate, toDate, limit));
    }

    // 4. GET /api/reports/salesman-sales?fromDate=...&toDate=...
    @GetMapping("/salesman-sales")
    public ResponseEntity<List<SalesmanSalesReport>> getSalesmanSales(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fromDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate toDate) {
        return ResponseEntity.ok(reportService.getSalesmanSales(fromDate, toDate));
    }

    // 5. GET /api/reports/outstanding-invoices
    @GetMapping("/outstanding-invoices")
    public ResponseEntity<List<OutstandingInvoiceReport>> getOutstandingInvoices() {
        return ResponseEntity.ok(reportService.getOutstandingInvoices());
    }

    // 6. GET /api/reports/stock-on-hand      or ?sdId=3
    @GetMapping("/stock-on-hand")
    public ResponseEntity<List<StockOnHandReport>> getStockOnHand(
            @RequestParam(required = false) Long sdId) {
        return ResponseEntity.ok(reportService.getStockOnHand(sdId));
    }

    // 7. GET /api/reports/collection-summary?fromDate=...&toDate=...
    @GetMapping("/collection-summary")
    public ResponseEntity<List<CollectionSummaryReport>> getCollectionSummary(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fromDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate toDate) {
        return ResponseEntity.ok(reportService.getCollectionSummary(fromDate, toDate));
    }

    // 8. GET /api/reports/collections-by-collector?fromDate=...&toDate=...
    @GetMapping("/collections-by-collector")
    public ResponseEntity<List<CollectorCollectionReport>> getCollectionsByCollector(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fromDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate toDate) {
        return ResponseEntity.ok(reportService.getCollectionsByCollector(fromDate, toDate));
    }

    // 9. GET /api/reports/delivery-status-summary?fromDate=...&toDate=...
    @GetMapping("/delivery-status-summary")
    public ResponseEntity<List<DeliveryStatusReport>> getDeliveryStatusSummary(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fromDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate toDate) {
        return ResponseEntity.ok(reportService.getDeliveryStatusSummary(fromDate, toDate));
    }

    // 10. GET /api/reports/driver-performance?fromDate=...&toDate=...
    @GetMapping("/driver-performance")
    public ResponseEntity<List<DriverPerformanceReport>> getDriverPerformance(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fromDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate toDate) {
        return ResponseEntity.ok(reportService.getDriverPerformance(fromDate, toDate));
    }

    // 11. GET /api/reports/customer-balances
    @GetMapping("/customer-balances")
    public ResponseEntity<List<CustomerBalanceReport>> getCustomerBalances() {
        return ResponseEntity.ok(reportService.getCustomerBalances());
    }

    // 12. GET /api/reports/sales-by-category?fromDate=...&toDate=...
    @GetMapping("/sales-by-category")
    public ResponseEntity<List<CategorySalesReport>> getSalesByCategory(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fromDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate toDate) {
        return ResponseEntity.ok(reportService.getSalesByCategory(fromDate, toDate));
    }

    // 13. GET /api/reports/warehouse-stock      or ?warehouseId=1
    @GetMapping("/warehouse-stock")
    public ResponseEntity<List<WarehouseStockReport>> getWarehouseStock(
            @RequestParam(required = false) Long warehouseId) {
        return ResponseEntity.ok(reportService.getWarehouseStock(warehouseId));
    }

    // 14. GET /api/reports/low-stock
    @GetMapping("/low-stock")
    public ResponseEntity<List<LowStockReport>> getLowStock() {
        return ResponseEntity.ok(reportService.getLowStock());
    }

    // 15. GET /api/reports/customer-checkins?fromDate=...&toDate=...
    @GetMapping("/customer-checkins")
    public ResponseEntity<List<CustomerCheckinReport>> getCustomerCheckins(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fromDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate toDate) {
        return ResponseEntity.ok(reportService.getCustomerCheckins(fromDate, toDate));
    }
}
