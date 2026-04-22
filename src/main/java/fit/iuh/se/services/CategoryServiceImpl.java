package fit.iuh.se.services;

import fit.iuh.se.dtos.ApiResponse;
import fit.iuh.se.dtos.CategoryDTO;
import fit.iuh.se.entities.Category;
import fit.iuh.se.repositories.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryServiceImpl implements CategoryService {

    @Autowired
    private CategoryRepository repo;

    @Override
    public ResponseEntity<?> getAll() {
        return ResponseEntity.ok(repo.findByIsActiveTrue());
    }

    private String normalize(String name) {
        return name.trim()              // bỏ khoảng trắng đầu/cuối
                .replaceAll("\\s+", "") // bỏ toàn bộ khoảng trắng giữa
                .toLowerCase();      // chuyển thành chữ thường
    }

    @Override
    public ResponseEntity<?> create(CategoryDTO dto) {

        String normalizedNewName = normalize(dto.getName());

        List<Category> categories = repo.findAll();

        for (Category c : categories) {
            if (normalize(c.getName()).equals(normalizedNewName)) {
                throw new RuntimeException("Danh mục đã tồn tại");
            }
        }


        Category c = new Category();
        c.setName(dto.getName());
        c.setDescription(dto.getDescription());
        repo.save(c);
        return ResponseEntity.ok(new ApiResponse(true, "Thêm danh mục thành công"));
    }

    @Override
    public ResponseEntity<?> update(Long id, CategoryDTO dto) {
        Category c = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy danh mục"));

        if (dto.getName() != null) c.setName(dto.getName());
        if (dto.getDescription() != null) c.setDescription(dto.getDescription());

        repo.save(c);
        return ResponseEntity.ok(new ApiResponse(true, "Cập nhật danh mục thành công"));
    }

    @Override
    public ResponseEntity<?> delete(Long id) {
        Category c = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy danh mục"));

        // ✅ Kiểm tra còn product không
        long activeProducts = c.getProducts().stream()
                .filter(p -> p.getIsActive())
                .count();

        if (activeProducts > 0) {
            throw new RuntimeException(
                    "Không thể xóa danh mục đang có " + activeProducts + " sản phẩm đang hoạt động"
            );
        }

        c.setIsActive(false);
        repo.save(c);
        return ResponseEntity.ok(new ApiResponse(true, "Đã xóa danh mục"));
    }
}