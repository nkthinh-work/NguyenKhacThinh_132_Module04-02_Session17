# Kiểm tra trước khi nộp

1. Giải nén, mở từng thư mục bai-1 ... bai-5.
2. Chạy `docker compose config` để validate cấu hình Compose thực tế.
3. Chạy `docker compose up -d --build` và làm các lệnh trong README từng bài.
4. Quan sát Discover trên Kibana; tạo Index Pattern theo bài, chọn khoảng thời gian Last 15 minutes, refresh nếu chưa thấy log.
5. Dừng stack bằng `docker compose down` trước khi chạy bài tiếp theo.

Đã kiểm tra cú pháp YAML/XML, đường dẫn các file được mount, cấu hình chính và tính toàn vẹn ZIP. Môi trường tạo bài không có Docker hoặc Maven để build, khởi chạy và kiểm chứng end-to-end; các kết quả mô tả trong từng README là kết quả mong đợi, không phải số liệu hoặc ảnh chụp thực nghiệm.
