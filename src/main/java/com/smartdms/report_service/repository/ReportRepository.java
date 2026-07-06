package com.smartdms.report_service.repository;

import com.smartdms.report_service.dto.*;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.List;

@Repository
@RequiredArgsConstructor
public class ReportRepository {

    private final JdbcTemplate jdbcTemplate;

    // 1. Sales Summary by day
    public List<SalesSummaryReport> getSalesSummary(LocalDate fromDate, LocalDate toDate) {
        String sql = """
            SELECT CAST(so.order_date AS date) AS order_date,
                   COUNT(so.id)                AS total_orders,
                   COALESCE(SUM(so.total_amount), 0) AS total_amount
            FROM dms.sales_orders so
            WHERE CAST(so.order_date AS date) BETWEEN ? AND ?
              AND so.status <> 'CANCELLED'
            GROUP BY CAST(so.order_date AS date)
            ORDER BY order_date
            """;
        return jdbcTemplate.query(sql, (rs, i) -> new SalesSummaryReport(
                rs.getObject("order_date", LocalDate.class),
                rs.getLong("total_orders"),
                rs.getBigDecimal("total_amount")
        ), fromDate, toDate);
    }

    // 2. Top Customers
    public List<TopCustomerReport> getTopCustomers(LocalDate fromDate, LocalDate toDate, int limit) {
        String sql = """
            SELECT c.id            AS customer_id,
                   c.customer_code,
                   c.customer_name,
                   COUNT(so.id)    AS total_orders,
                   COALESCE(SUM(so.total_amount), 0) AS total_amount
            FROM dms.sales_orders so
            JOIN dms.customers c ON c.id = so.customer_id
            WHERE CAST(so.order_date AS date) BETWEEN ? AND ?
              AND so.status <> 'CANCELLED'
            GROUP BY c.id, c.customer_code, c.customer_name
            ORDER BY total_amount DESC
            LIMIT ?
            """;
        return jdbcTemplate.query(sql, (rs, i) -> new TopCustomerReport(
                rs.getLong("customer_id"),
                rs.getString("customer_code"),
                rs.getString("customer_name"),
                rs.getLong("total_orders"),
                rs.getBigDecimal("total_amount")
        ), fromDate, toDate, limit);
    }

    // 3. Top Products
    public List<TopProductReport> getTopProducts(LocalDate fromDate, LocalDate toDate, int limit) {
        String sql = """
            SELECT p.id           AS product_id,
                   p.product_name,
                   p.unit,
                   COALESCE(SUM(soi.qty), 0)        AS total_qty,
                   COALESCE(SUM(soi.line_total), 0) AS total_amount
            FROM dms.sales_order_items soi
            JOIN dms.sales_orders so ON so.id = soi.sales_order_id
            JOIN dms.products p      ON p.id = soi.product_id
            WHERE CAST(so.order_date AS date) BETWEEN ? AND ?
              AND so.status <> 'CANCELLED'
            GROUP BY p.id, p.product_name, p.unit
            ORDER BY total_qty DESC
            LIMIT ?
            """;
        return jdbcTemplate.query(sql, (rs, i) -> new TopProductReport(
                rs.getLong("product_id"),
                rs.getString("product_name"),
                rs.getString("unit"),
                rs.getLong("total_qty"),
                rs.getBigDecimal("total_amount")
        ), fromDate, toDate, limit);
    }

    // 4. Salesman Sales
    public List<SalesmanSalesReport> getSalesmanSales(LocalDate fromDate, LocalDate toDate) {
        String sql = """
            SELECT u.id           AS salesman_id,
                   u.full_name    AS salesman_name,
                   COUNT(so.id)   AS total_orders,
                   COALESCE(SUM(so.total_amount), 0) AS total_amount
            FROM dms.sales_orders so
            JOIN dms.users u ON u.id = so.salesman_id
            WHERE CAST(so.order_date AS date) BETWEEN ? AND ?
              AND so.status <> 'CANCELLED'
            GROUP BY u.id, u.full_name
            ORDER BY total_amount DESC
            """;
        return jdbcTemplate.query(sql, (rs, i) -> new SalesmanSalesReport(
                rs.getLong("salesman_id"),
                rs.getString("salesman_name"),
                rs.getLong("total_orders"),
                rs.getBigDecimal("total_amount")
        ), fromDate, toDate);
    }

    // 5. Outstanding Invoices
    public List<OutstandingInvoiceReport> getOutstandingInvoices() {
        String sql = """
            SELECT i.id AS invoice_id,
                   i.invoice_no,
                   c.customer_name,
                   i.invoice_date,
                   i.total_amount,
                   i.paid_amount,
                   (i.total_amount - i.paid_amount) AS outstanding,
                   i.status
            FROM dms.invoices i
            JOIN dms.customers c ON c.id = i.customer_id
            WHERE i.total_amount > i.paid_amount
              AND i.status <> 'CANCELLED'
            ORDER BY i.invoice_date
            """;
        return jdbcTemplate.query(sql, (rs, i) -> new OutstandingInvoiceReport(
                rs.getLong("invoice_id"),
                rs.getString("invoice_no"),
                rs.getString("customer_name"),
                rs.getObject("invoice_date", OffsetDateTime.class),
                rs.getBigDecimal("total_amount"),
                rs.getBigDecimal("paid_amount"),
                rs.getBigDecimal("outstanding"),
                rs.getString("status")
        ));
    }

