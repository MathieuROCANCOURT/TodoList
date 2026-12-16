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
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank(message = "Le nom de la tâche est obligatoire.")
    @Size(min = 1, max = 100, message = "Le nom de la tâche doit contenir entre 1 et 100 caractères.")
    private String name;
    @NotNull(message = "La date butoir est obligatoire.")
    @Future(message = "La date doit être aujourd'hui ou dans le future.")
    private LocalDate date;
    private String description;
    @NotNull(message = "La progression doit être indiqué.")
    @Min(value = 0, message = "La valeur de progression doit être au minimum à 0.")
    @Max(value = 100, message = "La valeur de progression doit être au maximum à 100.")
    private int progress;

    @NotNull(message = "La tâche doit avoir une catégorie.")
    @ManyToOne
    private Category category;
}
