# Bài 5: Filebeat thay Logstash TCP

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
Backend chỉ ghi JSON line vào /app/logs/storex.log trong volume storex-logs, không kết nối TCP tới Logstash. Filebeat mount volume read-only tại /logs, đọc storex.log và các file đã roll; output.elasticsearch gửi thẳng vào Elasticsearch:9200. filebeat-data giữ registry qua lần restart để theo dõi offset. Dùng log input của Filebeat 7.17 đúng phiên bản đề, json.keys_under_root để parse metadata.
```sh
curl http://localhost:8080/api/hello
curl http://localhost:8080/api/error
docker compose exec backend tail -n 5 /app/logs/storex.log
curl 'http://localhost:9200/_cat/indices?v'
curl 'http://localhost:9200/filebeat-*/_search?pretty'
```
Tạo index pattern filebeat-* (time field @timestamp) ở Kibana, Discover. Dừng Filebeat, gọi hello, bật lại Filebeat để kiểm tra đọc tiếp từ registry:
```sh
docker compose stop filebeat
curl http://localhost:8080/api/hello
docker compose start filebeat
```
Filebeat giúp tách network I/O khỏi app; nếu đĩa đầy hoặc file bị xóa trước khi ship vẫn có thể mất log. Delivery có thể trùng khi retry, không phải exactly-once. Volume và rotation có giới hạn. Không bật bảo mật trong lab local; production phải dùng HTTPS, xác thực, phân quyền và retention phù hợp.
