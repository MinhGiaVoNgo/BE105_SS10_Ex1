package com.pharmacy.kafkatopics;

import com.pharmacy.kafkatopics.config.KafkaTopicConfig;
import org.apache.kafka.clients.admin.AdminClient;
import org.apache.kafka.clients.admin.TopicDescription;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.kafka.core.KafkaAdmin;
import org.springframework.kafka.test.context.EmbeddedKafka;

import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(properties = "spring.kafka.bootstrap-servers=${spring.embedded.kafka.brokers}")
@EmbeddedKafka(partitions = 1)
class KafkaTopicConfigTest {

    @Autowired
    private KafkaAdmin kafkaAdmin;

    @Test
    void createsThreePharmacyTopicsWithExactPartitionCounts() throws Exception {
        try (AdminClient adminClient = AdminClient.create(kafkaAdmin.getConfigurationProperties())) {
            Map<String, TopicDescription> descriptions = adminClient
                    .describeTopics(List.of(
                            KafkaTopicConfig.MEDICINE_STOCK_EVENTS,
                            KafkaTopicConfig.MEDICINE_PRICE_UPDATES,
                            KafkaTopicConfig.PHARMACY_NOTIFICATIONS
                    ))
                    .allTopicNames()
                    .get();

            assertThat(descriptions.get(KafkaTopicConfig.MEDICINE_STOCK_EVENTS).partitions()).hasSize(3);
            assertThat(descriptions.get(KafkaTopicConfig.MEDICINE_PRICE_UPDATES).partitions()).hasSize(1);
            assertThat(descriptions.get(KafkaTopicConfig.PHARMACY_NOTIFICATIONS).partitions()).hasSize(2);
        }
    }
}
