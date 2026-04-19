Phần 1: Phân tích logic:
- đoạn code trên lại gây ra hiện tượng "mất trí nhớ"? Lỗi do cơ chế của HttpServletRequest hay do lệnh redirect?
- Vì : HttpServletRequest : Chỉ tồn tại từ khi trình duyệt gửi yêu cầu đến khi server trả về kết quả
- khi  dùng redirect sẽ bị mất vì mỗi request tồn tại độc lập nên mỗi lần bấm chuột là một lần tạo một request mới , cái cũ sẽ mất 
* 