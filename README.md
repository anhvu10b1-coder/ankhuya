# Ăn Khuya — Website bán đồ ăn khuya trực tuyến

Website bán đồ ăn khuya trực tuyến, mở cửa **21:00 – 03:00 hằng ngày**.
Được làm tương tự project gốc `shopping` (website bán đồ điện tử) — giữ nguyên
cấu trúc, công nghệ và tính năng, chỉ đổi lĩnh vực sang đồ ăn khuya.

## Công nghệ

- Java 21, Jakarta Servlet / JSP / JSTL
- Apache Tomcat 10 (NetBeans, Ant project)
- MySQL 8 (database `ankhuya`)
- Bootstrap 5 (giao diện)

## Tính năng

- Trang chủ liệt kê món ăn theo danh mục, lọc theo danh mục (`home?id_category=...`)
- Đăng ký / Đăng nhập bằng email hoặc số điện thoại, đăng xuất
- Tìm kiếm món ăn theo tên trên thanh menu (ví dụ: `home?keyword=phở`), kết hợp được với lọc theo danh mục, có thông báo khi không tìm thấy món nào
- Giỏ hàng lưu trong session: thêm món, cập nhật số lượng, xóa món, xóa hết, tính tổng tiền
- Đặt hàng: bấm "Đặt hàng" trong giỏ hàng (kèm ghi chú / địa chỉ giao hàng), hệ thống đọc lại giá và tồn kho thật từ database, tạo đơn hàng, trừ tồn kho, xóa giỏ hàng và hiện trang xác nhận với mã đơn + tổng tiền
- Trang Doanh thu (chỉ admin, menu "Doanh thu"): tổng doanh thu, số đơn hàng, doanh thu hôm nay, món bán chạy nhất, doanh thu theo ngày (7 ngày gần nhất), theo danh mục, món bán chạy và danh sách đơn hàng gần đây. Trong bảng đơn hàng gần đây, admin bấm vào ô trạng thái để đổi "Mới" ↔ "Hoàn thành", hệ thống lưu ngay vào database
- Thêm món ăn mới (chỉ tài khoản `admin`): nhập tên, danh mục, giá, số lượng,
  tải ảnh lên (png/jpg/gif/webp, tối đa 5 MB)
- Chat người mua ↔ admin: khách bấm "Chat với quán" trên thanh menu (hoặc nút
  chat nổi góc dưới phải) để nhắn tin cho quán; admin bấm "Tin nhắn khách"
  để xem hộp thư gồm các khách đã nhắn, bấm tên khách để trả lời. Tin nhắn
  mới tự hiện sau khoảng 3 giây không cần tải lại trang (trang chat tự hỏi
  server `/chat/messages`), số màu cam trên menu là số tin chưa đọc
- `AuthFilter`: chỉ tài khoản đã đăng nhập mới xem được `/home`, `/cart`, `/checkout`, `/order_success`, `/chat`, `/chat/send`, `/chat/messages`;
  `/addproduct` và `/revenue` chỉ dành cho admin

## Danh mục & món ăn mẫu

| # | Danh mục | Số món |
|---|----------|--------|
| 1 | Mì & Phở khuya | 5 |
| 2 | Cơm & Cháo khuya | 5 |
| 3 | Món nướng & Ăn vặt | 5 |
| 4 | Gà rán & Đồ chiên | 5 |
| 5 | Đồ uống khuya | 5 |

Tổng 25 món, giá 25.000 – 129.000 VNĐ (VD: Phở bò tái nạm 45.000,
Cơm rang dưa bò 45.000, Gà rán giòn 39.000, Combo gà rán 2 người 129.000,
Trà sữa trân châu 30.000). Ảnh món ăn trong `web/assets/images/` là
ảnh thật (tìm qua Unsplash và các trang ẩm thực, dùng miễn phí),
mỗi món một ảnh riêng, tên file khớp đúng cột `image` trong `database.sql`.
Muốn thay ảnh một món: chỉ cần chép file JPG mới đè lên file cùng tên
trong `web/assets/images/` (giữ nguyên tên file), không cần sửa code
hay database.

## Giao diện

