# Yêu cầu xử lý danh sách String

## Mục tiêu

Viết một phương thức nhận vào danh sách `ArrayList<String>` và trả về danh sách
các phần tử có chứa ký tự `@`, sau khi chuẩn hóa từng phần tử theo quy tắc bên
dưới.

## Quy tắc xử lý

Với mỗi chuỗi trong danh sách:

1. Nếu chuỗi không chứa `@`, không đưa chuỗi đó vào danh sách kết quả.
2. Nếu chuỗi có một hoặc nhiều ký tự `@`:
   - Giữ nguyên phần chuỗi đứng trước các ký tự `@`.
   - Xóa các ký tự `@` nằm trước ký tự `@` cuối cùng.
   - Giữ lại ký tự `@` cuối cùng.
   - Xóa toàn bộ nội dung đứng sau ký tự `@` cuối cùng và thay bằng `...`.

Có thể hiểu kết quả là: lấy phần trước ký tự `@` cuối cùng, bỏ các ký tự `@`
trong phần đó, rồi nối với `@...`.

## Ví dụ

| Chuỗi đầu vào | Chuỗi đầu ra |
|---|---|
| `tran.the.dung@vsi-international.com` | `tran.the.dung@...` |
| `dungtt@gmail.com` | `dungtt@...` |
| `VietSoftw@re@vsi-international.com` | `VietSoftwre@...` |
| `d@ung@vsi-international.com` | `dung@...` |
| `Java` | Không đưa vào danh sách kết quả |

## Dữ liệu ví dụ trong đề

Danh sách được nêu gồm các giá trị:

```text
Java
JavaCore
List
ArrayList
tran.the.dung@vsi-international.com
dungtt@gmail.com
d@ung@vsi-international.com
VietSoftw@re@vsi-international.com
@@@gmail.com
```

Lưu ý: đề bài nói danh sách có 10 phần tử, nhưng hiện chỉ liệt kê 9 giá trị.
Với chuỗi `@@@gmail.com`, áp dụng quy tắc trên sẽ cho kết quả `@...` (không còn
ký tự nào trước dấu `@` cuối cùng).
