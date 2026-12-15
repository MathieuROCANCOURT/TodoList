package fr.fms.todolist.web;

import fr.fms.todolist.business.CategoryService;
import fr.fms.todolist.business.TaskService;
import fr.fms.todolist.dto.TaskDto;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;
import java.time.ZoneId;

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

    @GetMapping("/add_task")
    public String addTask(Model model) {
        model.addAttribute("task", new TaskDto());
        model.addAttribute("categories", this.categoryService.getAllCategories());
        model.addAttribute("today", LocalDate.now(ZoneId.systemDefault()).toString());

        return "task";
    }

    @PostMapping("/save_task")
    public String saveArticle(@ModelAttribute("task") @Valid TaskDto taskDto, BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("categories", this.categoryService.getAllCategories());
            return "task";
        }

        this.taskService.saveTask(new Task(
                taskDto.getId(),
                taskDto.getName(),
                taskDto.getDate(),
                taskDto.getDescription(),
                taskDto.getProgress(),
                this.categoryService.getCategoryById(taskDto.getCategoryId())
        ));
        return "redirect:/";
    }
}
