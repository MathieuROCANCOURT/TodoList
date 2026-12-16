/**
 * Create "To do list" web application and edit the tasks.
 * The tasks can sorted by keyword and by category.
 *
 * @author: Mathieu ROCANCOURT
 */
package fr.fms.todolist;

import fr.fms.todolist.business.CategoryService;
import fr.fms.todolist.business.TaskService;
import fr.fms.todolist.entities.Category;
import fr.fms.todolist.entities.Task;
import org.jspecify.annotations.NonNull;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.time.LocalDate;

/**
 * Init program with create data to save in the database.
 */
@SpringBootApplication
public class TodoListApplication implements CommandLineRunner {
    /**
     * Service where permit to make request on database with tasks.
     */
    private final TaskService taskService;
    /**
     * Service where permit to make request on database with categories.
     */
    private final CategoryService categoryService;

    /**
     * Create constructor to make SQL request to permit to create multiples tasks and categories in run method.
     *
     * @param taskService     Service to make SQL request with tasks
     * @param categoryService Service to make SQL request with categories.
     */
    public TodoListApplication(TaskService taskService, CategoryService categoryService) {
        this.taskService = taskService;
        this.categoryService = categoryService;
    }

    /**
     * Start to launch the web application.
     *
     * @param args Input arguments from command line.
     */
    static void main(String[] args) {
        SpringApplication.run(TodoListApplication.class, args);
    }


    /**
     * Create categories and tasks in database.
     *
     * @param args incoming main method arguments.
     */
    @Override
    public void run(String @NonNull ... args) {
        Category cleaner = this.categoryService.saveCategory(new Category(null, "Ménage", null));
        Category computer = this.categoryService.saveCategory(new Category(null, "Ordinateur", null));
        Category administration = this.categoryService.saveCategory(new Category(null, "Administration", null));

        this.taskService.saveTask(new Task(null, "Passer le balai", LocalDate.of(2026, 12, 20), "", 0, cleaner));
        this.taskService.saveTask(new Task(null, "Faire la poussière", LocalDate.of(2026, 12, 19), "Faire sur les meubles en bois.", 0, cleaner));
        this.taskService.saveTask(new Task(null, "Apprentissage d'Excel", LocalDate.of(2027, 1, 4), "Cours débutant", 0, computer));
        this.taskService.saveTask(new Task(null, "Réparer un PC", LocalDate.of(2027, 1, 17), "", 5, computer));
        this.taskService.saveTask(new Task(null, "Payer l'impôt sur le logement", LocalDate.of(2026, 12, 24), "Coût: 1300€", 20, administration));
        this.taskService.saveTask(new Task(null, "Changer d'adresse", LocalDate.of(2026, 12, 19), "Modifier l'adresse auprès de la CAF", 30, administration));
        this.taskService.saveTask(new Task(null, "Dossier mutuelle", LocalDate.of(2026, 12, 31), "Remplir dossier auprès de ma nouvelle mutuelle", 60, administration));
        this.taskService.saveTask(new Task(null, "Nettoyer les portes", LocalDate.of(2026, 12, 18), "Avec de la pierre blanche", 100, cleaner));
    }
}
