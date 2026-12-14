# Bài 2: Logstash nhận log JSON từ Spring Boot

## Khởi chạy
Cài Docker Desktop/Compose v2, mở terminal trong thư mục bài này:
```sh
docker compose up -d --build
docker compose ps
docker compose logs -f
```
Dừng xem log bằng Ctrl+C (container vẫn chạy). Chờ Elasticsearch, Kibana và bộ thu log khởi động. Truy cập http://localhost:5601. API Elasticsearch: http://localhost:9200.
Dừng bài bằng `docker compose down` trước khi sang bài khác. Không dùng `down -v` nếu muốn giữ log/index.

## Lời giải
Logback gửi JSON phân cách bởi newline qua TCP cổng 5000. Logstash dùng codec json_lines, không phải plain. Output Elasticsearch nhận các field đã parse.
```sh
curl http://localhost:8080/api/hello
curl http://localhost:8080/api/error
curl 'http://localhost:9200/logstash-*/_search?pretty'
```
Chờ vài giây rồi kiểm tra _source có app_name, message, level và stack_trace với event lỗi, thay vì một chuỗi JSON trong message. Trong Kibana tạo Index Pattern logstash-* với time field @timestamp rồi mở Discover.
