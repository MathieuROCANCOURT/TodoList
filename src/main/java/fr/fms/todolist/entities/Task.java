/**
 * Entities link to the database.
 *
 * @author: Mathieu ROCANCOURT
 */
package fr.fms.todolist.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

/**
 * Task storage in database and edit the contraints.
 */
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Task {
    /**
     * Task identity where is generated l'ID.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    /**
     * Task name with character size between 1 and 100.
     */
    @NotBlank(message = "Le nom de la tâche est obligatoire.")
    @Size(min = 1, max = 100, message = "Le nom de la tâche doit contenir entre 1 et 100 caractères.")
    private String name;
    /**
     * Task deadline where isn't to be null.
     */
    @NotNull(message = "La date butoir est obligatoire.")
    @Future(message = "La date doit être aujourd'hui ou dans le future.")
    private LocalDate date;
    /**
     * Task description where can be null.
     */
    private String description;
    /**
     * Task progress in percentage between 0 and 100 in integer.
     */
    @NotNull(message = "La progression doit être indiqué.")
    @Min(value = 0, message = "La valeur de progression doit être au minimum à 0.")
    @Max(value = 100, message = "La valeur de progression doit être au maximum à 100.")
    private int progress;

    /**
     * Category associate to the task in database and cannot be null.
     */
    @NotNull(message = "La tâche doit avoir une catégorie.")
    @ManyToOne
    private Category category;
}
