package fit.iuh.se.dtos;

// CategoryRevenueDTO.java

import lombok.AllArgsConstructor;
import lombok.Data;
import java.math.BigDecimal;
@Data
@AllArgsConstructor
public class CategoryRevenueDTO {
    private String categoryName;
    private BigDecimal revenue;    // ← BigDecimal
    private Long quantitySold;     // ← Long
}