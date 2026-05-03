package fit.iuh.se.dtos;

// TopProductDTO.java

import lombok.AllArgsConstructor;
import lombok.Data;
import java.math.BigDecimal;

@Data
@AllArgsConstructor
public class TopProductDTO {
    private Long productId;
    private String productName;
    private Long quantitySold;     // ← Long
    private BigDecimal revenue;    // ← BigDecimal
}