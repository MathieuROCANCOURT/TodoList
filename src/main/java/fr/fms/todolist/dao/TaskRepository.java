package fr.fms.todolist.dao;

import fr.fms.todolist.entities.Task;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> searchTaskByNameContainingIgnoreCase(String name);

    List<Task> searchTaskByNameContainingIgnoreCaseAndCategory_Id(String name, long categoryId);
}
