package fit.iuh.se.services; // Giữ nguyên package nếu bạn để trong src/test/java/fit/iuh/se/services

import fit.iuh.se.dtos.RevenueStatsDTO;
import fit.iuh.se.dtos.TopProductDTO;
import fit.iuh.se.repositories.OrderRepository;
import fit.iuh.se.repositories.ProductRepository;
import fit.iuh.se.repositories.UserAccountRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.data.domain.PageRequest;

import java.util.List;
import java.util.Map;

// PHẢI CÓ 2 DÒNG STATIC NÀY ĐỂ HẾT ĐỎ HÀM when() VÀ assertEquals()
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class StatisticsServiceTest {

    @Mock
    private OrderRepository orderRepository;

    @Mock
    private ProductRepository productRepository;

    @Mock
    private UserAccountRepository userRepository;

    @InjectMocks
    private StatisticsService statisticsService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGetDashboardStats_Success() {
        // 1. Giả lập dữ liệu trả về từ Repository
        List<RevenueStatsDTO> mockRevenue = List.of(
                new RevenueStatsDTO(1, 1000.0),
                new RevenueStatsDTO(2, 2000.0)
        );

        List<TopProductDTO> mockTopProducts = List.of(
                new TopProductDTO("iPhone 15", 10L, 15000.0)
        );

        // 2. Định nghĩa hành vi cho Mock
        when(orderRepository.getMonthlyRevenue()).thenReturn(mockRevenue);
        when(orderRepository.count()).thenReturn(50L);
        when(userRepository.count()).thenReturn(100L);
        when(orderRepository.getTopSellingProducts(PageRequest.of(0, 5))).thenReturn(mockTopProducts);

        // 3. Thực thi hàm cần test
        Map<String, Object> result = statisticsService.getDashboardStats();

        // 4. Kiểm chứng kết quả (Assertions)
        assertNotNull(result);
        assertEquals(3000.0, result.get("totalRevenue")); // 1000 + 2000
        assertEquals(50L, result.get("totalOrders"));
        assertEquals(100L, result.get("totalUsers"));

        // Kiểm tra xem Repository có thực sự được gọi không
        verify(orderRepository, times(1)).getMonthlyRevenue();
    }
}