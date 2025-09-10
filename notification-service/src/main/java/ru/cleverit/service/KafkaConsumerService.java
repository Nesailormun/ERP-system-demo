package ru.cleverit.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Service;
import ru.cleverit.dto.TaskKafkaDto;

@Service
@Slf4j
public class KafkaConsumerService {

    @KafkaListener(topics = "task-status-changed", groupId = "notification-group")
    public void listenTaskStatusChange(@Payload TaskKafkaDto task) {
       log.info("Received Task Status Change Event for task: {}", task.getId());
       log.info("Task '{}' status changed to: {}", task.getTitle(), task.getStatus());

       System.out.printf("Уведомление: Статус задачи '%s' изменен на '%s'%n", task.getTitle(), task.getStatus());
    }
}