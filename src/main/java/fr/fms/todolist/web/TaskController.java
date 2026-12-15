package fr.fms.todolist.web;

import fr.fms.todolist.business.CategoryService;
import fr.fms.todolist.business.TaskService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class TaskController {
    private final TaskService taskService;
    private final CategoryService categoryService;

    public TaskController(TaskService taskService, CategoryService categoryService) {
        this.taskService = taskService;
        this.categoryService = categoryService;
    }

    @GetMapping("/")
    public String home(Model model,
                       @RequestParam(name = "keyword", defaultValue = "") String keyword,
                       @RequestParam(name = "categoryId", defaultValue = "0") long categoryId) {
        model.addAttribute("tasks", this.taskService.searchTask(keyword, categoryId));
        model.addAttribute("keyword", keyword);
        model.addAttribute("categoryId", categoryId);
        model.addAttribute("categories", this.categoryService.getAllCategories());

        return "tasks";
    }
}
