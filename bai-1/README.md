# Bài 1: Khởi tạo ELK Stack bằng Docker Compose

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
Sửa ELASTICSEARCH_HOSTS từ http://elasticsearch:9300 thành http://elasticsearch:9200. Cổng 9200 dùng HTTP REST, 9300 dùng giao thức transport giữa các node Elasticsearch. Kibana phải dùng HTTP. Trong mạng Compose lấy hostname theo tên service (không dùng localhost).
```sh
curl http://localhost:9200/_cluster/health?pretty
curl http://localhost:5601/api/status
```
Kỳ vọng cluster yellow/green và Kibana available sau khi khởi động. Nếu chưa ready, xem docker compose logs elasticsearch kibana. Đã bổ sung Logstash làm lựa chọn ELK thay Fluentd.
