package fr.fms.todolist.business;

import fr.fms.todolist.dao.CategoryRepository;
import fr.fms.todolist.entities.Category;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {
    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    List<Category> getAllCategories() {
        return this.categoryRepository.findAll();
    }

    Category getCategoryById(Long id) {
        return this.categoryRepository.findById(id).orElse(null);
    }

    Category saveCategory(Category category) {
        return this.categoryRepository.save(category);
    }

    void deleteTask(Long id) {
        this.categoryRepository.deleteById(id);
    }
}