Giao diện mới theo phong cách giao đồ ăn khuya: nền kem ấm, navbar xanh
navy đậm cố định trên cùng, điểm nhấn cam/đỏ, thẻ món ăn bo tròn có bóng
đổ và hiệu ứng nổi lên khi rê chuột, giá hiển thị dạng nhãn cam, nút bấm
bo tròn. Hero ở trang chủ dùng ảnh xiên nướng thật làm nền với tiêu đề
"Đói lúc nửa đêm? Đặt ngay — giao nhanh 21:00–03:00". Toàn bộ giao diện
thêm nằm trong `web/assets/css/style.css` (nằm trên Bootstrap 5), giao
diện co giãn tốt trên điện thoại.

## Cấu trúc thư mục

```
ankhuya/
├── database.sql            # Tạo DB + bảng + dữ liệu mẫu
├── README.md
├── build.xml
├── nbproject/              # Cấu hình NetBeans (war ankhuya.war)
├── src/
│   ├── conf/MANIFEST.MF
│   └── java/
│       ├── controller/     # HomeServlet, LoginServlet, RegisterServlet,
│       │                   # LogoutServlet, CartServlet, AddProductServlet,
│       │                   # CheckoutServlet, RevenueServlet, ChatServlet
│       ├── data/
│       │   ├── dao/        # CategoryDao, ProductDao, UserDao, OrderDao,
│       │   │               # MessageDao, Database
│       │   ├── driver/     # MySQLDriver
│       │   ├── impl/       # CategoryImpl, ProductImpl, UserImpl, OrderImpl,
│       │   │               # MessageImpl
│       │   └── utils/      # Constants, API, CartUtils
│       ├── filter/         # AuthFilter
│       └── model/          # Product, Category, User, CartItem, Order,
│                           # OrderItem, DailyRevenue, CategoryRevenue, TopProduct,
│                           # Message, Conversation
└── web/
    ├── index.html          # Chuyển hướng về /home
    ├── META-INF/context.xml
    ├── WEB-INF/lib/        # mysql-connector-j-8.4.0, jakarta JSTL 3.0.1
    ├── assets/             # Bootstrap css/js, icon, ảnh món ăn
    ├── inc/                # header, navbar, jumbotron, body, footer,
    │                       # _login, _register, _cart, _cart_alert, _addproduct
    └── views/              # home.jsp, login.jsp, register.jsp,
                            # cart.jsp, addproduct.jsp, revenue.jsp,
                            # order_success.jsp, chat.jsp, chat_inbox.jsp
```

Bảng dữ liệu (khớp đúng code trong `data/impl/`):

- `categories(id, name)`
- `products(id, id_category, image, name, price, quantity, status)`
- `users(id, name, email, phone, password, role)`
- `orders(id, user_id, note, total, status, created_at)` — 1 dòng cho 1 lần đặt hàng
- `order_items(id, order_id, product_id, product_name, price, quantity)` — món trong đơn, lưu tên + giá tại thời điểm đặt để doanh thu đơn cũ không bị đổi khi đổi giá
- `messages(id, sender_id, receiver_id, content, is_read, created_at)` — tin nhắn chat giữa người mua và admin, `is_read = 0` là người nhận chưa đọc

`database.sql` có sẵn 3 đơn hàng mẫu (tổng doanh thu 481.000 VNĐ) để trang Doanh thu không trống khi mới import, và 3 tin nhắn mẫu giữa khách Lê Văn Tèo với admin (tin cuối chưa đọc) để hộp thư của admin có sẵn dữ liệu.

## Cách chạy

1. Cài MySQL 8 và tạo database bằng file `database.sql`
   (mở bằng MySQL Workbench rồi Execute toàn bộ file).
   ⚠️ Bản này thêm 1 bảng mới (`messages`) cho tính năng chat nên
   bắt buộc phải import lại từ đầu: xóa database `ankhuya` cũ rồi import
   lại file `database.sql` trong bản zip này. Dữ liệu các bảng cũ
   (`categories`, `products`, `users`, `orders`, `order_items`) và
   2 tài khoản giữ nguyên.
   Nếu muốn giữ nguyên database cũ (kể cả các đơn đã đặt thử) thì không
   cần import lại: chỉ cần chạy đoạn SQL tạo bảng `messages` ở cuối
   `database.sql` (CREATE TABLE + ALTER TABLE của bảng `messages`)
   trên database hiện tại là chat chạy được. Riêng tính năng đổi trạng
   thái đơn hàng không cần sửa database gì cả.
2. Kiểm tra `src/java/data/utils/Constants.java`:
   `DB_URL = jdbc:mysql://localhost:3306/ankhuya`, `USER = root`, `PASS = ""`
   — đổi `USER`/`PASS` theo MySQL trên máy bạn nếu khác.
