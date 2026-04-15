package fit.iuh.se.services;

import fit.iuh.se.repositories.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class StatisticsService {
    @Autowired private OrderRepository orderRepository;
    @Autowired private ProductRepository productRepository;
    @Autowired private UserAccountRepository userRepository;

    public Map<String, Object> getDashboardStats() {
        Map<String, Object> stats = new HashMap<>();

        // 1. Các con số tổng hợp (Cards trên dashboard)
        stats.put("totalRevenue", orderRepository.getMonthlyRevenue().stream()
                .mapToDouble(dto -> dto.getTotalRevenue()).sum());
        stats.put("totalOrders", orderRepository.count());
        stats.put("totalUsers", userRepository.count());

        // 2. Cảnh báo hàng tồn kho thấp (ví dụ < 10 sản phẩm)
        stats.put("lowStockCount", productRepository.findAll().stream()
                .filter(p -> p.getStock() < 10).count());

        // 3. Dữ liệu biểu đồ doanh thu tháng
        stats.put("monthlyRevenue", orderRepository.getMonthlyRevenue());

        // 4. Danh sách Top 5 sản phẩm bán chạy
        stats.put("topProducts", orderRepository.getTopSellingProducts(PageRequest.of(0, 5)));

        return stats;
    }
}