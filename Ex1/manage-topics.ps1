# Script tạo 3 Topic dược phẩm và kiểm tra chi tiết Partition trên container pharmacy-kafka
Write-Host "=== 1. Creating Topics ===" -ForegroundColor Cyan
docker exec pharmacy-kafka /opt/kafka/bin/kafka-topics.sh --bootstrap-server localhost:9092 --create --if-not-exists --topic medicine-stock-events --partitions 3 --replication-factor 1
docker exec pharmacy-kafka /opt/kafka/bin/kafka-topics.sh --bootstrap-server localhost:9092 --create --if-not-exists --topic medicine-price-updates --partitions 1 --replication-factor 1
docker exec pharmacy-kafka /opt/kafka/bin/kafka-topics.sh --bootstrap-server localhost:9092 --create --if-not-exists --topic pharmacy-notifications --partitions 2 --replication-factor 1

Write-Host "`n=== 2. Listing All Topics ===" -ForegroundColor Cyan
docker exec pharmacy-kafka /opt/kafka/bin/kafka-topics.sh --bootstrap-server localhost:9092 --list

Write-Host "`n=== 3. Describing Topic Partitions ===" -ForegroundColor Cyan
docker exec pharmacy-kafka /opt/kafka/bin/kafka-topics.sh --bootstrap-server localhost:9092 --describe --topic medicine-stock-events
docker exec pharmacy-kafka /opt/kafka/bin/kafka-topics.sh --bootstrap-server localhost:9092 --describe --topic medicine-price-updates
docker exec pharmacy-kafka /opt/kafka/bin/kafka-topics.sh --bootstrap-server localhost:9092 --describe --topic pharmacy-notifications
