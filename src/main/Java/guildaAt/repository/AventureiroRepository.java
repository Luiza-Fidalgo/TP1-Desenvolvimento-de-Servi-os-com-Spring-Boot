package guildaAt.repository;

import guildaAt.model.Aventureiro;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class AventureiroRepository {

    private final List<Aventureiro> banco = new ArrayList<>();


    public void salvar(Aventureiro aventureiro) {
        banco.add(aventureiro);
    }


    public List<Aventureiro> listarTodos() {
        return banco;
    }


    public Optional<Aventureiro> buscarPorId(UUID id) {

        return banco.stream()
                .filter(a -> a.getId().equals(id))
                .findFirst();
    }

}