    // 6. Stock On Hand per SD
    public List<StockOnHandReport> getStockOnHand(Long sdId) {
        String sql = """
            SELECT s.sd_id,
                   u.full_name AS sd_name,
                   p.id        AS product_id,
                   p.product_name,
                   p.unit,
                   s.qty_on_hand,
                   p.reorder_level,
                   (s.qty_on_hand <= p.reorder_level) AS low_stock
            FROM dms.stocks s
            JOIN dms.products p ON p.id = s.product_id
            JOIN dms.users u    ON u.id = s.sd_id
            WHERE (?::bigint IS NULL OR s.sd_id = ?::bigint)
            ORDER BY u.full_name, p.product_name
            """;
        return jdbcTemplate.query(sql, (rs, i) -> new StockOnHandReport(
                rs.getLong("sd_id"),
                rs.getString("sd_name"),
                rs.getLong("product_id"),
                rs.getString("product_name"),
                rs.getString("unit"),
                rs.getInt("qty_on_hand"),
                rs.getInt("reorder_level"),
                rs.getBoolean("low_stock")
        ), sdId, sdId);
    }

    // 7. Collection Summary by day
    public List<CollectionSummaryReport> getCollectionSummary(LocalDate fromDate, LocalDate toDate) {
        String sql = """
            SELECT CAST(col.collection_date AS date) AS collection_date,
                   COUNT(col.id)                     AS total_collections,
                   COALESCE(SUM(col.amount), 0)      AS total_amount
            FROM dms.collections col
            WHERE CAST(col.collection_date AS date) BETWEEN ? AND ?
            GROUP BY CAST(col.collection_date AS date)
            ORDER BY collection_date
            """;
        return jdbcTemplate.query(sql, (rs, i) -> new CollectionSummaryReport(
                rs.getObject("collection_date", LocalDate.class),
                rs.getLong("total_collections"),
                rs.getBigDecimal("total_amount")
        ), fromDate, toDate);
    }

    // 8. Collections by Collector
    public List<CollectorCollectionReport> getCollectionsByCollector(LocalDate fromDate, LocalDate toDate) {
        String sql = """
            SELECT u.id            AS collector_id,
                   u.full_name     AS collector_name,
                   COUNT(col.id)   AS total_collections,
                   COALESCE(SUM(col.amount), 0) AS total_amount
            FROM dms.collections col
            JOIN dms.users u ON u.id = col.collected_by
            WHERE CAST(col.collection_date AS date) BETWEEN ? AND ?
            GROUP BY u.id, u.full_name
            ORDER BY total_amount DESC
            """;
        return jdbcTemplate.query(sql, (rs, i) -> new CollectorCollectionReport(
                rs.getLong("collector_id"),
                rs.getString("collector_name"),
                rs.getLong("total_collections"),
                rs.getBigDecimal("total_amount")
        ), fromDate, toDate);
    }

    // 9. Delivery Status Summary
    public List<DeliveryStatusReport> getDeliveryStatusSummary(LocalDate fromDate, LocalDate toDate) {
        String sql = """
            SELECT d.status,
                   COUNT(d.id) AS total_deliveries
            FROM dms.deliveries d
            WHERE d.delivery_date BETWEEN ? AND ?
            GROUP BY d.status
            ORDER BY total_deliveries DESC
            """;
        return jdbcTemplate.query(sql, (rs, i) -> new DeliveryStatusReport(
                rs.getString("status"),
                rs.getLong("total_deliveries")
        ), fromDate, toDate);
    }

    // 10. Driver Performance
    public List<DriverPerformanceReport> getDriverPerformance(LocalDate fromDate, LocalDate toDate) {
        String sql = """
            SELECT u.id        AS driver_id,
                   u.full_name AS driver_name,
                   COUNT(d.id) AS total_deliveries,
                   COUNT(d.id) FILTER (WHERE d.status = 'COMPLETED') AS completed_deliveries,
                   COUNT(d.id) FILTER (WHERE d.status = 'PENDING')   AS pending_deliveries
            FROM dms.deliveries d
            JOIN dms.users u ON u.id = d.driver_id
            WHERE d.delivery_date BETWEEN ? AND ?
            GROUP BY u.id, u.full_name
            ORDER BY completed_deliveries DESC
            """;
        return jdbcTemplate.query(sql, (rs, i) -> new DriverPerformanceReport(
                rs.getLong("driver_id"),
                rs.getString("driver_name"),
                rs.getLong("total_deliveries"),
                rs.getLong("completed_deliveries"),
                rs.getLong("pending_deliveries")
        ), fromDate, toDate);
    }

