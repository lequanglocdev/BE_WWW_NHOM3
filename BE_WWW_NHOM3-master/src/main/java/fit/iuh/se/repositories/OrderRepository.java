package fit.iuh.se.repositories;

import fit.iuh.se.entities.Order;
import fit.iuh.se.dtos.RevenueStatsDTO;
import fit.iuh.se.dtos.TopProductDTO;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

    // Thống kê doanh thu theo tháng của năm hiện tại
    @Query("SELECT new fit.iuh.se.dtos.RevenueStatsDTO(MONTH(o.createdAt), SUM(o.finalAmount)) " +
            "FROM Order o " +
            "WHERE o.status = 'COMPLETED' AND YEAR(o.createdAt) = YEAR(CURRENT_DATE) " +
            "GROUP BY MONTH(o.createdAt) " +
            "ORDER BY MONTH(o.createdAt) ASC")
    List<RevenueStatsDTO> getMonthlyRevenue();

    // Top sản phẩm bán chạy nhất
    @Query("SELECT new fit.iuh.se.dtos.TopProductDTO(p.name, SUM(oi.quantity), SUM(oi.quantity * oi.price)) " +
            "FROM OrderItem oi " +
            "JOIN oi.product p " +
            "JOIN oi.order o " +
            "WHERE o.status = 'COMPLETED' " +
            "GROUP BY p.name " +
            "ORDER BY SUM(oi.quantity) DESC")
    List<TopProductDTO> getTopSellingProducts(Pageable pageable);
}