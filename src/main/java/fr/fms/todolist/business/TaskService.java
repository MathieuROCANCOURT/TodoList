package fr.fms.todolist.business;

import fr.fms.todolist.dao.TaskRepository;
import fr.fms.todolist.entities.Task;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {
    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    List<Task> getAllTasks() {
        return this.taskRepository.findAll();
    }

    List<Task> searchTask(String keyword, Long categoryId) {
        if (categoryId == 0) {
            return this.taskRepository.searchTaskByNameContainingIgnoreCase(keyword);
        }
        return this.taskRepository.searchTaskByNameContainingIgnoreCaseAndCategory_Id(keyword, categoryId);
    }

    Task getTaskById(Long id) {
        return this.taskRepository.findById(id).orElse(null);
    }

    Task saveTask(Task task) {
        return this.taskRepository.save(task);
    }

    void deleteTask(Long id) {
        this.taskRepository.deleteById(id);
    }
}
