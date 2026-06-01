# PHÂN TÍCH VI PHẠM NGUYÊN TẮC THIẾT KẾ

## 1. Vấn đề trong mã nguồn hiện tại

Trong `TransactionService`, việc chèn code tính thời gian thủ công:

```java
long startTime = System.currentTimeMillis();

long endTime = System.currentTimeMillis();
System.out.println("LOG: processPayment chạy trong " + (endTime - startTime) + "ms");
```

## 2. Vi phạm các nguyên tắc thiết kế

### 2.1. Vi phạm nguyên tắc **Single Responsibility Principle (SRP)**

- **TransactionService** có 2 trách nhiệm:
  1. Xử lý logic nghiệp vụ thanh toán
  2. Ghi log hiệu năng (performance logging)
  
- Theo SRP, một class chỉ nên có một lý do để thay đổi. Nhưng ở đây:
  - Thay đổi logic nghiệp vụ → phải sửa TransactionService
  - Thay đổi cách ghi log → cũng phải sửa TransactionService

### 2.2. Vi phạm nguyên tắc **Separation of Concerns (SoC)**

- **Cross-cutting concern** (mối quan tâm xuyên suốt) như logging, security, transaction không nên lẫn lộn với business logic
- Code tính thời gian là một cross-cutting concern, không phải là nghiệp vụ chính của service

### 2.3. Vi phạm nguyên tắc **DRY (Don't Repeat Yourself)**

- Nếu có nhiều service khác cũng cần ghi log hiệu năng, ta phải copy-paste đoạn code tính thời gian vào từng method
- Dẫn đến code trùng lặp, khó bảo trì

### 2.4. Vi phạm nguyên tắc **Open/Closed Principle (OCP)**

- Code không mở cho mở rộng, đóng cho sửa đổi
- Muốn thêm/bỏ logging → phải sửa trực tiếp vào service class
- Không thể bật/tắt logging một cách linh hoạt

## 3. Giải pháp: Sử dụng AOP (Aspect-Oriented Programming)

### 3.1. Ưu điểm của AOP

- **Tách biệt concerns**: Logic nghiệp vụ và logging được tách riêng
- **Tái sử dụng**: Một Aspect có thể áp dụng cho nhiều service
- **Dễ bảo trì**: Thay đổi cách logging chỉ cần sửa ở một nơi (Aspect)
- **Linh hoạt**: Có thể bật/tắt, cấu hình pointcut dễ dàng

### 3.2. Cách hoạt động

- Sử dụng **@Around advice** để bao quanh method execution
- Aspect tự động:
  1. Ghi nhận thời gian bắt đầu
  2. Thực thi method gốc
  3. Ghi nhận thời gian kết thúc
  4. Tính toán và log thời gian chạy

### 3.3. Kết quả

- **TransactionService** chỉ chứa logic nghiệp vụ thuần túy
- **PerformanceLoggingAspect** đảm nhiệm việc ghi log hiệu năng
- Tuân thủ SRP, SoC, DRY, OCP
