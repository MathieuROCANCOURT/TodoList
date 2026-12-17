/**
 * Personalize the method to make SQL request method and interact with web layer and dao layer.
 *
 * @author: Mathieu ROCANCOURT
 */
package fr.fms.todolist.business;

import fr.fms.todolist.dao.CategoryRepository;
import fr.fms.todolist.entities.Category;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Category service is used to personalize the request and personalize condition.
 */
@Service
public class CategoryService {
    /**
     * Make SQL request to database in category table.
     */
    private final CategoryRepository categoryRepository;

    /**
     * Category service with his repository.
     *
     * @param categoryRepository SQL request to database in category table
     */
    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    public void createCategory(Category category) {
        this.categoryRepository.save(category);
    }

    /**
     * Search all categories in database and return them in List.
     *
     * @return All categories from database.
     */
    public List<Category> getAllCategories() {
        return this.categoryRepository.findAll();
    }

    /**
     * Get a category from database with ID.
     *
     * @param id Category ID.
     * @return A category or null if isn't exist in category table.
     */
    public Category getCategoryById(Long id) {
        return this.categoryRepository.findById(id).orElse(null);
    }

    /**
     * Save a category in database.
     *
     * @param category The category to save in database.
     * @return Category after save in database with an ID.
     */
    public Category saveCategory(Category category) {
        return this.categoryRepository.save(category);
    }
}
