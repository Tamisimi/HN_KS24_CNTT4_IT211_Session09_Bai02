# PHÂN TÍCH - Từ bỏ System.out.println()

## 3 lý do tuyệt đối không dùng System.out.println() trên Production:

- **Không có mức độ log (level)**: Không phân biệt được thông tin (info), cảnh báo (warn), lỗi (error), debug... dẫn đến khó theo dõi.
- **Không có cấu trúc và context**: Khó tìm kiếm, không ghi được timestamp, class name, thread name, userId... khi hệ thống chạy nhiều request cùng lúc.
- **Không thể quản lý tập trung**: Log không được ghi vào file, không rotate, không tích hợp với ELK Stack, Splunk, Datadog... nên khi server restart là mất hết lịch sử lỗi.

→ Dùng `System.out.println()` chỉ phù hợp khi develop, không bao giờ được dùng trên Production.

---

**Hoàn thành phân tích.**