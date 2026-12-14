# Bài 4: Phân tích và sửa lỗi Lost Log

## Khởi chạy
Cài Docker Desktop/Compose v2, mở terminal trong thư mục bài này:
```sh
docker compose up -d --build
docker compose ps
docker compose logs -f
```
Dừng xem log bằng Ctrl+C (container vẫn chạy). Chờ Elasticsearch, Kibana và bộ thu log khởi động. Truy cập http://localhost:5601. API Elasticsearch: http://localhost:9200.
Dừng bài bằng `docker compose down` trước khi sang bài khác. Không dùng `down -v` nếu muốn giữ log/index.

## Phân tích
Nếu ghi TCP đồng bộ, request thread phải chờ I/O, buffer socket đầy hoặc đích chậm có thể làm tăng latency và timeout. Tuy nhiên LogstashTcpSocketAppender thực tế đã có ring buffer và worker riêng, không phải appender TCP đồng bộ thuần túy. Cấu hình theo yêu cầu đề bài bọc thêm AsyncAppender với queueSize=8192, discardingThreshold=0, neverBlock=true; bộ đệm TCP ringBufferSize=16384, appendTimeout=0.
Root chỉ trỏ ASYNC, ASYNC trỏ LOGSTASH. Khi đầy queue, chọn bỏ event thay vì block request; discardingThreshold=0 không bảo đảm không mất log nếu queue đầy hay tiến trình bị chết. Không có hệ thống đệm RAM nào bảo đảm vừa không block vừa không mất dữ liệu trong quá tải kéo dài. Để cần độ bền, ghi file rồi ship bằng Filebeat (bài 5).
## Kiểm tra quá tải
```sh
curl -X POST 'http://localhost:8080/api/burst?count=10000'
docker compose stop logstash
curl -X POST 'http://localhost:8080/api/burst?count=10000'
docker compose start logstash
curl http://localhost:8080/api/hello
```
API trả attempted và elapsedMs (thời gian enqueue, không phải thời gian đến ES). Lặp thử, đối chiếu eventId với số document truy vấn Elasticsearch để xác định số log thực nhận. Không tuyên bố TPS hoặc zero loss khi chưa đo.
