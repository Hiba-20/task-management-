package ma.xproce.taskmanagement.metier;

import ma.xproce.taskmanagement.dao.entities.Task;

import java.util.List;

public interface ITaskCreationService {
    Task createTask(String taskTiltle, String username);
    List<Task> getAllTasks();
}