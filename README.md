# 23110235_ Phạm Võ Nhất Kha

Bài thực hành lập trình Web bài tập 07

**Mô tả:**
Tạo project Spring Boot thực hiện chức năng CRUD và tìm kiếm phân trang cho chức năng **Category** sử dụng **Thymeleaf** và **Thymeleaf Dialect** để làm view và layout cho web.

**Bố cục trang:**

* `header` (chứa hình của mình)
* `content`
* `footer` (chứa thông tin của sinh viên thực hiện)

**Link truy cập (local):**
[http://localhost:8088/views/admin/categories/searchpaginated](http://localhost:8088/views/admin/categories/searchpaginated)

---

## Nội dung chi tiết

### Chức năng chính

* Tạo, đọc, sửa, xóa (CRUD) danh mục (Category).
* Tìm kiếm danh mục theo từ khóa.
* Phân trang (pagination) cho danh sách kết quả tìm kiếm.
* Giao diện được xây dựng bằng Thymeleaf, sử dụng Thymeleaf Dialect để tái sử dụng layout (header/footer/content).

### Yêu cầu

* Java 17+ (hoặc version tương thích với Spring Boot của bạn)
* Maven hoặc Gradle
* MySQL (hoặc H2 cho môi trường phát triển)

### Cấu trúc dự án (gợi ý)

* `src/main/java` - code nguồn (controllers, services, repositories, models)
* `src/main/resources/templates` - các file Thymeleaf (layout, fragments, category pages)
* `src/main/resources/static` - ảnh (ảnh header), CSS, JS
* `application.properties` hoặc `application.yml` - cấu hình kết nối DB, port

### Cấu hình port (ví dụ)

```properties
server.port=8088
```

### Chạy dự án (ví dụ dùng Maven)

1. Cấu hình `application.properties` với thông tin database.
2. Chạy migrate/khởi tạo schema nếu cần.
3. Build và chạy:

```bash
mvn clean install
mvn spring-boot:run
```

4. Mở trình duyệt và truy cập URL ở trên.

---

### Ghi chú về giao diện

* Phần header dùng một `fragment` Thymeleaf chứa hình ảnh cá nhân (đặt file ảnh vào `static/images` và include vào header fragment).
* Footer chứa thông tin sinh viên: tên, mã số, lớp (nếu cần).
* Trang `searchpaginated` hiển thị form tìm kiếm và bảng kết quả có phân trang.

---

**Sinh viên thực hiện:** 23110235 - Phạm Võ Nhất Kha
