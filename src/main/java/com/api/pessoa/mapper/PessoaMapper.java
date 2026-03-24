package com.api.pessoa.mapper;

import com.api.pessoa.dto.request.PessoaRequest;
import com.api.pessoa.dto.response.PessoaResponse;
import com.api.pessoa.entity.Pessoa;
import org.mapstruct.*;

@Mapper(
    componentModel = "spring",
    uses = {EnderecoMapper.class},
    nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE
)
public interface PessoaMapper {

    Pessoa toEntity(PessoaRequest request);

    PessoaResponse toResponse(Pessoa pessoa);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntityFromRequest(PessoaRequest request, @MappingTarget Pessoa pessoa);
}
