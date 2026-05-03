package fit.iuh.se.dtos;

// RevenueStatsDTO.java
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RevenueStatsDTO {
    private BigDecimal totalRevenue;
    private Long totalOrders;
    private List<PaymentMethodStatDTO> byPaymentMethod;
    private List<CategoryRevenueDTO> byCategory;
    private List<TopProductDTO> topProducts;
}
