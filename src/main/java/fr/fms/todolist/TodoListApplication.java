package fr.fms.todolist;

import fr.fms.todolist.business.CategoryService;
import fr.fms.todolist.business.TaskService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class TodoListApplication implements CommandLineRunner {
    private TaskService taskService;
    private CategoryService categoryService;

    public TodoListApplication(TaskService taskService, CategoryService categoryService) {
        this.taskService = taskService;
        this.categoryService = categoryService;
    }

    public static void main(String[] args) {
        SpringApplication.run(TodoListApplication.class, args);
    }
}
