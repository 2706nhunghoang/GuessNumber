# 🎲 Guess The Number Game
Dự án là một ứng dụng web trò chơi "Đoán Số May Mắn" hoàn chỉnh, bao gồm Backend (RESTful API) và Frontend (HTML/CSS/JS) được tích hợp sẵn. Hệ thống tập trung xử lý các bài toán về **Transaction**, **Concurrency**, **JWT Authentication** và **Logic Game xác suất**.

## 🚀 Tính Năng Nổi Bật

### 1. Game Logic & Nghiệp vụ
- **Cơ chế thắng/thua có trọng số:** Tỷ lệ thắng được thiết lập cứng là **5%** (thay vì ngẫu nhiên 20%). Hệ thống tự động can thiệp kết quả (Force Win/Force Lose) để đảm bảo tỷ lệ này.
- **Quản lý lượt chơi:** Người chơi phải có lượt (`turns > 0`) mới được đoán.
- **Hệ thống tiền tệ:** API mua lượt chơi (`Buy Turns`) mô phỏng giao dịch thanh toán.
- **Xử lý đồng thời (Concurrency):** Sử dụng `@Transactional` và xử lý logic để đảm bảo không bị lỗi data khi user spam click hoặc gửi nhiều request cùng lúc.

### 2. Giao diện (Frontend)
- Tích hợp giao diện **SPA (Single Page Application)** đơn giản ngay trong Spring Boot.
- **Real-time Feedback:** Hiển thị lỗi validation (email, password, ...) ngay tại ô nhập liệu.

### 3. Bảo mật & Hiệu năng
- **JWT Authentication:** Đăng nhập, xác thực và phân quyền.
- **Tối ưu Database:** API Leaderboard sử dụng truy vấn `LIMIT` và `ORDER BY` trực tiếp từ Database thay vì xử lý trên RAM.
- **Concurrency Control:** Áp dụng **Atomic Update** tại Database để giải quyết, tối ưu hiệu năng.
---

## 🛠️ Công Nghệ Sử Dụng

- **Backend:** Java 21, Spring Boot 3.2.0
- **Database:** MySQL
- **Frontend:** HTML5, CSS3 (Vanilla), JavaScript (Fetch API)
- **Build Tool:** Maven

---

## ⚙️ Hướng dẫn Cài đặt & Chạy

### Bước 1: Cấu hình Database
Mở file `src/main/resources/application.properties` và cập nhật thông tin DB của bạn:

```properties
server:
port: 8080
servlet:
context-path: /game

spring:
application:
name: game

datasource:
url: jdbc:mysql://root:jfTSrMWYBojiXDTlqVhqyykzaBkYcdfT@trolley.proxy.rlwy.net:38096/guessnum
username: root
password: jfTSrMWYBojiXDTlqVhqyykzaBkYcdfT
driver-class-name: com.mysql.cj.jdbc.Driver

jpa:
hibernate:
ddl-auto: update
show-sql: true
database-platform: org.hibernate.dialect.MySQLDialect

jwt:
signerKey: f4257e12ffe887aea06b0a18319bbe23e9ad8bb37ccd5ae925d9c7be5da0812937492ad89822bf05d3bbfdcdefdb007b4b0646c83524f3bd14d89b9e42944d84
valid-duration: 3600 # in second
refreshable-duration: 36000 # in seconds
```
### Bước 2: Chạy ứng dụng
Mở terminal tại thư mục gốc và chạy lệnh:
```mvn spring-boot:run```

### Bước 3: Trải nghiệm
Sau khi server khởi động, mở trình duyệt và truy cập: 👉 http://localhost:8080/game

(Giao diện sẽ tự động tải, bạn không cần cài đặt thêm server frontend nào khác).

---
## 🔌 Danh sách API (API Documentation)
Dưới đây là các Endpoint chính của hệ thống:

| Method | Endpoint | Yêu cầu Auth | Mô tả |
| :--- | :--- | :---: | :--- |
| `POST` | `/user/register` | ❌ | Đăng ký tài khoản mới (Có validate email/pass). |
| `POST` | `/auth/login` | ❌ | Đăng nhập, trả về JWT Token. |
| `GET` | `/user/leaderboard` | ✅ | Lấy Top 10 người chơi điểm cao nhất. |
| `GET` | `/user/me` | ✅ | Lấy thông tin (Tên, Email, Score, Turns). |
| `POST` | `/user/guess` | ✅ | Gửi số đoán (1-5). Trả về kết quả thắng/thua. |
| `POST` | `/user/buy-turns` | ✅ | Mua thêm 5 lượt chơi. |
| `POST` | `/auth/logout` | ✅ | Đăng xuất. |
---
## 🧪 Kịch bản Test Nhanh (Testing Flow)
1. Đăng ký: Tạo tài khoản mới tại màn hình Register. 
2. Đăng nhập: Đăng nhập để vào màn hình Game. 
3. Kiểm tra thông tin: Nhìn lên góc trái, bạn sẽ thấy Tên và Email vừa đăng ký. 
4. Mua lượt: Ban đầu lượt chơi = 0. Bấm nút "🛒 Buy 5 Turns". 
5. Chơi game: Chọn một số bất kỳ và bấm "GUESS NOW". 
6. Quan sát: Nút sẽ bị khóa (Loading...) trong khi chờ server xử lý.
7. Kết quả: Thông báo Thắng/Thua hiện ra, điểm số và lượt chơi cập nhật ngay lập tức. 
8. Leaderboard: Bấm nút reload (↻) ở bảng xếp hạng để xem thứ hạng mới nhất.
---
Author: [Hoàng Nữ Phương Nhung]
