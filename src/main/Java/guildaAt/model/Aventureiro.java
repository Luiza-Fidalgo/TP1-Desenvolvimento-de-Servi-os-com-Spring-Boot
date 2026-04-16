package guildaAt.model;

import lombok.Data;
import java.util.UUID;

@Data
public class Aventureiro {
    private UUID id;
    private String nome;
    private Classe classe;
    private int nivel;
    private boolean ativo = true;
    private Companheiro companheiro;
}