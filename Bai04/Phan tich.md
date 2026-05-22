# PHÂN TÍCH BÀI 04

## 1. So sánh @RestControllerAdvice và @AfterThrowing

| Tiêu chí | @RestControllerAdvice | @AfterThrowing |
|---|---|---|
| Phạm vi hoạt động | Hoạt động ở tầng Controller/Web | Hoạt động ở tầng Service/AOP |
| Mục đích chính | Trả HTTP Response lỗi cho Client | Ghi log/Audit lỗi nội bộ |
| Khả năng đổi cấu trúc JSON | Có | Không |
| Có thể trả status code | Có | Không |
| Can thiệp dữ liệu trả về API | Có | Không |
| Ghi log ngầm | Hạn chế | Rất tốt |
| Phù hợp xử lý bảo mật API | Có | Không |
| Làm rác tầng Service | Không | Không |
| Có thể bắt Exception tập trung | Có | Có |

---

## 2. Lựa chọn công cụ

### @RestControllerAdvice dùng để:
- Xử lý lỗi HTTP tập trung
- Trả JSON lỗi chuẩn cho Frontend
- Ẩn StackTrace và thông tin nội bộ hệ thống

Ví dụ:
```json
{
  "status": 404,
  "message": "Không tìm thấy"
}