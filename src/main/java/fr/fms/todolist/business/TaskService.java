/**
 * Personalize the method to make SQL request method and interact with web layer and dao layer.
 *
 * @author: Mathieu ROCANCOURT
 */
package fr.fms.todolist.business;

import fr.fms.todolist.dao.TaskRepository;
import fr.fms.todolist.entities.Task;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Task service is used to personalize the request and personalize condition.
 */
@Service
public class TaskService {
    /**
     * Task service is used to personalize the request and personalize condition.
     */
    private final TaskRepository taskRepository;

    /**
     * Task service with his repository.
     *
     * @param taskRepository SQL request to database in task table
     */
    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    /**
     * Search all tasks by task name contains the keyword or by keyword and category.
     *
     * @param keyword    Keyword to search in task name.
     * @param categoryId Category ID to search or 0 is all categories.
     * @return Tasks list.
     */
    public List<Task> searchTask(String keyword, Long categoryId) {
        if (categoryId == 0) {
            return this.taskRepository.searchTaskByNameContainingIgnoreCase(keyword);
        }
        return this.taskRepository.searchTaskByNameContainingIgnoreCaseAndCategory_Id(keyword, categoryId);
    }

    /**
     * Get a task by this ID.
     *
     * @param id Task ID.
     * @return The task or null if ID isn't in task table.
     */
    public Task getTaskById(Long id) {
        return this.taskRepository.findById(id).orElse(null);
    }

    /**
     * Save the task in database.
     *
     * @param task Task to save in database.
     * @return Task save or throws.
     */
    public Task saveTask(Task task) {
        return this.taskRepository.save(task);
    }

    /**
     * Delete a task in database by this ID.
     *
     * @param id Task ID.
     */
    public void deleteTask(Long id) {
        this.taskRepository.deleteById(id);
    }
}
