/**
 * Entities link to the database.
 *
 * @author: Mathieu ROCANCOURT
 */
package fr.fms.todolist.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Collection;

/**
 * Category storage in database and edit the contraints.
 */
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Category {
    /**
     * Category identity where is generated l'ID.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    /**
     * Category name necessary and contains between 1 and 100 characters.
     */
    @NotNull(message = "Le nom de la catégorie est obligatoire")
    @Size(min = 1, max = 100, message = "Le nom doit contenir entre 1 et 100 caractères.")
    @Column(unique = true)
    private String name;

    /**
     * Articles associate to a category.
     */
    @OneToMany(mappedBy = "category")
    private Collection<Task> tasks;
}
