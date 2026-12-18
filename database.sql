-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: Dec 04, 2026
-- Server version: 10.4.28-MariaDB
-- PHP Version: 8.1.17
--
-- Database mẫu cho project Ăn Khuya, làm tương tự file mẫu
-- `shopping.sql` của project gốc, chỉ đổi đề tài sang đồ ăn khuya.
-- Cấu trúc bảng, tên cột, khóa chính/khóa ngoại và 2 tài khoản
-- người dùng giữ nguyên như file mẫu. Tên database đổi
-- `shopping` -> `ankhuya`. Tên món ăn tiếng Việt nên bảng dùng
-- utf8mb4 thay cho latin1/utf8 của file mẫu.
--
-- Cách chạy: mở phpMyAdmin / MySQL Workbench, Import file này,
-- hoặc chạy toàn bộ file trong MySQL command line.

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+07:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `ankhuya`
--

CREATE DATABASE IF NOT EXISTS `ankhuya` CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE `ankhuya`;

-- --------------------------------------------------------

--
-- Table structure for table `categories`
--

CREATE TABLE `categories` (
  `id` int(11) NOT NULL,
  `name` varchar(250) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `categories`
--

INSERT INTO `categories` (`id`, `name`) VALUES
(1, 'Mì & Phở khuya'),
(2, 'Cơm & Cháo khuya'),
(3, 'Món nướng & Ăn vặt'),
(4, 'Gà rán & Đồ chiên'),
(5, 'Đồ uống khuya');

-- --------------------------------------------------------

--
-- Table structure for table `products`
--

CREATE TABLE `products` (
  `id` int(11) NOT NULL,
  `name` varchar(250) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  `image` varchar(250) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  `price` double NOT NULL DEFAULT 0,
  `quantity` int(6) NOT NULL DEFAULT 0,
  `status` tinyint(1) NOT NULL DEFAULT 0,
  `id_category` int(11) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `products`
-- Giá tính bằng VNĐ. status = 1 là đang bán, 0 là tạm hết.
--

INSERT INTO `products` (`id`, `name`, `image`, `price`, `quantity`, `status`, `id_category`) VALUES
(1, 'Phở bò tái nạm', 'pho-bo-tai-nam.jpg', 45000, 50, 1, 1),
(2, 'Mì xào bò', 'mi-xao-bo.jpg', 45000, 60, 1, 1),
(3, 'Mì cay hải sản', 'mi-cay-hai-san.jpg', 49000, 40, 1, 1),
(4, 'Phở gà', 'pho-ga.jpg', 40000, 50, 1, 1),
(5, 'Mì trộn trứng muối', 'mi-tron-trung-muoi.jpg', 39000, 45, 1, 1),
(6, 'Cháo gà', 'chao-ga.jpg', 35000, 60, 1, 2),
(7, 'Cơm rang dưa bò', 'com-rang-dua-bo.jpg', 45000, 55, 1, 2),
(8, 'Cơm gà xối mỡ', 'com-ga-xoi-mo.jpg', 45000, 50, 1, 2),
(9, 'Cháo sườn', 'chao-suon.jpg', 35000, 40, 1, 2),
(10, 'Cơm chiên hải sản', 'com-chien-hai-san.jpg', 49000, 45, 1, 2),
(11, 'Xiên nướng BBQ', 'xien-nuong-bbq.jpg', 25000, 100, 1, 3),
(12, 'Chân gà nướng', 'chan-ga-nuong.jpg', 35000, 80, 1, 3),
(13, 'Bánh mì thịt nướng', 'banh-mi-thit-nuong.jpg', 25000, 70, 1, 3),
(14, 'Khoai tây chiên', 'khoai-tay-chien.jpg', 30000, 60, 1, 3),
(15, 'Nem chua rán', 'nem-chua-ran.jpg', 30000, 60, 1, 3),
(16, 'Gà rán giòn', 'ga-ran-gion.jpg', 39000, 50, 1, 4),
(17, 'Cánh gà chiên giòn', 'canh-ga-chien-gion.jpg', 35000, 60, 1, 4),
(18, 'Gà sốt cay', 'ga-sot-cay.jpg', 45000, 40, 1, 4),
(19, 'Tôm chiên xù', 'tom-chien-xu.jpg', 55000, 35, 1, 4),
(20, 'Combo gà rán 2 người', 'combo-ga-ran.jpg', 129000, 20, 1, 4),
(21, 'Trà sữa trân châu', 'tra-sua-tran-chau.jpg', 30000, 80, 1, 5),
(22, 'Trà chanh', 'tra-chanh.jpg', 25000, 80, 1, 5),
(23, 'Cà phê sữa đá', 'ca-phe-sua-da.jpg', 25000, 70, 1, 5),
(24, 'Nước cam ép', 'nuoc-cam-ep.jpg', 30000, 50, 1, 5),
(25, 'Sữa đậu nành nóng', 'sua-dau-nanh.jpg', 25000, 60, 1, 5);

-- --------------------------------------------------------

--
-- Table structure for table `users`
--

CREATE TABLE `users` (
  `id` int(11) NOT NULL,
  `name` varchar(250) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  `email` varchar(250) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  `phone` varchar(15) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  `password` varchar(250) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  `role` varchar(5) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `users`
-- Giữ nguyên 2 tài khoản trong file mẫu của project gốc.
-- Tài khoản admin: ttut@gmail.com / 123 (hoặc SĐT 0903333333 / 123)
-- Tài khoản thường: lvteo@gmail.com / 123 (hoặc SĐT 0913333333 / 123)
-- Mật khẩu lưu plain text giống hệt project gốc, chỉ dùng cho học tập.
--

INSERT INTO `users` (`id`, `name`, `email`, `phone`, `password`, `role`) VALUES
(1, 'Lê Văn Tèo', 'lvteo@gmail.com', '0913333333', '123', ''),
(2, 'Trần Thị Út', 'ttut@gmail.com', '0903333333', '123', 'admin');

-- --------------------------------------------------------
--
-- Table structure for table `orders`
-- Bang moi them cho tinh nang dat hang: 1 don = 1 lan khach bam "Dat hang"
-- o gio hang. total luu tong tien tai thoi diem dat, tinh tu order_items.
--

CREATE TABLE `orders` (
  `id` int(11) NOT NULL,
  `user_id` int(11) NOT NULL,
  `phone` varchar(15) DEFAULT NULL,
  `address` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `note` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `total` double NOT NULL DEFAULT 0,
  `status` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT 'Mới',
  `payment_status` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT 'Chưa thanh toán',
  `created_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `orders`
-- 3 don mau de trang Doanh thu cua admin khong trong khi moi import.
-- Don 1: 45000 + 2*30000 + 39000 = 144000
-- Don 2: 2*49000 + 25000 + 25000 = 148000
-- Don 3: 129000 + 2*30000 = 189000
-- Tong doanh thu mau: 481000 VNĐ.
--

INSERT INTO `orders` (`id`, `user_id`, `phone`, `address`, `note`, `total`, `status`, `created_at`) VALUES
(1, 1, '0913333333', '12 Lê Lợi, phường Phú Hội, TP. Huế', 'Giao nhanh giúp mình', 144000, 'Hoàn thành', DATE_ADD(DATE_SUB(CURDATE(), INTERVAL 1 DAY), INTERVAL '22:15:00' HOUR_SECOND)),
(2, 1, '0913333333', '12 Lê Lợi, phường Phú Hội, TP. Huế', 'Không cay', 148000, 'Hoàn thành', DATE_ADD(CURDATE(), INTERVAL '00:30:00' HOUR_SECOND)),
(3, 2, '0903333333', '45 Nguyễn Huệ, phường Vĩnh Ninh, TP. Huế', '', 189000, 'Mới', DATE_ADD(CURDATE(), INTERVAL '01:45:00' HOUR_SECOND));

-- --------------------------------------------------------

--
-- Table structure for table `order_items`
-- Moi dong la 1 mon trong 1 don hang, luu ten + gia tai thoi diem dat
-- (de sau nay doi gia mon an thi doanh thu don cu van dung).
--

CREATE TABLE `order_items` (
  `id` int(11) NOT NULL,
  `order_id` int(11) NOT NULL,
  `product_id` int(11) NOT NULL,
  `product_name` varchar(250) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  `price` double NOT NULL DEFAULT 0,
  `quantity` int(6) NOT NULL DEFAULT 0
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `order_items`
--

INSERT INTO `order_items` (`id`, `order_id`, `product_id`, `product_name`, `price`, `quantity`) VALUES
(1, 1, 1, 'Phở bò tái nạm', 45000, 1),
(2, 1, 21, 'Trà sữa trân châu', 30000, 2),
(3, 1, 16, 'Gà rán giòn', 39000, 1),
(4, 2, 3, 'Mì cay hải sản', 49000, 2),
(5, 2, 11, 'Xiên nướng BBQ', 25000, 1),
(6, 2, 22, 'Trà chanh', 25000, 1),
(7, 3, 20, 'Combo gà rán 2 người', 129000, 1),
(8, 3, 24, 'Nước cam ép', 30000, 2);

-- --------------------------------------------------------

--
-- Table structure for table `messages`
-- Bang moi them cho tinh nang chat: nguoi mua nhan tin voi admin.
-- sender_id la nguoi gui, receiver_id la nguoi nhan,
-- is_read = 0 la nguoi nhan chua doc (hien badge so tin chua doc).
--

CREATE TABLE `messages` (
  `id` int(11) NOT NULL,
  `sender_id` int(11) NOT NULL,
  `receiver_id` int(11) NOT NULL,
  `content` text CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  `is_read` tinyint(1) NOT NULL DEFAULT 0,
  `created_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `messages`
-- 3 tin nhan mau giua khach Le Van Teo (id 1) va admin Tran Thi Ut (id 2),
-- ngay tinh theo CURDATE() nen import ngay nao cung thay tin moi.
-- Tin thu 3 chua doc de admin thay badge so 1 o muc "Tin nhan khach".
--

INSERT INTO `messages` (`id`, `sender_id`, `receiver_id`, `content`, `is_read`, `created_at`) VALUES
(1, 1, 2, 'Quán ơi, phở bò tối nay còn không ạ?', 1, DATE_ADD(DATE_SUB(CURDATE(), INTERVAL 1 DAY), INTERVAL '21:15:00' HOUR_SECOND)),
(2, 2, 1, 'Còn bạn nhé! Quán mở cửa tới 3 giờ sáng, bạn đặt trên web là quán giao nóng tận nơi.', 1, DATE_ADD(DATE_SUB(CURDATE(), INTERVAL 1 DAY), INTERVAL '21:17:00' HOUR_SECOND)),
(3, 1, 2, 'Dạ em cảm ơn quán, em vừa đặt thêm ít món, quán giao sớm giúp em nhé!', 0, DATE_ADD(CURDATE(), INTERVAL '00:05:00' HOUR_SECOND));

--
-- Indexes for dumped tables
--

--
-- Indexes for table `categories`
--
ALTER TABLE `categories`
  ADD PRIMARY KEY (`id`);

--
-- Indexes for table `products`
--
ALTER TABLE `products`
  ADD PRIMARY KEY (`id`),
  ADD KEY `id_category` (`id_category`);

--
-- Indexes for table `users`
--
ALTER TABLE `users`
  ADD PRIMARY KEY (`id`);

--
-- Indexes for table `orders`
--
ALTER TABLE `orders`
  ADD PRIMARY KEY (`id`),
  ADD KEY `user_id` (`user_id`);

--
-- Indexes for table `order_items`
--
ALTER TABLE `order_items`
  ADD PRIMARY KEY (`id`),
  ADD KEY `order_id` (`order_id`),
  ADD KEY `product_id` (`product_id`);

--
-- Indexes for table `messages`
--
ALTER TABLE `messages`
  ADD PRIMARY KEY (`id`),
  ADD KEY `sender_id` (`sender_id`),
  ADD KEY `receiver_id` (`receiver_id`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `categories`
--
ALTER TABLE `categories`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=6;

--
-- AUTO_INCREMENT for table `products`
--
ALTER TABLE `products`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=26;

--
-- AUTO_INCREMENT for table `users`
--
ALTER TABLE `users`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=3;

--
-- AUTO_INCREMENT for table `orders`
--
ALTER TABLE `orders`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=4;

--
-- AUTO_INCREMENT for table `order_items`
--
ALTER TABLE `order_items`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=9;

--
-- AUTO_INCREMENT for table `messages`
--
ALTER TABLE `messages`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=4;

--
-- Constraints for dumped tables
--

--
-- Constraints for table `products`
--
ALTER TABLE `products`
  ADD CONSTRAINT `products_ibfk_1` FOREIGN KEY (`id_category`) REFERENCES `categories` (`id`) ON DELETE CASCADE ON UPDATE CASCADE;

--
-- Constraints for table `orders`
--
ALTER TABLE `orders`
  ADD CONSTRAINT `orders_ibfk_1` FOREIGN KEY (`user_id`) REFERENCES `users` (`id`) ON DELETE CASCADE ON UPDATE CASCADE;

--
-- Constraints for table `order_items`
--
ALTER TABLE `order_items`
  ADD CONSTRAINT `order_items_ibfk_1` FOREIGN KEY (`order_id`) REFERENCES `orders` (`id`) ON DELETE CASCADE ON UPDATE CASCADE,
  ADD CONSTRAINT `order_items_ibfk_2` FOREIGN KEY (`product_id`) REFERENCES `products` (`id`) ON DELETE CASCADE ON UPDATE CASCADE;

--
-- Constraints for table `messages`
--
ALTER TABLE `messages`
  ADD CONSTRAINT `messages_ibfk_1` FOREIGN KEY (`sender_id`) REFERENCES `users` (`id`) ON DELETE CASCADE ON UPDATE CASCADE,
  ADD CONSTRAINT `messages_ibfk_2` FOREIGN KEY (`receiver_id`) REFERENCES `users` (`id`) ON DELETE CASCADE ON UPDATE CASCADE;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
