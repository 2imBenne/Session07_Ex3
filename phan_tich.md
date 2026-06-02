# Phân Tích: Bảo Mật Động Bằng Custom Annotation

## 1. Định nghĩa Input / Output

### Giao dịch `withdraw(double amount, String otp)`
| Chiều | Mô tả |
|-------|-------|
| **Input** | `amount` – số tiền cần rút (double) |
| | `otp` – mã xác thực một lần do user nhập (String) |
| **Output** | `String` – thông báo kết quả giao dịch |

### Giao dịch `transfer(String toUser, double amount, String otp)`
| Chiều | Mô tả |
|-------|-------|
| **Input** | `toUser` – tài khoản người nhận (String) |
| | `amount` – số tiền chuyển (double) |
| | `otp` – mã xác thực một lần (String) |
| **Output** | `String` – thông báo kết quả giao dịch |

### Giao dịch `getBalance()`
| Chiều | Mô tả |
|-------|-------|
| **Input** | Không có |
| **Output** | `String` – thông tin số dư tài khoản |

### Bẫy dữ liệu (Data Trap) cho OTP
| Trường hợp | Kết quả |
|------------|---------|
| `otp = null` | Trả lỗi: "OTP không được để trống" |
| `otp = ""` (chuỗi rỗng) | Trả lỗi: "OTP không được để trống" |
| `otp = "   "` (chỉ khoảng trắng) | Trả lỗi: "OTP không được để trống" |
| `otp` sai | Trả lỗi: "OTP không hợp lệ" |
| `otp` đúng | Cho phép thực thi phương thức |

---

## 2. Tại Sao Dùng Custom Annotation Tối Ưu Hơn Pointcut Theo Tên Hàm?

### Cách thông thường: Pointcut quét theo tên hàm

```java
@Around("execution(* com.session07_bai3.service.TransactionService.withdraw(..))" +
        " || execution(* com.session07_bai3.service.TransactionService.transfer(..))")
public Object checkOtp(ProceedingJoinPoint joinPoint) { ... }
```

### Cách tối ưu: Custom Annotation `@RequiresOTP`

```java
@Around("@annotation(com.session07_bai3.annotation.RequiresOTP)")
public Object checkOtp(ProceedingJoinPoint joinPoint) { ... }
```

---

### So Sánh Chi Tiết

| Tiêu chí | Pointcut theo tên hàm | Custom Annotation `@RequiresOTP` |
|----------|----------------------|----------------------------------|
| **Khả năng mở rộng** | Mỗi lần thêm hàm mới phải sửa Pointcut expression | Chỉ cần thêm `@RequiresOTP` vào hàm mới, Aspect không đổi |
| **Rủi ro sai sót** | Cao – dev dễ quên cập nhật Pointcut | Thấp – annotation rõ ràng, IDE báo lỗi nếu thiếu |
| **Tính biểu đạt** | Pointcut expression khó đọc với người mới | `@RequiresOTP` tự mô tả ý định ngay tại chỗ khai báo |
| **Phạm vi áp dụng** | Bị ràng buộc vào package/class/tên hàm cụ thể | Áp dụng cho bất kỳ class nào trong toàn project |
| **Coupling** | Aspect phải biết tên hàm cụ thể → coupling chặt | Aspect chỉ phụ thuộc vào annotation → coupling lỏng |
| **Bảo trì** | Khi đổi tên hàm phải sửa cả Pointcut | Đổi tên hàm, annotation tự động đi theo |
| **Tài liệu hóa** | Logic bảo mật ẩn trong Aspect, không thấy ở Service | `@RequiresOTP` ngay trên hàm, dev đọc code biết ngay |

### Phân Tích Nguyên Tắc Thiết Kế

**Pointcut theo tên vi phạm nguyên tắc Open/Closed:**
- Mỗi khi thêm giao dịch `payLoan()`, `topUp()`,... dev phải **mở lại** file Aspect để chỉnh sửa → dễ gây regression bug.

**Custom Annotation tuân thủ Open/Closed:**
- Aspect **đóng để sửa đổi** (không cần chỉnh), chỉ cần **mở để mở rộng** bằng cách dán `@RequiresOTP` lên hàm mới.

**Tóm lại:** Custom Annotation biến quy tắc bảo mật thành một "hợp đồng" (contract) rõ ràng được đặt ngay tại nơi khai báo nghiệp vụ, thay vì ẩn náu trong một chuỗi expression khó bảo trì ở Aspect.
