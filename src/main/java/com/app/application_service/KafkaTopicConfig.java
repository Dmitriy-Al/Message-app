package com.app.application_service;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;
import org.springframework.kafka.core.KafkaAdmin;

@Configuration
public class KafkaTopicConfig {
    /*
    partitions(n) — это устанавливаемый потолок параллелизма для одной consumer-группы. Kafka назначает
    каждую партицию ровно одному consumer'у из группы, поэтому: Consumer'ов меньше, чем партиций
    (например, 3 на 6 партиций) — нормально: каждый получит по 2 партиции и будет обрабатывать их
    последовательно. Consumer'ов ровно столько же, сколько партиций (6 на 6) — идеальная картина:
    каждый получает по одной партиции, максимальный параллелизм. Consumer'ов больше, чем партиций
    (например, 10 на 6) — технически можно, но лишние 4 будут простаивать: им просто нечего назначить,
    они останутся в группе без партиций. Ошибки не будет, но и пользы тоже.
    Правило «каждая партиция в рамках одной consumer-группы принадлежит ровно одному consumer'у» — это
    жёсткий инвариант протокола consumer-групп Kafka, а не настройка. Именно он превращает число партиций
    в потолок параллелизма. Причины: офсет коммитится на уровне партиции (это просто число — позиция в
    логе партиции). Если бы две консюмера в одной группе читали одну партицию, они бы конкурировали за
    один и тот же офсет и мешали друг другу. Гарантия порядка действует только внутри партиции. Два
    консюмера на одной партиции обрабатывали бы сообщения параллельно и нарушали порядок, который Kafka
    вам обещает. Group coordinator при ребалансировке назначает партиции по принципу «одна партиция —
    один владелец».
     */

    // Этот бин ничего не возвращает в ваш код — он нужен только Spring'у, чтобы создать топик при старте.
    @Bean
    public NewTopic userEventsTopic() {
        return TopicBuilder.name("message-events")
            .partitions(3)         // по максимальному числу consumer'ов в группе
            .replicas(1)            // для локальной разработки; в prod ≥ 3
            // .compact()           // если нужен компактированный топик (политика очистки)
            .config("retention.ms", String.valueOf(7 * 24 * 60 * 60 * 1000L)) // 7 дней
            .build();
    }

    // Если у вас несколько топиков, можно объединить их в один бин
    @Bean
    public KafkaAdmin.NewTopics allTopics() {
        return new KafkaAdmin.NewTopics(
            TopicBuilder.name("user-events").partitions(6).replicas(1).build(),
            TopicBuilder.name("order-events").partitions(6).replicas(1).build()
        );
    }

}
/**
 Динамическое создание/изменение через KafkaAdmin (для администрирования):
 Если топики нужно создавать во время работы (например, в multi-tenant
 приложении или в интеграционных тестах), используется KafkaAdmin.createOrModifyTopics()

 @Service
 public class TopicAdminService {

 private final KafkaAdmin kafkaAdmin;

 public TopicAdminService(KafkaAdmin kafkaAdmin) {
 this.kafkaAdmin = kafkaAdmin;
 }

 public void createOrUpdateTopic(String name, int partitions, short replicas) {
 NewTopic topic = TopicBuilder.name(name)
 .partitions(partitions)
 .replicas(replicas)
 .build();
 kafkaAdmin.createOrModifyTopics(topic); // идемпотентно
 }

 public void deleteTopics(List<String> names) {
 kafkaAdmin.deleteTopics(names);
 }
 }
 */
