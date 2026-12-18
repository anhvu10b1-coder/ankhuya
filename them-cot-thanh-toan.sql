USE ankhuya;
ALTER TABLE orders ADD COLUMN payment_status varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT 'Chưa thanh toán';
