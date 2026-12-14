# Bài 3: Phân loại Log theo Index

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
Logstash output sử dụng index => "%{[app_name]}-%{+YYYY.MM.dd}". app_name do LogstashEncoder gửi từ spring.application.name. Tắt ILM ở output để không ghi qua rollover alias mặc định. Filter đặt unknown-service nếu app_name thiếu hoặc không hợp lệ.
Hai container chạy cùng mã nguồn nhưng cấu hình APP_NAME khác nhau.
```sh
curl http://localhost:8080/api/hello
curl http://localhost:8081/api/hello
curl 'http://localhost:9200/_cat/indices?v'
```
Kỳ vọng có user-service-YYYY.MM.dd và order-service-YYYY.MM.dd (ngày UTC của event). Tạo index pattern user-service-* và order-service-* trong Kibana để lọc riêng.