3. Mở NetBeans → Open Project → chọn thư mục `ankhuya`.
   Thư viện JDBC và JSTL đã nằm sẵn trong `web/WEB-INF/lib/`,
   không cần đường dẫn `D:\APP\...` như project gốc.
4. Chọn server Tomcat 10 rồi Run (F6). Mở trang `/home`.

## Tài khoản mặc định

| Vai trò | Email / SĐT | Mật khẩu |
|---------|-------------|----------|
| Admin (được thêm món ăn) | ttut@gmail.com / 0903333333 | 123 |
| Khách hàng | lvteo@gmail.com / 0913333333 | 123 |

Đăng nhập được bằng email **hoặc** số điện thoại. Đây là 2 tài khoản giữ nguyên từ file database mẫu của project gốc.

## Đã thay đổi gì so với project gốc

- Tên project `shopping` → `ankhuya`, war `ankhuya.war`, database `ankhuya`
- `database.sql` làm theo đúng định dạng phpMyAdmin dump của file mẫu: giữ nguyên cấu trúc 3 bảng `categories` / `products` / `users`, khóa chính/khóa ngoại và 2 tài khoản gốc (admin `ttut@gmail.com` / `123`), chỉ đổi 4 danh mục điện tử thành 5 danh mục đồ ăn khuya và 44 sản phẩm điện tử thành 25 món ăn, bảng dùng utf8mb4 để hiển thị tiếng Việt
- Danh mục + 25 sản phẩm đồ điện tử → 5 danh mục + 25 món ăn khuya
- Toàn bộ chữ trên giao diện và thông báo lỗi chuyển sang tiếng Việt,
  thêm giờ mở cửa 21:00–03:00, hotline và địa chỉ Huế ở footer
- Ảnh sản phẩm điện tử đã xóa, thay bằng ảnh món ăn tự tạo
  (placeholder — nên thay bằng ảnh thật)
- Thư viện JDBC/JSTL chuyển từ đường dẫn tuyệt đối `D:\APP\...`
  sang file jar kèm trong `web/WEB-INF/lib/`, để mở trên máy khác vẫn chạy
- `index.html` gốc chỉ là trang TODO — đã đổi thành chuyển hướng về `/home`
- Đã xóa thư mục `nbproject/private/` (chứa đường dẫn máy cũ, NetBeans tự tạo lại)

## Cách thử tính năng mới

1. Tìm kiếm: đăng nhập, gõ `phở` vào ô tìm trên thanh menu rồi bấm Tìm — chỉ hiện các món phở; gõ `xyz` sẽ thấy thông báo không tìm thấy món nào.
2. Đặt hàng: đăng nhập bằng tài khoản khách `lvteo@gmail.com` / `123`, thêm 2 món vào giỏ, vào Giỏ hàng, bấm "Đặt hàng" — trang xác nhận hiện mã đơn và tổng tiền, giỏ hàng trống, tồn kho các món đó giảm.
3. Doanh thu: đăng xuất, đăng nhập bằng admin `ttut@gmail.com` / `123`, bấm tên tài khoản trên menu → "Doanh thu" — thấy tổng doanh thu (gồm 3 đơn mẫu 481.000 VNĐ + đơn vừa đặt), doanh thu theo ngày/danh mục, món bán chạy và đơn hàng vừa đặt trong danh sách.
4. Chat: mở 2 trình duyệt (hoặc 1 trình duyệt thường + 1 cửa sổ ẩn danh). Bên khách đăng nhập `lvteo@gmail.com` / `123`, bấm "Chat với quán" trên menu, gửi 1 tin nhắn. Bên admin đăng nhập `ttut@gmail.com` / `123` — menu "Tin nhắn khách" có số tin chưa đọc, bấm vào, chọn khách Lê Văn Tèo, trả lời. Bên khách sẽ thấy tin trả lời tự hiện sau khoảng 3 giây, không cần tải lại trang.

## Lưu ý

- Mật khẩu lưu dạng văn bản thuần (plain text) giống hệt project gốc,
  chỉ phù hợp cho học tập. Khi làm thật, hãy băm mật khẩu trước khi lưu
  và dùng HTTPS.
- Đặt hàng ở đây là đặt món ghi vào database (chưa có thanh toán online
  hay giao hàng thật). Trạng thái đơn mặc định là "Mới".
