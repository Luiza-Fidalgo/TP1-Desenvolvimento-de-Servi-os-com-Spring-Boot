package guildaAt.dto;

import guildaAt.model.Classe;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record RegistroAventureiroDTO(
        @NotBlank(message = "nome é obrigatório") String nome,
        @NotNull(message = "classe é obrigatória") Classe classe,
        @Min(value = 1, message = "nível deve ser maior ou igual a 1") int nivel
) {}