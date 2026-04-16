package guildaAt.service;

import guildaAt.dto.AventureiroResumoDTO; // IMPORTANTE
import guildaAt.dto.CompanheiroDTO;
import guildaAt.dto.RegistroAventureiroDTO;
import guildaAt.exception.RecursoNaoEncontradoException;
import guildaAt.model.Aventureiro;
import guildaAt.model.Classe;
import guildaAt.model.Companheiro;
import guildaAt.repository.AventureiroRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class GuildaService {

    @Autowired
    private AventureiroRepository repository;

    public Aventureiro registrar(RegistroAventureiroDTO dto) {
        Aventureiro a = new Aventureiro();
        a.setId(UUID.randomUUID());
        a.setNome(dto.nome());
        a.setClasse(dto.classe());
        a.setNivel(dto.nivel());
        a.setAtivo(true);
        repository.salvar(a);
        return a;
    }

    public List<AventureiroResumoDTO> listar(Classe classe, Boolean ativo, Integer nivelMin, int page, int size) {

        List<Aventureiro> filtrado = repository.listarTodos().stream()
                .filter(a -> classe == null || a.getClasse() == classe)
                .filter(a -> ativo == null || a.isAtivo() == ativo)
                .filter(a -> nivelMin == null || a.getNivel() >= nivelMin)
                .sorted(Comparator.comparing(Aventureiro::getId)) // REQUISITO: Ordenar por ID
                .collect(Collectors.toList());

        int inicio = page * size;
        if (inicio >= filtrado.size()) {
            return List.of();
        }

        int fim = Math.min(inicio + size, filtrado.size());

        return filtrado.subList(inicio, fim).stream()
                .map(a -> new AventureiroResumoDTO(
                        a.getId(),
                        a.getNome(),
                        a.getClasse(),
                        a.getNivel(),
                        a.isAtivo()
                ))
                .collect(Collectors.toList());
    }

    public long contarTotal(Classe classe, Boolean ativo, Integer nivelMin) {
        return repository.listarTodos().stream()
                .filter(a -> classe == null || a.getClasse() == classe)
                .filter(a -> ativo == null || a.isAtivo() == ativo)
                .filter(a -> nivelMin == null || a.getNivel() >= nivelMin)
                .count();
    }

    public Aventureiro buscarOuFalhar(UUID id) {
        return repository.buscarPorId(id)
                .orElseThrow(RecursoNaoEncontradoException::new);
    }

    public void atualizar(UUID id, RegistroAventureiroDTO dto) {
        Aventureiro a = buscarOuFalhar(id);
        a.setNome(dto.nome());
        a.setClasse(dto.classe());
        a.setNivel(dto.nivel());
    }

    public void inativar(UUID id) {
        Aventureiro a = buscarOuFalhar(id);
        a.setAtivo(false);
    }

    public void reativar(UUID id) {
        Aventureiro a = buscarOuFalhar(id);
        a.setAtivo(true);
    }

    public void gerenciarCompanheiro(UUID id, CompanheiroDTO dto) {
        Aventureiro a = buscarOuFalhar(id);
        Companheiro c = new Companheiro();
        c.setNome(dto.nome());
        c.setEspecie(dto.especie());
        c.setLealdade(dto.lealdade());
        a.setCompanheiro(c);
    }

    public void removerCompanheiro(UUID id) {
        Aventureiro a = buscarOuFalhar(id);
        a.setCompanheiro(null);
    }
}