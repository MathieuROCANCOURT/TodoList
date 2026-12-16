/**
 * Layer Data Access Object handle the communication between Database and the business layer.
 *
 * @author: Mathieu ROCANCOURT
 */
package fr.fms.todolist.dao;

import fr.fms.todolist.entities.Category;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Category DAO with CRUD methods.
 */
public interface CategoryRepository extends JpaRepository<Category, Long> {
}
