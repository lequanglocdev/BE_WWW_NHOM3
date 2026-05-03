package fit.iuh.se.controllers;

import fit.iuh.se.dtos.CategoryRevenueDTO;
import fit.iuh.se.dtos.PaymentMethodStatDTO;
import fit.iuh.se.dtos.TopProductDTO;
import fit.iuh.se.services.DashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/admin/dashboard")
@RequiredArgsConstructor
public class DashboardController {

    private final DashboardService dashboardService;

    /**
     * GET /api/admin/dashboard/summary?from=2024-01-01&to=2024-12-31
     * Trả về: totalRevenue, totalOrders, avgOrderValue
     */
    @GetMapping("/summary")
    public ResponseEntity<Map<String, Object>> getSummary(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate from,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate to) {

        LocalDateTime fromDt = from.atStartOfDay();
        LocalDateTime toDt   = to.atTime(23, 59, 59);

        BigDecimal revenue    = dashboardService.getTotalRevenue(fromDt, toDt);
        Long       orders     = dashboardService.getTotalOrders(fromDt, toDt);
        BigDecimal avgOrder   = orders > 0
                ? revenue.divide(BigDecimal.valueOf(orders), 0, java.math.RoundingMode.HALF_UP)
                : BigDecimal.ZERO;

        return ResponseEntity.ok(Map.of(
                "totalRevenue",   revenue,
                "totalOrders",    orders,
                "avgOrderValue",  avgOrder
        ));
    }

    /**
     * GET /api/admin/dashboard/payment-methods?from=...&to=...
     */
    @GetMapping("/payment-methods")
    public ResponseEntity<List<PaymentMethodStatDTO>> getPaymentMethods(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate from,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate to) {

        return ResponseEntity.ok(dashboardService.getStatsByPaymentMethod(
                from.atStartOfDay(), to.atTime(23, 59, 59)));
    }

    /**
     * GET /api/admin/dashboard/categories?from=...&to=...
     */
    @GetMapping("/categories")
    public ResponseEntity<List<CategoryRevenueDTO>> getCategories(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate from,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate to) {

        return ResponseEntity.ok(dashboardService.getRevenueByCategory(
                from.atStartOfDay(), to.atTime(23, 59, 59)));
    }

    /**
     * GET /api/admin/dashboard/top-products?from=...&to=...&limit=5
     */
    @GetMapping("/top-products")
    public ResponseEntity<List<TopProductDTO>> getTopProducts(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate from,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate to,
            @RequestParam(defaultValue = "5") int limit) {

        return ResponseEntity.ok(dashboardService.getTopProducts(
                from.atStartOfDay(), to.atTime(23, 59, 59), limit));
    }
}