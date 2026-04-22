Phần 1 – Phân tích
Tại sao Hibernate bắt buộc phải có @Id?  
Mỗi Entity trong Hibernate phải có một khóa chính để phân biệt từng bản ghi trong bảng. Annotation @Id dùng để đánh dấu thuộc tính nào là khóa chính. Nếu thiếu, Hibernate không biết cách ánh xạ và quản lý vòng đời của đối tượng -> báo lỗi "No identifier specified for entity".

Cách cấu hình để tên bảng trong DB khác với tên Class trong Java?  
Dùng annotation @Table(name = "tên_bảng"). Ví dụ: @Table(name = "medicines"). Nhờ đó, Hibernate sẽ ánh xạ Entity Medicine sang bảng medicines thay vì mặc định lấy tên class.