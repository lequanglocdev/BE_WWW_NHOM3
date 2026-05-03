package fit.iuh.se.services;

import fit.iuh.se.dtos.*;
import fit.iuh.se.repositories.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class RevenueService {

    private final OrderRepository orderRepository;

    public RevenueStatsDTO getStats(LocalDate from, LocalDate to, int topN) {
        LocalDateTime fromDt = from.atStartOfDay();
        LocalDateTime toDt   = to.atTime(23, 59, 59);

        // Tổng doanh thu & đơn hàng
        BigDecimal totalRevenue = orderRepository.getTotalRevenue(fromDt, toDt);
        Long totalOrders        = orderRepository.getTotalOrders(fromDt, toDt);

        // Theo phương thức thanh toán
        List<PaymentMethodStatDTO> byPayment = orderRepository
                .getStatsByPaymentMethod(fromDt, toDt)
                .stream()
                .map(row -> new PaymentMethodStatDTO(
                        row[0].toString(),                          // paymentMethod (enum)
                        ((Number) row[1]).longValue(),              // orderCount
                        new BigDecimal(row[2].toString())           // revenue
                ))
                .toList();

        // Theo danh mục
        List<CategoryRevenueDTO> byCategory = orderRepository
                .getRevenueByCategory(fromDt, toDt)
                .stream()
                .map(row -> new CategoryRevenueDTO(
                        (String) row[0],                            // categoryName
                        new BigDecimal(row[1].toString()),          // revenue
                        ((Number) row[2]).longValue()               // quantitySold
                ))
                .toList();

        // Top sản phẩm
        List<TopProductDTO> topProducts = orderRepository
                .getTopProducts(fromDt, toDt, PageRequest.of(0, topN))
                .stream()
                .map(row -> new TopProductDTO(
                        ((Number) row[0]).longValue(),              // productId
                        (String) row[1],                            // productName
                        ((Number) row[2]).longValue(),              // quantitySold
                        new BigDecimal(row[3].toString())           // revenue
                ))
                .toList();

        return new RevenueStatsDTO(totalRevenue, totalOrders, byPayment, byCategory, topProducts);
    }
}