# Phân tích: Vì sao không dùng System.out.println() trên Production

- **Không có cơ chế quản lý log (level, rotation, file, định dạng)**  
  System.out.println() chỉ in ra console, không phân biệt được mức độ (INFO, WARN, ERROR, TRACE, DEBUG), không cấu hình được nơi lưu (file, console, remote server), không có log rotation. Dẫn đến log dễ bị tràn, khó kiểm soát kích thước, khó vận hành trên môi trường thật.

- **Khó tra cứu, giám sát và phân tích log**  
  Các hệ thống monitoring/logging như ELK, Loki, Splunk... cần log có cấu trúc (ít nhất là theo format cố định hoặc JSON) và có metadata (timestamp, thread, logger name, level...). System.out.println() không cung cấp những thông tin này nên rất khó đánh chỉ mục, lọc theo user, request, service, traceId, v.v.

- **Dễ mất log và khó debug sự cố sản xuất**  
  Khi server restart, stdout thường không được lưu trữ lâu dài hoặc bị ghi đè. Trong khi đó, logger (Logback/SLF4J) có thể cấu hình ghi file, rolling, backup, gửi sang hệ thống log tập trung. Nếu chỉ dùng System.out.println() thì sau khi hệ thống gặp lỗi và khởi động lại, gần như không còn “dấu vết” để phân tích root cause.
