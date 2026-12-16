/**
 * Package Data Transfert Object where permit to get data and put on in database
 *
 * @author: Mathieu ROCANCOURT
 */
package fr.fms.todolist.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

/**
 * Create a Data Transfert Object where permit to save in database a task.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TaskDto {
    /**
     * Task ID.
     */
    private Long id;

    /**
     * Task name with character size between 1 and 100.
     */
    @NotBlank(message = "Le nom de la tâche est obligatoire.")
    @Size(min = 1, max = 100, message = "Le nom de la tâche doit contenir entre 1 et 100 caractères.")
    private String name;
    /**
     * Task deadline with English format to where date is accept in HTML.
     */
    @NotNull(message = "La date butoir est obligatoire.")
    @Future(message = "La date doit être aujourd'hui ou dans le future.")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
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
     * ID category associate to the task.
     */
    @NotNull(message = "La tâche doit avoir une catégorie.")
    private Long categoryId;
}
