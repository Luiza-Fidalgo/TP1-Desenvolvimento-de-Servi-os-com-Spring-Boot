package guildaAt.dto;

import guildaAt.model.Classe;
import lombok.AllArgsConstructor;
import lombok.Data;
import java.util.UUID;

@Data
@AllArgsConstructor
public class AventureiroResumoDTO {
    private UUID id;
    private String nome;
    private Classe classe;
    private int nivel;
    private boolean ativo;
}