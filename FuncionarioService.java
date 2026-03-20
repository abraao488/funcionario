package br.uniesp.si.techback.funcionario.service;

import br.uniesp.si.techback.funcionario.dto.FuncionarioRequestDTO;
import br.uniesp.si.techback.funcionario.dto.FuncionarioResponseDTO;
import br.uniesp.si.techback.funcionario.mapper.FuncionarioMapper;
import br.uniesp.si.techback.funcionario.model.Funcionario;
import br.uniesp.si.techback.funcionario.repository.FuncionarioRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class FuncionarioService {

    private final FuncionarioRepository repository;
    private final FuncionarioMapper mapper;

    public FuncionarioService(FuncionarioRepository repository, FuncionarioMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    public FuncionarioResponseDTO criar(FuncionarioRequestDTO dto) {
        if (repository.existsByEmail(dto.getEmail())) {
            throw new FuncionarioException("Já existe um funcionário com este email: " + dto.getEmail());
        }

        Funcionario entity = mapper.toEntity(dto);
        Funcionario saved = repository.save(entity);
        return mapper.toDTO(saved);
    }

    @Transactional(readOnly = true)
    public Page<FuncionarioResponseDTO> listarTodos(Pageable pageable) {
        return repository.findAll(pageable).map(mapper::toDTO);
    }

    @Transactional(readOnly = true)
    public FuncionarioResponseDTO buscarPorId(Long id) {
        Funcionario entity = repository.findById(id)
                .orElseThrow(() -> new FuncionarioNotFoundException(
                        "Funcionário não encontrado com ID: " + id));
        return mapper.toDTO(entity);
    }

    public FuncionarioResponseDTO atualizar(Long id, FuncionarioRequestDTO dto) {
        Funcionario entity = repository.findById(id)
                .orElseThrow(() -> new FuncionarioNotFoundException(
                        "Funcionário não encontrado com ID: " + id));

        if (!entity.getEmail().equals(dto.getEmail()) && repository.existsByEmail(dto.getEmail())) {
            throw new FuncionarioException("Já existe um funcionário com este email: " + dto.getEmail());
        }

        entity.setNome(dto.getNome());
        entity.setEmail(dto.getEmail());
        entity.setCargo(dto.getCargo());

        Funcionario updated = repository.save(entity);
        return mapper.toDTO(updated);
    }

    public void deletar(Long id) {
        if (!repository.existsById(id)) {
            throw new FuncionarioNotFoundException(
                    "Funcionário não encontrado com ID: " + id);
        }
        repository.deleteById(id);
    }

    // Exceções Customizadas
    public static class FuncionarioNotFoundException extends RuntimeException {
        public FuncionarioNotFoundException(String message) {
            super(message);
        }
    }

    public static class FuncionarioException extends RuntimeException {
        public FuncionarioException(String message) {
            super(message);
        }
    }
}