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
    List<Task> searchTaskByNameContainingIgnoreCase(String name);

    List<Task> searchTaskByNameContainingIgnoreCaseAndCategory_Id(String name, long categoryId);
}
