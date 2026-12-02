BOOKSTORE MVP - HƯỚNG DẪN CHẠY TRÊN ECLIPSE

1. Yêu cầu:
   - JDK 17 trở lên
   - Eclipse IDE for Enterprise Java and Web Developers (có Maven)
   - MySQL Server 8.x
   - Internet lần đầu để Maven tải dependencies và Bootstrap CDN

2. Tạo database:
   - Mở MySQL Workbench.
   - Mở file database/bookstore.sql và Execute toàn bộ.
   - Database được tạo tên bookstore.

3. Cấu hình mật khẩu MySQL:
   - Mở src/main/resources/application.properties.
   - Thay YOUR_MYSQL_PASSWORD bằng mật khẩu MySQL của máy bạn.
   - Nếu tài khoản MySQL không phải root, sửa spring.datasource.username.

4. Import vào Eclipse:
   - File > Import > Maven > Existing Maven Projects.
   - Chọn thư mục BookStore (thư mục chứa pom.xml).
   - Finish, chờ Maven tải thư viện.
   - Nếu báo lỗi, nhấn chuột phải project > Maven > Update Project.

5. Chạy:
   - Mở BookStoreApplication.java.
   - Run As > Java Application (hoặc Spring Boot App nếu Eclipse có Spring Tools).
   - Truy cập http://localhost:8080/books

6. Chức năng:
   - Xem danh sách sách.
   - Tìm theo tên sách hoặc tác giả.
   - Thêm sách.
   - Sửa sách.
   - Xóa sách (có xác nhận).

LƯU Ý:
- Đây là MVP phục vụ bài tập trong một ngày, không phải hệ thống thương mại điện tử hoàn chỉnh.
- Chưa có đăng nhập, giỏ hàng, thanh toán hoặc quản lý đơn hàng.
- Cấu hình ddl-auto=update để JPA cập nhật cấu trúc bảng; nên import SQL trước để có dữ liệu mẫu.
