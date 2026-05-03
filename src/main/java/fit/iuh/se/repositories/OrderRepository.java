package fit.iuh.se.repositories;

import fit.iuh.se.entities.Order;
import fit.iuh.se.entities.UserAccount;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {

    List<Order> findByUser(UserAccount user);

    @Query("""
        SELECT COALESCE(SUM(o.finalAmount), 0)
        FROM Order o
        WHERE o.orderDate BETWEEN :from AND :to
          AND o.status IN (
              fit.iuh.se.entities.OrderStatus.PAID,
              fit.iuh.se.entities.OrderStatus.SHIPPING,
              fit.iuh.se.entities.OrderStatus.DELIVERED)
    """)
    BigDecimal getTotalRevenue(@Param("from") LocalDateTime from,
                               @Param("to") LocalDateTime to);

    @Query("""
        SELECT COUNT(o)
        FROM Order o
        WHERE o.orderDate BETWEEN :from AND :to
          AND o.status IN (
              fit.iuh.se.entities.OrderStatus.PAID,
              fit.iuh.se.entities.OrderStatus.SHIPPING,
              fit.iuh.se.entities.OrderStatus.DELIVERED)
    """)
    Long getTotalOrders(@Param("from") LocalDateTime from,
                        @Param("to") LocalDateTime to);

    @Query("""
        SELECT o.paymentMethod, COUNT(o), COALESCE(SUM(o.finalAmount), 0)
        FROM Order o
        WHERE o.orderDate BETWEEN :from AND :to
          AND o.status IN (
              fit.iuh.se.entities.OrderStatus.PAID,
              fit.iuh.se.entities.OrderStatus.SHIPPING,
              fit.iuh.se.entities.OrderStatus.DELIVERED)
        GROUP BY o.paymentMethod
    """)
    List<Object[]> getStatsByPaymentMethod(@Param("from") LocalDateTime from,
                                           @Param("to") LocalDateTime to);

    @Query("""
        SELECT c.name, COALESCE(SUM(oi.price * oi.quantity), 0), SUM(oi.quantity)
        FROM Order o
        JOIN o.items oi
        JOIN oi.product p
        JOIN p.category c
        WHERE o.orderDate BETWEEN :from AND :to
          AND o.status IN (
              fit.iuh.se.entities.OrderStatus.PAID,
              fit.iuh.se.entities.OrderStatus.SHIPPING,
              fit.iuh.se.entities.OrderStatus.DELIVERED)
        GROUP BY c.id, c.name
        ORDER BY SUM(oi.price * oi.quantity) DESC
    """)
    List<Object[]> getRevenueByCategory(@Param("from") LocalDateTime from,
                                        @Param("to") LocalDateTime to);

    @Query("""
        SELECT p.id, p.name, SUM(oi.quantity), COALESCE(SUM(oi.price * oi.quantity), 0)
        FROM Order o
        JOIN o.items oi
        JOIN oi.product p
        WHERE o.orderDate BETWEEN :from AND :to
          AND o.status IN (
              fit.iuh.se.entities.OrderStatus.PAID,
              fit.iuh.se.entities.OrderStatus.SHIPPING,
              fit.iuh.se.entities.OrderStatus.DELIVERED)
        GROUP BY p.id, p.name
        ORDER BY SUM(oi.quantity) DESC
    """)
    List<Object[]> getTopProducts(@Param("from") LocalDateTime from,
                                  @Param("to") LocalDateTime to,
                                  Pageable pageable);
}