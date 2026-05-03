package fit.iuh.se.services;

import fit.iuh.se.dtos.CategoryRevenueDTO;
import fit.iuh.se.dtos.PaymentMethodStatDTO;
import fit.iuh.se.dtos.TopProductDTO;
import fit.iuh.se.repositories.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DashboardService {

    private final OrderRepository orderRepository;

    public BigDecimal getTotalRevenue(LocalDateTime from, LocalDateTime to) {
        BigDecimal result = orderRepository.getTotalRevenue(from, to);
        return result != null ? result : BigDecimal.ZERO;
    }

    public Long getTotalOrders(LocalDateTime from, LocalDateTime to) {
        Long result = orderRepository.getTotalOrders(from, to);
        return result != null ? result : 0L;
    }

    public List<PaymentMethodStatDTO> getStatsByPaymentMethod(LocalDateTime from, LocalDateTime to) {
        return orderRepository.getStatsByPaymentMethod(from, to)
                .stream()
                .map(row -> new PaymentMethodStatDTO(
                        row[0] != null ? row[0].toString() : "Không xác định",
                        ((Number) row[1]).longValue(),
                        (BigDecimal) row[2]
                ))
                .collect(Collectors.toList());
    }

    public List<CategoryRevenueDTO> getRevenueByCategory(LocalDateTime from, LocalDateTime to) {
        return orderRepository.getRevenueByCategory(from, to)
                .stream()
                .map(row -> new CategoryRevenueDTO(
                        row[0] != null ? row[0].toString() : "Khác",
                        (BigDecimal) row[1],
                        ((Number) row[2]).longValue()
                ))
                .collect(Collectors.toList());
    }

    public List<TopProductDTO> getTopProducts(LocalDateTime from, LocalDateTime to, int limit) {
        return orderRepository.getTopProducts(from, to, PageRequest.of(0, limit))
                .stream()
                .map(row -> new TopProductDTO(
                        ((Number) row[0]).longValue(),
                        row[1].toString(),
                        ((Number) row[2]).longValue(),
                        (BigDecimal) row[3]
                ))
                .collect(Collectors.toList());
    }
}