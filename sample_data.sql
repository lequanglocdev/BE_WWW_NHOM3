USE shop_nhom3;

-- Xóa dữ liệu cũ (nếu có) để tránh lỗi trùng lặp khi import lại
SET FOREIGN_KEY_CHECKS = 0;
TRUNCATE TABLE product_image;
TRUNCATE TABLE product;
TRUNCATE TABLE category;
TRUNCATE TABLE user_accounts;
SET FOREIGN_KEY_CHECKS = 1;

-- 1. Thêm danh mục (Categories)
INSERT INTO category (name, description, is_active) VALUES 
('Laptop', 'Các loại laptop chính hãng dành cho học tập, văn phòng và chơi game', 1),
('PC', 'Máy tính bàn đồng bộ & PC tự build theo yêu cầu', 1),
('Phụ kiện', 'Chuột, bàn phím, tai nghe và các thiết bị ngoại vi', 1);

-- 2. Thêm sản phẩm (Products)
INSERT INTO product (name, description, price, stock, is_active, category_id) VALUES 
('Laptop Dell XPS 15', 'Laptop cao cấp dành cho doanh nhân, thiết kế mỏng nhẹ, vỏ nhôm nguyên khối.', 45000000, 10, 1, 1),
('Laptop Asus ROG Strix', 'Laptop gaming cấu hình khủng, màn hình 144Hz, tản nhiệt tốt.', 35000000, 15, 1, 1),
('MacBook Pro M3 2024', 'Macbook Pro sử dụng chip M3 mới nhất của Apple, hiệu năng vô đối.', 52000000, 8, 1, 1),
('PC Gaming Corsair Vengeance', 'PC build sẵn tản nhiệt nước, card đồ họa RTX 4070.', 42000000, 5, 1, 2),
('PC Văn Phòng Dell OptiPlex', 'Nhỏ gọn, tiết kiệm điện, phù hợp không gian làm việc.', 12000000, 20, 1, 2),
('Chuột Logitech G502 Hero', 'Chuột gaming quốc dân với cảm biến siêu nhạy.', 1200000, 50, 1, 3),
('Bàn phím cơ Akko 5075B Plus', 'Bàn phím cơ switch linear êm ái, có LED RGB.', 1500000, 30, 1, 3);

-- 3. Thêm hình ảnh cho sản phẩm (Product Images)
INSERT INTO product_image (image_url, product_id) VALUES 
('https://cdn.thewirecutter.com/wp-content/media/2023/11/dellxps15-2048px-0498.jpg', 1),
('https://dlcdnwebimgs.asus.com/gain/97f70b74-1b4e-4f3d-88b8-0bb9f582b130/', 2),
('https://store.storeimages.cdn-apple.com/4982/as-images.apple.com/is/mbp14-spacegray-select-202310?wid=904&hei=840&fmt=jpeg&qlt=90&.v=1697230830200', 3),
('https://www.corsair.com/corsairmedia/sys_master/images/h59/hbe/10183060592670/VENGEANCE-a7300-Series-Gaming-PC-Hero.png', 4),
('https://i.dell.com/is/image/DellContent/content/dam/ss2/product-images/dell-client-products/desktops/optiplex-desktops/optiplex-micro/media-gallery/desktop-optiplex-micro-gallery-4.jpg', 5),
('https://resource.logitechg.com/w_692,c_limit,q_auto,f_auto,dpr_1.0/d_transparent.gif/content/dam/gaming/en/products/g502x-plus/gallery/g502x-plus-gallery-1-black.png?v=1', 6),
('https://akkogear.com.vn/wp-content/uploads/2023/07/ban-phim-co-akko-5075b-plus-black-cyan-1-1.jpg', 7);

-- 4. Thêm tài khoản Admin và User mẫu
-- Mật khẩu đã được mã hóa BCrypt cho "123456"
INSERT INTO user_accounts (email, password, full_name, phone, address, is_admin, is_verified, is_active) VALUES 
('admin@gmail.com', '$2a$10$SjTjG3X5v4VIeRw.h00ic.pth06jFDMgPtOHKef0DOoesV.QAc7oi', 'Quản trị viên Hệ thống', '0901234567', 'TP.HCM', 1, 1, 1),
('user@gmail.com', '$2a$10$SjTjG3X5v4VIeRw.h00ic.pth06jFDMgPtOHKef0DOoesV.QAc7oi', 'Khách hàng', '0987654321', 'Hà Nội', 0, 1, 1);
