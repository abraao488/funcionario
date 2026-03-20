package br.uniesp.si.techback.funcionario.mapper;

import br.uniesp.si.techback.funcionario.dto.FuncionarioRequestDTO;
import br.uniesp.si.techback.funcionario.dto.FuncionarioResponseDTO;
import br.uniesp.si.techback.funcionario.model.Funcionario;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class FuncionarioMapper {

    public Funcionario toEntity(FuncionarioRequestDTO dto) {
        Funcionario funcionario = new Funcionario();
        funcionario.setNome(dto.getNome());
        funcionario.setEmail(dto.getEmail());
        funcionario.setCargo(dto.getCargo());
        return funcionario;
    }

    public FuncionarioResponseDTO toDTO(Funcionario entity) {
        return new FuncionarioResponseDTO(
                entity.getId(),
                entity.getNome(),
                entity.getEmail(),
                entity.getCargo()
        );
    }

    public List<FuncionarioResponseDTO> toDTOList(List<Funcionario> entities) {
        return entities.stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }
}