package sn.isi.l3gl.core.service;

import sn.isi.l3gl.core.entity.TaskStatus;
import sn.isi.l3gl.core.entity.Task;
import sn.isi.l3gl.core.repository.TaskRepository;

public class TaskService {

    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    // Version 0.0.1-SNAPSHOT
    public Task createTask(Task task) {
        task.setStatus(TaskStatus.TODO);
        return taskRepository.save(task);
    }
}
