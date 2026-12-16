# Đưa Ăn Khuya lên internet

Web của bạn gồm 2 phần phải có chỗ chạy: **Tomcat** (chạy code Java) và
**MySQL** (lưu tài khoản, món ăn, đơn hàng, tin nhắn chat). Đưa lên internet
nghĩa là thuê/mượn 2 chỗ đó trên mạng, thay vì chạy trên máy của bạn.

Code đã chuẩn bị sẵn cho việc này:

- `Constants.java` đọc thông tin database từ 3 biến môi trường
  `DB_URL`, `DB_USER`, `DB_PASS`. Không đặt biến thì vẫn chạy localhost
  như cũ trên máy bạn.
- `Dockerfile` + `docker-entrypoint.sh`: đóng gói web thành Docker để
  Render/Railway/Fly.io/VPS chạy được, tự nhận cổng qua biến `PORT`.
- `render.yaml`: cấu hình sẵn cho Render.

## Việc bắt buộc làm trước khi public

1. **Đổi mật khẩu admin.** Tài khoản `ttut@gmail.com / 123` ai cũng đoán
   được. Sau khi import database lên mạng, chạy lệnh này trong database đó
   (đổi `matkhaumoi` thành mật khẩu của riêng bạn):

   ```sql
   UPDATE users SET password = 'matkhaumoi' WHERE email = 'ttut@gmail.com';
   ```

2. **Mật khẩu người dùng đang lưu dạng văn bản thuần** (giống project gốc).
   Cho bạn bè/lớp dùng thử thì được, nhưng đừng kêu gọi người lạ đăng ký
   bằng mật khẩu họ dùng cho Facebook/Gmail. Muốn public thật sự thì nên
   băm mật khẩu trước — việc này làm thêm được, cứ bảo Muse.
3. **Ảnh món ăn admin tải lên** lưu trên ổ đĩa của máy chủ. Trên Render
   bản miễn phí, ổ đĩa bị xóa mỗi lần web khởi động lại nên ảnh tải lên sẽ
   mất (25 món mẫu có sẵn trong file war thì không mất). Trên VPS thì
   ảnh giữ nguyên.

## Cách 1 — Demo nhanh bằng ngrok (5 phút, miễn phí)

Hợp khi chỉ cần gửi link cho bạn bè/thầy cô xem thử trong lúc máy bạn đang bật.

1. Chạy web trên máy bạn như bình thường (Tomcat + MySQL).
2. Tải ngrok tại https://ngrok.com, đăng ký tài khoản miễn phí, làm theo
   hướng dẫn cài đặt và đăng nhập (`ngrok config add-authtoken ...`).
3. Mở terminal gõ: `ngrok http 8080`
4. Ngrok hiện một link dạng `https://xxxx.ngrok-free.app` — gửi link đó
   cho mọi người, họ mở là vào web của bạn, đăng ký tài khoản, đặt món,
   chat với admin được luôn.
5. Tắt ngrok hoặc tắt máy là link hết dùng được. Bản miễn phí mỗi lần
   chạy lại thường đổi link.

## Cách 2 — Miễn phí lâu dài: Render (web) + TiDB Cloud (database)

Hợp khi muốn có link cố định gửi cho mọi người mà không tốn tiền.
Nhược điểm: web bản miễn phí của Render **ngủ sau 15 phút không ai vào**,
người vào đầu tiên phải chờ khoảng 1 phút web mới tỉnh.

### Bước 1: Tạo database MySQL miễn phí trên TiDB Cloud

1. Vào https://tidbcloud.com đăng ký (không cần thẻ), tạo cluster
   **Starter** (miễn phí).
2. Trong cluster, tạo database tên `ankhuya`.
3. Lấy thông tin kết nối: host, port (thường 4000), user, password.
4. Import file `database-tidb.sql` (bản đã chỉnh cho TiDB, bỏ khóa ngoại)
   bằng SQL Editor của TiDB Cloud: mở file, copy toàn bộ, dán vào và Run.
   File tự tạo database `ankhuya` nên bước 2 có thể bỏ qua.
   Nếu import báo lỗi ở dòng nào, chụp màn hình gửi Muse để sửa file.
5. Đổi mật khẩu admin như mục "Việc bắt buộc" ở trên.

### Bước 2: Đẩy code lên GitHub

1. Mở NetBeans, **Clean and Build** để tạo file `dist/ankhuya.war`.
2. Tạo repository trên GitHub, đẩy toàn bộ thư mục project lên
   (gồm cả `dist/ankhuya.war`; nếu bị `.gitignore` chặn thì
   `git add -f dist/ankhuya.war`).

### Bước 3: Tạo web service trên Render

1. Vào https://render.com đăng ký bằng GitHub.
2. **New → Web Service**, chọn repository vừa đẩy. Render tự nhận
   `render.yaml`/`Dockerfile` (runtime Docker, plan Free).
3. Ở phần **Environment**, điền 3 biến:
   - `DB_URL` = `jdbc:mysql://<host TiDB>:4000/ankhuya?useUnicode=true&characterEncoding=UTF-8&serverTimezone=Asia/Ho_Chi_Minh&sslMode=REQUIRED`
   - `DB_USER` = user của TiDB
   - `DB_PASS` = password của TiDB
4. Bấm **Create Web Service**, chờ vài phút build xong, Render cho link
   dạng `https://ankhuya.onrender.com`. Mở link, đăng ký tài khoản mới,
   đặt món thử, chat thử với admin.
5. Mỗi lần sửa code: Clean and Build lại trong NetBeans, đẩy war mới lên
   GitHub, Render tự deploy lại.

## Cách 3 — Ổn định nhất: VPS (khoảng 50.000–100.000đ/tháng)

Hợp khi muốn web chạy 24/7 không ngủ, ảnh tải lên không mất, tốc độ tốt
ở Việt Nam. Thuê 1 VPS Ubuntu (2 GB RAM là đủ) ở nhà cung cấp Việt Nam,
rồi trên VPS:

1. Cài JDK 21, Tomcat 10, MySQL 8.
2. Import `database.sql`, đổi mật khẩu admin, tạo user MySQL riêng cho web
   (đừng dùng root).
3. Clean and Build trong NetBeans lấy `dist/ankhuya.war`, chép lên VPS
   vào thư mục `webapps` của Tomcat (đổi tên thành `ROOT.war` nếu muốn
   web ở đường dẫn gốc `/`, giữ nguyên tên thì ở `/ankhuya`).
4. Đặt biến môi trường `DB_URL`, `DB_USER`, `DB_PASS` cho Tomcat
   (file `setenv.sh` trong thư mục `bin` của Tomcat).
5. Mở cổng 8080 trên firewall của VPS, hoặc cài nginx đứng trước để
   chạy cổng 80 và gắn tên miền + HTTPS miễn phí bằng Let's Encrypt.

Oracle Cloud có máy ảo Always Free (miễn phí lâu dài) nhưng đăng ký cần
thẻ thanh toán để xác minh và thao tác khó hơn VPS thường; ai rành Linux
thì dùng được thay cho VPS trả tiền.

## Nên chọn cách nào?

- Chỉ demo cho lớp/thầy xem: **ngrok** (Cách 1).
- Có link cố định gửi bạn bè dùng thử, chấp nhận chờ web tỉnh dậy:
  **Render + TiDB** (Cách 2).
- Muốn chạy thật, nhanh, không ngủ: **VPS** (Cách 3).
