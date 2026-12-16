/**
 * Layer Data Access Object handle the communication between Database and the business layer.
 *
 * @author: Mathieu ROCANCOURT
 */
package fr.fms.todolist.dao;

import fr.fms.todolist.entities.Task;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 * Task DAO with CRUD methods.
 */
public interface TaskRepository extends JpaRepository<Task, Long> {
    /**
     * Search all task containing the task name to ignore cases.
     *
     * @param name Task name search.
     * @return Tasks list.
     */
    List<Task> searchTaskByNameContainingIgnoreCase(String name);

    /**
     * Search all task containing the task name to ignore cases AND the category by ID.
     *
     * @param name Task name search.
     * @param categoryId Category ID search.
     * @return Tasks list.
     */
    List<Task> searchTaskByNameContainingIgnoreCaseAndCategory_Id(String name, long categoryId);
}
