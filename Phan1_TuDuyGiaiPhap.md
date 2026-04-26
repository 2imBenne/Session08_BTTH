# [BTTH]: Giải cứu hệ thống "MedBooking" khỏi rác dữ liệu - Phần 1: Tư duy giải pháp

### 1. Vì sao đã có JavaScript chặn ở Frontend rồi mà hệ thống vẫn lọt tuổi âm (-5) khi dùng Postman?
Frontend (HTML/JavaScript) chỉ là lớp khiên bảo vệ **phía Client (trình duyệt của người dùng)**. Khi người dùng thao tác trên trình duyệt, các đoạn mã JavaScript sẽ chặn lại nếu nhập sai.
Tuy nhiên, khi sử dụng các công cụ như **Postman**, người dùng (hoặc hacker/đối thủ) sẽ tạo và gửi trực tiếp các **HTTP Request** qua môi trường mạng thẳng vào **Server (Backend)**, bỏ qua hoàn toàn giao diện Web và các đoạn mã kiểm tra JavaScript của Frontend. 
Nếu Backend không có cơ chế Validation độc lập (như Bean Validation của Spring), nó sẽ nhận trọn vẹn dữ liệu rác, biến thành đối tượng Java và đẩy thẳng vào CSDL. Do đó, quy tắc sống còn là: **"Không bao giờ tin tưởng hoàn toàn dữ liệu từ Frontend đưa xuống, bắt buộc phải có Validation tại Backend!"**

### 2. Để giải quyết triệt để Bẫy 1 (patientName = " "), bạn sẽ chọn sử dụng annotation nào trong 3 loại: @NotNull, @NotEmpty, hay @NotBlank? Giải thích lý do lựa chọn.
Để giải quyết Bẫy 1 (tên chỉ chứa toàn khoảng trắng), lựa chọn đúng nhất là **`@NotBlank`**.

**Lý do:**
*   **`@NotNull`**: Chỉ kiểm tra dữ liệu có bị `null` (chưa khởi tạo) hay không. Nếu người dùng gửi lên `""` (chuỗi rỗng) hoặc `"   "` (khoảng trắng), đối tượng đã được khởi tạo (khác `null`) nên sẽ **VƯỢT QUA** chốt chặn này.
*   **`@NotEmpty`**: Kiểm tra dữ liệu không `null` và độ dài lớn hơn 0 (`length > 0`). Tuy nhiên, nếu gửi lên chuỗi `"   "` (3 dấu cách), độ dài là 3 (lớn hơn 0), nên sẽ **VƯỢT QUA** chốt chặn này.
*   **`@NotBlank`**: Kiểm tra dữ liệu không `null` VÀ sau khi cắt bỏ tất cả khoảng trắng ở hai đầu (`trim`), độ dài vẫn phải lớn hơn 0. Nếu gửi chuỗi `"   "`, sau khi cắt khoảng trắng nó sẽ thành chuỗi rỗng `""` có độ dài = 0, nên sẽ **BỊ CHẶN LẠI**. Đây là annotation sinh ra chính xác để trị cái "Bẫy 1" này.
