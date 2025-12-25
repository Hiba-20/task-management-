package ma.xproce.taskmanagement.metier;

import ma.xproce.taskmanagement.dao.entities.Task;
import ma.xproce.taskmanagement.dao.entities.User;
import ma.xproce.taskmanagement.dao.repositories.TaskRepository;
import ma.xproce.taskmanagement.dao.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service

public class TaskCreationServiceImpl implements ITaskCreationService {
    @Autowired
    private TaskRepository taskRepository;

    @Autowired
    UserRepository userRepository;

    @Override
    public Task createTask(String taskTiltle, String username) {
        User user= userRepository.findByUsername(username);
        Task task=new Task();
        task.setTaskTiltle(taskTiltle);
        task.setUser(user);
        return taskRepository.save(task);
    }

    @Override
    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }
}
