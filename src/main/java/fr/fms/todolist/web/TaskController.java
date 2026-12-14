package fr.fms.todolist.web;

import fr.fms.todolist.business.CategoryService;
import fr.fms.todolist.business.TaskService;
import fr.fms.todolist.entities.Task;
import org.springframework.stereotype.Controller;

@Controller
public class TaskController {
    private final TaskService taskService;
    private final CategoryService categoryService;

    public TaskController(TaskService taskService, CategoryService categoryService) {
        this.taskService = taskService;
        this.categoryService = categoryService;
    }
}
