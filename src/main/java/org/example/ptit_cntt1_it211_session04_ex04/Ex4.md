Lỗi 1: Sai HTTP Method – dùng @PostMapping thay vì @PutMapping
POST dùng để tạo tài nguyên mới, không biết trước ID. Ở đây đã có {productId} trên URL — tức là tài nguyên đã tồn tại và cần cập nhật toàn bộ → phải dùng @PutMapping. Gọi POST /products/P001 nhiều lần sẽ tạo nhiều bản ghi mới (non-idempotent), trong khi PUT phải idempotent — gọi N lần cho kết quả như nhau.

Lỗi 2: Sai HTTP Status Code – trả thẳng Product thay vì ResponseEntity
Trả về Product trực tiếp → Spring mặc định 200 OK cho mọi trường hợp, kể cả khi productId không tồn tại. Đúng chuẩn REST phải trả:

200 OK + body khi cập nhật thành công
404 Not Found + thông báo lỗi khi ID không tồn tại

Không dùng ResponseEntity thì không kiểm soát được status code.

Lỗi tiềm ẩn thứ 3: 
Nếu controller đã có @RequestMapping("/api/v1") ở class level, việc viết lại /products/{productId} trong method có thể gây path conflict hoặc duplicate prefix tùy cấu hình.