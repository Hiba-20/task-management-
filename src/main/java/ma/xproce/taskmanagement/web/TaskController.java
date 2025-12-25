package ma.xproce.taskmanagement.web;

import ma.xproce.taskmanagement.dao.entities.Task;
import ma.xproce.taskmanagement.dao.repositories.TaskRepository;
import ma.xproce.taskmanagement.metier.ITaskCreationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/tasks")
public class TaskController {
    @Autowired
    private TaskRepository taskRepository;

    @Autowired
    private ITaskCreationService taskCreationService;

    @GetMapping
    public String listTasks(Model model) {
        model.addAttribute("tasks", taskCreationService.getAllTasks());
        return "tasks/list";
    }

    @PostMapping("/create")
    public String createTask(@RequestParam("title") String title, @RequestParam("username") String username) {
        taskCreationService.createTask(title, username);
        return "succes";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("task",new Task());
        return "tasks/createTask";
    }
}
