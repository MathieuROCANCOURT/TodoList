package fr.fms.todolist.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CategoryDto {
    /**
     * Category ID.
     */
    private Long id;
    /**
     * Category name necessary and contains between 1 and 100 characters.
     */
    @NotBlank(message = "Le nom de la catégorie est obligatoire")
    @Size(min = 1, max = 100, message = "Le nom doit contenir entre 1 et 100 caractères.")
    private String name;
}
