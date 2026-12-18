/**
 * This web package is the layer where after user make event on screen
 * to interact with database and the web interface.
 *
 * @author: Mathieu ROCANCOURT
 */
package fr.fms.todolist.web;

import fr.fms.todolist.business.CategoryService;
import fr.fms.todolist.business.TaskService;
import fr.fms.todolist.dto.CategoryDto;
import fr.fms.todolist.dto.TaskDto;
import fr.fms.todolist.entities.Category;
import fr.fms.todolist.entities.Task;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;
import java.time.ZoneId;

/**
 * Controller class to make operation on tasks and categories and make SQL requests.
 * That permit to interact with HTML files and make redirection.
 */
@Controller
public class TaskController {
    /**
     * Direction to tasks.html from /resources/templates/.
     */
    private static final String TASKS_STRING = "tasks";
    /**
     * Attribute name to pass in model to get all categories.
     */
    private static final String CATEGORIES_STRING = "categories";
    /**
     * Attribute name to pass in model to get keyword to search in task name.
     */
    private static final String KEYWORD_STRING = "keyword";
    /**
     * Attribute name to pass in model to get the category id to search the task is this category and delete a task.
     */
    private static final String CATEGORY_ID_STRING = "categoryId";
    /**
     * Attribute name to pass in model to get a category.
     */
    private static final String CATEGORY_STRING = "category";

    /**
     * Service where permit to make request on database with tasks.
     */
    private final TaskService taskService;
    /**
     * Service where permit to make request on database with categories.
     */
    private final CategoryService categoryService;

    /**
     * Create constructor to make SQL request on tasks and categories with user request in HTML files.
     *
     * @param taskService     Service to make SQL request with tasks
     * @param categoryService Service to make SQL request with categories.
     */
    public TaskController(TaskService taskService, CategoryService categoryService) {
        this.taskService = taskService;
        this.categoryService = categoryService;
    }

    /**
     * Home page where display all tasks with search by:
     * <ul>
     *     <li>task name</li>
     *     <li>category</li>
     *     <li>task name and category</li>
     * </ul>
     *
     * @param model      Defines a holder for model attributes.
     * @param keyword    Keyword to search by task name
     * @param categoryId Category to search in task
     * @return tasks.html file.
     */
    @GetMapping("/")
    public String home(Model model,
                       @RequestParam(name = KEYWORD_STRING, defaultValue = "") String keyword,
                       @RequestParam(name = CATEGORY_ID_STRING, defaultValue = "0") long categoryId) {
        model.addAttribute(TASKS_STRING, this.taskService.searchTask(keyword, categoryId));
        model.addAttribute(KEYWORD_STRING, keyword);
        model.addAttribute(CATEGORY_ID_STRING, categoryId);
        model.addAttribute(CATEGORIES_STRING, this.categoryService.getAllCategories());

        return TASKS_STRING;
    }

    @PostMapping("/move_task")
    @ResponseBody
    public void moveTask(@RequestParam("id") long id, @RequestParam("progress") int progress) {
        Task task = this.taskService.getTaskById(id);
        this.taskService.saveTask(new Task(task.getId(), task.getName(), task.getDate(),
                task.getDescription(), progress, task.getCategory()));
    }

    /**
     * Permit to user to edit a task.
     *
     * @param id    Task id to edit the task
     * @param model Defines a holder for model attributes.
     * @return task.html file.
     */
    @GetMapping("/edit_task")
    public String editTask(@RequestParam("id") long id, Model model) {
        Task task = this.taskService.getTaskById(id);

        model.addAttribute("task", new TaskDto(
                task.getId(),
                task.getName(),
                task.getDate(),
                task.getDescription(),
                task.getProgress(),
                task.getCategory().getId())
        );
        model.addAttribute(CATEGORIES_STRING, this.categoryService.getAllCategories());
        model.addAttribute("today", LocalDate.now(ZoneId.systemDefault()).toString());
        model.addAttribute(CATEGORY_STRING, new CategoryDto());

        return "task";
    }

    /**
     * Permit to user to add a task.
     *
     * @param model Defines a holder for model attributes.
     * @return task.html file.
     */
    @GetMapping("/add_task")
    public String addTask(Model model) {
        model.addAttribute("task", new TaskDto());
        model.addAttribute(CATEGORIES_STRING, this.categoryService.getAllCategories());
        model.addAttribute("today", LocalDate.now(ZoneId.systemDefault()).toString());
        model.addAttribute(CATEGORY_STRING, new CategoryDto());

        return "task";
    }

    /**
     * Permit to save a task after user click on "Save" button in task.html file.
     *
     * @param taskDto       Task to get all values from form complete by user.
     * @param bindingResult Check if the user inputs in the form.
     * @param model         Defines a holder for model attributes.
     * @return A URL redirection to "/" (tasks.html file) or "/save_task" if wrong data in form.
     */
    @PostMapping("/save_task")
    public String saveTask(@ModelAttribute("task") @Valid TaskDto taskDto, BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute(CATEGORIES_STRING, this.categoryService.getAllCategories());
            model.addAttribute(CATEGORY_STRING, new CategoryDto());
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

    /**
     * Permit to delete a task.
     *
     * @param id                 Task id.
     * @param keyword            Keyword from search bar.
     * @param categoryId         Category to search in task.
     * @param redirectAttributes Defines a holder for model attributes with redirection.
     * @return tasks.html file.
     */
    @PostMapping("/delete_task")
    public String deleteTask(@RequestParam("id") Long id,
                             @RequestParam(name = KEYWORD_STRING, defaultValue = "") String keyword,
                             @RequestParam(name = CATEGORY_ID_STRING, defaultValue = "0") long categoryId,
                             RedirectAttributes redirectAttributes) {
        this.taskService.deleteTask(id);

        redirectAttributes.addAttribute(KEYWORD_STRING, keyword);
        redirectAttributes.addAttribute(CATEGORY_ID_STRING, categoryId);

        return "redirect:/";
    }

    @PostMapping("/add_" + CATEGORY_STRING)
    public String addCategory(@ModelAttribute(CATEGORY_STRING) @Valid CategoryDto categoryDto,
                              BindingResult bindingResult,
                              @RequestParam(value = "taskId", required = false) Long taskId,
                              Model model) {
        if (bindingResult.hasErrors()) {
            TaskDto taskDto;
            if (taskId != null) {
                Task task = this.taskService.getTaskById(taskId);
                taskDto = new TaskDto(task.getId(), task.getName(), task.getDate(), task.getDescription(), task.getProgress(), task.getCategory().getId());
            } else {
                taskDto = new TaskDto();
            }
            model.addAttribute("task", taskDto);

            return taskId != null ? "redirect:/edit_task?id=" + taskId : "redirect:/add_task";
        }

        this.categoryService.createCategory(new Category(null, categoryDto.getName(), null));

        return taskId != null ? "redirect:/edit_task?id=" + taskId : "redirect:/add_task";
    }
}