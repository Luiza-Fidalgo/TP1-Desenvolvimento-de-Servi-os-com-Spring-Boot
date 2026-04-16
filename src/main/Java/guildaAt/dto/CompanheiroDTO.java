package guildaAt.dto;

import guildaAt.model.Especie;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CompanheiroDTO(
        @NotBlank(message = "nome é obrigatório")
        String nome,

        @NotNull(message = "especie é obrigatória")
        Especie especie,

        @Min(value = 0, message = "lealdade deve estar entre 0 e 100")
        @Max(value = 100, message = "lealdade deve estar entre 0 e 100")
        int lealdade
) {}