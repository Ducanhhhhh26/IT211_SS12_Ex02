Xây dựng RESTful API quản lý sách (Book) với đầy đủ CRUD. Dữ liệu lưu trong ArrayList. Tích hợp Spring AOP để tự động ghi log cho mọi method trong controller mà không cần viết log thủ công trong từng method.

III. YÊU CẦU THAO TÁC

Model Book: id (Long), title (String), author (String), price (Double).

API cần triển khai:

Method

Endpoint

Mô tả

Status OK

Status lỗi

GET

/api/books

Lấy tất cả sách

200 OK

–

GET

/api/books/{id}

Lấy sách theo ID

200 OK

404

POST

/api/books

Thêm sách mới (ID tự sinh)

201 Created

400

PUT

/api/books/{id}

Cập nhật toàn bộ thông tin sách

200 OK

404

DELETE

/api/books/{id}

Xóa sách

204 No Content

404



LoggingAspect yêu cầu:

Bước 1: @Before– áp dụng cho tất cả method trong controller, log ra: tên method được gọi + danh sách tham số đầu vào.

Bước 2: @AfterReturning– áp dụng cho tất cả method trong service, log ra: tên method + kết quả trả về.

Bước 3: @Around– áp dụng cho tất cả method trong controller, đo thời gian thực thi (ms) và log ra console.

Kiểm thử Postman:

GET all, GET by id (thành công & 404), POST (201), PUT (200 & 404), DELETE (204 & 404).

Chụp màn hình console hiển thị log AOP tương ứng với từng lần gọi API.
(file .json) kiểm thử từng API.