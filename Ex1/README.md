# Bài tập 1 (SS010): Thiết lập hạ tầng và Quản lý Topic dược phẩm

## Thành phần đi kèm
- `docker-compose.yml`: Chạy Apache Kafka `3.8.0` ở chế độ **KRaft mode** (không cần Zookeeper), tự động khởi tạo 3 Topic qua `kafka-init` và kèm giao diện quản trị **Kafka UI** tại http://localhost:8090.
- `manage-topics.ps1`: Script CLI tạo mới, liệt kê (`--list`) và mô tả chi tiết Partition (`--describe`) cho 3 Topic.
- `kafka-topic-admin/`: Dự án Spring Kafka khai báo `NewTopic` bằng `TopicBuilder` kèm test `@EmbeddedKafka` xác nhận đúng số lượng Partition:
  - `medicine-stock-events`: **3 partitions** (nhập/xuất kho song song)
  - `medicine-price-updates`: **1 partition** (cập nhật giá đảm bảo thứ tự tuyệt đối)
  - `pharmacy-notifications`: **2 partitions** (gửi thông báo)

## Cách chạy và kiểm tra
1. Khởi động hạ tầng Kafka + Kafka UI bằng Docker:
   ```bash
   docker compose up -d
   ```
2. Kiểm tra danh sách Topic & Partition qua CLI:
   ```powershell
   .\manage-topics.ps1
   ```
   hoặc mở trình duyệt vào **Kafka UI**: http://localhost:8090 → mục **Topics**.
3. Chạy kiểm thử tự động với Embedded Kafka:
   ```bash
   cd kafka-topic-admin
   mvn test
   ```
