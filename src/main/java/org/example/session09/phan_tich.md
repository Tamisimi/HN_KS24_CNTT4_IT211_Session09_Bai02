## Xác định cấp độ log đúng cho từng trường hợp:

- **Áp dụng mã giảm giá thành công** → **INFO**  
  Lý do: Đây là hành vi bình thường, cần ghi nhận để theo dõi hoạt động hệ thống.

- **Mã giảm giá hết hạn hoặc không hợp lệ** → **WARN**  
  Lý do: Đây là lỗi do người dùng gây ra (không phải lỗi hệ thống), cần cảnh báo nhưng không phải là lỗi nghiêm trọng.

- **Lỗi mất kết nối database hoặc lỗi hệ thống** → **ERROR**  
  Lý do: Đây là lỗi nội bộ hệ thống, cần được ưu tiên xử lý khẩn cấp.

**Kết luận:** Việc sử dụng đúng log level giúp log file dễ đọc, dễ lọc và hỗ trợ debug hiệu quả hơn.

---