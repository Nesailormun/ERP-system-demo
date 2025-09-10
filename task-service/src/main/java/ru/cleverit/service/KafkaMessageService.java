package ru.cleverit.service;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import ru.cleverit.dto.TaskKafkaDto;
import ru.cleverit.model.Task;

@Service
public class KafkaMessageService {

    private static final String TOPIC_NAME = "task-status-changed";

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public KafkaMessageService(KafkaTemplate<String, Object> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendStatusChangeEvent(Task task) {

        TaskKafkaDto dto = convertToDto(task);
        kafkaTemplate.send(TOPIC_NAME, dto);
        System.out.println("Sent message to Kafka: " + dto);
    }

    private TaskKafkaDto convertToDto(Task task) {
        TaskKafkaDto dto = new TaskKafkaDto();
        dto.setId(task.getId());
        dto.setTitle(task.getTitle());
        dto.setDescription(task.getDescription());
        dto.setStatus(task.getStatus().name());
        dto.setCreatedAt(task.getCreatedAt());
        dto.setUpdatedAt(task.getUpdatedAt());
        return dto;
    }
}