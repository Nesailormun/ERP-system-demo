package ru.cleverit.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.cleverit.model.Task;
import ru.cleverit.model.TaskStatus;
import ru.cleverit.repository.TaskRepository;

import java.util.List;
import java.util.Optional;

@Service
public class TaskService {

    private final TaskRepository taskRepository;
    private final KafkaMessageService kafkaMessageService;

    public TaskService(TaskRepository taskRepository, KafkaMessageService kafkaMessageService) {
        this.taskRepository = taskRepository;
        this.kafkaMessageService = kafkaMessageService;
    }

    public List<Task> findAll() {
        return taskRepository.findAll();
    }

    public Optional<Task> findById(Long id) {
        return taskRepository.findById(id);
    }

    public Task save(Task task) {
        return taskRepository.save(task);
    }

    @Transactional
    public Optional<Task> updateStatus(Long id, TaskStatus newStatus) {
        Optional<Task> optionalTask = taskRepository.findById(id);
        if (optionalTask.isPresent()) {
            Task task = optionalTask.get();
            TaskStatus oldStatus = task.getStatus();
            task.setStatus(newStatus);
            Task savedTask = taskRepository.save(task);

            // Отправляем событие в Kafka только если статус изменился
            if (!newStatus.equals(oldStatus)) {
                kafkaMessageService.sendStatusChangeEvent(savedTask);
            }

            return Optional.of(savedTask);
        }
        return Optional.empty();
    }

    public void deleteById(Long id) {
        taskRepository.deleteById(id);
    }

    public List<Task> findByStatus(TaskStatus status) {
        return taskRepository.findByStatus(status);
    }
}