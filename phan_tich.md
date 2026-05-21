# Phân tích lỗi: Chặn hành động bằng ngoại lệ

## Vấn đề: Tại sao `System.out.println` trong `@Before` Advice không thể ngăn chặn phương thức gốc thực thi?

**Nguyên nhân:**

1. **`@Before` chạy trước phương thức mục tiêu, nhưng không có cơ chế can thiệp luồng:**
   - `@Before` advice chỉ được thiết kế để thực thi **trước** khi joinPoint (phương thức gốc) chạy.
   - Nó không có quyền bỏ qua hay hủy bỏ việc gọi `proceed()` — việc đó thuộc về `@Around`.
   - Sau khi khối lệnh trong `@Before` kết thúc (dù có in log hay không), chương trình **tự động** chuyển sang thực thi phương thức gốc.

2. **`System.out.println` chỉ ghi log, không làm gián đoạn luồng xử lý:**
   - In ra màn hình là một thao tác I/O thuần túy, không ảnh hưởng đến control flow.
   - Phương thức vẫn kết thúc bình thường (không ném exception), nên AOP runtime coi như advice đã hoàn thành nhiệm vụ và tiếp tục gọi phương thức gốc.

3. **Không có cơ chế "từ chối" trong `@Before`:**
   - Không giống `@Around` (có quyền gọi/không gọi `proceed()`), `@Before` không có khả năng chặn.
   - Cách duy nhất để `@Before` ngăn phương thức gốc chạy là **ném ra ngoại lệ (exception)**, làm hỏng luồng thực thi.

## Kết luận:

> Chỉ in log trong `@Before` không thể ngăn phương thức gốc thực thi vì `@Before` advice không có quyền kiểm soát việc gọi `proceed()`. Để chặn, bắt buộc phải **ném ngoại lệ** (throw RuntimeException / AccessDeniedException) nhằm phá vỡ luồng chương trình.