    // 11. Customer Balance (credit report)
    public List<CustomerBalanceReport> getCustomerBalances() {
        String sql = """
            SELECT c.id AS customer_id,
                   c.customer_code,
                   c.customer_name,
                   c.credit_limit,
                   c.balance_due,
                   (c.balance_due > c.credit_limit) AS over_limit
            FROM dms.customers c
            WHERE c.is_deleted = false
              AND c.balance_due > 0
            ORDER BY c.balance_due DESC
            """;
        return jdbcTemplate.query(sql, (rs, i) -> new CustomerBalanceReport(
                rs.getLong("customer_id"),
                rs.getString("customer_code"),
                rs.getString("customer_name"),
                rs.getBigDecimal("credit_limit"),
                rs.getBigDecimal("balance_due"),
                rs.getBoolean("over_limit")
        ));
    }

    // 12. Sales by Category
    public List<CategorySalesReport> getSalesByCategory(LocalDate fromDate, LocalDate toDate) {
        String sql = """
            SELECT pc.id            AS category_id,
                   pc.category_name,
                   COALESCE(SUM(soi.qty), 0)        AS total_qty,
                   COALESCE(SUM(soi.line_total), 0) AS total_amount
            FROM dms.sales_order_items soi
            JOIN dms.sales_orders so       ON so.id = soi.sales_order_id
            JOIN dms.products p            ON p.id = soi.product_id
            JOIN dms.product_categories pc ON pc.id = p.category_id
            WHERE CAST(so.order_date AS date) BETWEEN ? AND ?
              AND so.status <> 'CANCELLED'
            GROUP BY pc.id, pc.category_name
            ORDER BY total_amount DESC
            """;
        return jdbcTemplate.query(sql, (rs, i) -> new CategorySalesReport(
                rs.getLong("category_id"),
                rs.getString("category_name"),
                rs.getLong("total_qty"),
                rs.getBigDecimal("total_amount")
        ), fromDate, toDate);
    }

    // 13. Warehouse Stock On Hand
    public List<WarehouseStockReport> getWarehouseStock(Long warehouseId) {
        String sql = """
            SELECT w.id  AS warehouse_id,
                   w.warehouse_name,
                   p.id  AS product_id,
                   p.product_name,
                   p.unit,
                   ws.qty_on_hand
            FROM dms.warehouse_stocks ws
            JOIN dms.warehouses w ON w.id = ws.warehouse_id
            JOIN dms.products p   ON p.id = ws.product_id
            WHERE (?::bigint IS NULL OR ws.warehouse_id = ?::bigint)
            ORDER BY w.warehouse_name, p.product_name
            """;
        return jdbcTemplate.query(sql, (rs, i) -> new WarehouseStockReport(
                rs.getLong("warehouse_id"),
                rs.getString("warehouse_name"),
                rs.getLong("product_id"),
                rs.getString("product_name"),
                rs.getString("unit"),
                rs.getInt("qty_on_hand")
        ), warehouseId, warehouseId);
    }

    // 14. Low Stock (below or equal reorder level)
    public List<LowStockReport> getLowStock() {
        String sql = """
            SELECT s.sd_id,
                   u.full_name AS sd_name,
                   p.id        AS product_id,
                   p.product_name,
                   p.unit,
                   s.qty_on_hand,
                   p.reorder_level
            FROM dms.stocks s
            JOIN dms.products p ON p.id = s.product_id
            JOIN dms.users u    ON u.id = s.sd_id
            WHERE s.qty_on_hand <= p.reorder_level
            ORDER BY s.qty_on_hand ASC
            """;
        return jdbcTemplate.query(sql, (rs, i) -> new LowStockReport(
                rs.getLong("sd_id"),
                rs.getString("sd_name"),
                rs.getLong("product_id"),
                rs.getString("product_name"),
                rs.getString("unit"),
                rs.getInt("qty_on_hand"),
                rs.getInt("reorder_level")
        ));
    }

    // 15. Customer Check-ins by Salesman
    public List<CustomerCheckinReport> getCustomerCheckins(LocalDate fromDate, LocalDate toDate) {
        String sql = """
            SELECT u.id        AS salesman_id,
                   u.full_name AS salesman_name,
                   COUNT(cc.id)                    AS total_checkins,
                   COUNT(DISTINCT cc.customer_id)  AS unique_customers
            FROM dms.customer_checkins cc
            JOIN dms.users u ON u.id = cc.salesman_id
            WHERE CAST(cc.checkin_time AS date) BETWEEN ? AND ?
            GROUP BY u.id, u.full_name
            ORDER BY total_checkins DESC
            """;
        return jdbcTemplate.query(sql, (rs, i) -> new CustomerCheckinReport(
                rs.getLong("salesman_id"),
                rs.getString("salesman_name"),
                rs.getLong("total_checkins"),
                rs.getLong("unique_customers")
        ), fromDate, toDate);
    }
}
