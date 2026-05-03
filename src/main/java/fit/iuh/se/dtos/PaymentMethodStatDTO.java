package fit.iuh.se.dtos;

// PaymentMethodStatDTO.java

import lombok.AllArgsConstructor;
import lombok.Data;
import java.math.BigDecimal;

@Data
@AllArgsConstructor
public class PaymentMethodStatDTO {
    private String paymentMethod;
    private Long orderCount;       // ← Long
    private BigDecimal revenue;    // ← BigDecimal
}
