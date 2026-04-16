package guildaAt.controller;

import guildaAt.dto.*;
import guildaAt.model.*;
import guildaAt.service.GuildaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/aventureiros")
public class GuildaController {

    @Autowired
    private GuildaService service;

    @PostMapping
    public ResponseEntity<Aventureiro> registrar(@Valid @RequestBody RegistroAventureiroDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.registrar(dto));
    }

    @GetMapping
    public ResponseEntity<List<AventureiroResumoDTO>> listar(
            @RequestParam(required = false) Classe classe,
            @RequestParam(required = false) Boolean ativo,
            @RequestParam(required = false) Integer nivelMin,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        if (page < 0 || size < 1 || size > 50) return ResponseEntity.badRequest().build();

        List<AventureiroResumoDTO> lista = service.listar(classe, ativo, nivelMin, page, size);
        long totalItems = service.contarTotal(classe, ativo, nivelMin);
        long totalPages = (long) Math.ceil((double) totalItems / size);

        HttpHeaders headers = new HttpHeaders();
        headers.add("X-Total-Count", String.valueOf(totalItems));
        headers.add("X-Page", String.valueOf(page));
        headers.add("X-Size", String.valueOf(size));
        headers.add("X-Total-Pages", String.valueOf(totalPages));

        return ResponseEntity.ok().headers(headers).body(lista);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Aventureiro> buscar(@PathVariable UUID id) {
        return ResponseEntity.ok(service.buscarOuFalhar(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> atualizar(@PathVariable UUID id, @Valid @RequestBody RegistroAventureiroDTO dto) {
        service.atualizar(id, dto);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> inativar(@PathVariable UUID id) {
        service.inativar(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/recrutar")
    public ResponseEntity<Void> reativar(@PathVariable UUID id) {
        service.reativar(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}/companheiro")
    public ResponseEntity<Void> definirCompanheiro(@PathVariable UUID id, @Valid @RequestBody CompanheiroDTO dto) {
        service.gerenciarCompanheiro(id, dto);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}/companheiro")
    public ResponseEntity<Void> removerCompanheiro(@PathVariable UUID id) {
        service.removerCompanheiro(id);
        return ResponseEntity.noContent().build();
    }
}