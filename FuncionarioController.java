package br.uniesp.si.techback.funcionario.controller;

import br.uniesp.si.techback.funcionario.dto.FuncionarioRequestDTO;
import br.uniesp.si.techback.funcionario.dto.FuncionarioResponseDTO;
import br.uniesp.si.techback.funcionario.service.FuncionarioService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("/api/funcionarios")
@CrossOrigin(origins = "*")
public class FuncionarioController {

    private final FuncionarioService service;

    public FuncionarioController(FuncionarioService service) {
        this.service = service;
    }

    /**
     * POST /api/funcionarios - Criar novo funcionário
     */
    @PostMapping
    public ResponseEntity<FuncionarioResponseDTO> criar(
            @Valid @RequestBody FuncionarioRequestDTO dto) {

        FuncionarioResponseDTO novo = service.criar(dto);

        URI uri = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(novo.getId())
                .toUri();

        return ResponseEntity.created(uri).body(novo);
    }

    /**
     * GET /api/funcionarios - Listar todos com paginação
     */
    @GetMapping
    public ResponseEntity<Page<FuncionarioResponseDTO>> listar(Pageable pageable) {
        Page<FuncionarioResponseDTO> page = service.listarTodos(pageable);
        return ResponseEntity.ok(page);
    }

    /**
     * GET /api/funcionarios/{id} - Buscar por ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<FuncionarioResponseDTO> buscar(@PathVariable Long id) {
        FuncionarioResponseDTO funcionario = service.buscarPorId(id);
        return ResponseEntity.ok(funcionario);
    }

    /**
     * PUT /api/funcionarios/{id} - Atualizar funcionário
     */
    @PutMapping("/{id}")
    public ResponseEntity<FuncionarioResponseDTO> atualizar(
            @PathVariable Long id,
            @Valid @RequestBody FuncionarioRequestDTO dto) {

        FuncionarioResponseDTO atualizado = service.atualizar(id, dto);
        return ResponseEntity.ok(atualizado);
    }

    /**
     * DELETE /api/funcionarios/{id} - Deletar funcionário
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        service.deletar(id);
        return ResponseEntity.noContent().build();
    }
}