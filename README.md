# StoreX - Bài tập ELK & Filebeat
5 bài độc lập, sử dụng 5 Docker Compose riêng. Chạy từng bài để tránh đụng port.
- [Bài 1: Khởi tạo ELK Stack bằng Docker Compose](bai-1/README.md)
- [Bài 2: Logstash nhận log JSON từ Spring Boot](bai-2/README.md)
- [Bài 3: Phân loại Log theo Index](bai-3/README.md)
- [Bài 4: Phân tích và sửa lỗi Lost Log](bai-4/README.md)
- [Bài 5: Filebeat thay Logstash TCP](bai-5/README.md)
## Môi trường
- Docker Desktop hoặc Docker Engine và Compose v2, Internet để tải image và Maven dependencies.
- Khuyến nghị Docker có ít nhất 6GB RAM. Nếu Elasticsearch báo vm.max_map_count thấp, trên Linux chạy sudo sysctl -w vm.max_map_count=262144; Docker Desktop làm theo cấu hình WSL/VM tương ứng.
- ELK 7.17.0 theo đề, chỉ dùng local lab; các port host giới hạn loopback, security tắt. Không đem cấu hình này ra Internet.
- Mỗi backend có API /api/hello, /api/error (log exception có chủ đích nhưng HTTP 200 để tiện kiểm thử), POST /api/burst?count=10000.
- Có thể kiểm tra cấu hình Compose bằng docker compose config. Chạy thử thực tế theo README từng bài.
- Không commit log, target, secret hay dữ liệu container.
