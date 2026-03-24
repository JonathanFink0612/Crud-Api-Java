package com.api.pessoa.mapper;

import com.api.pessoa.dto.request.EnderecoRequest;
import com.api.pessoa.dto.response.EnderecoResponse;
import com.api.pessoa.entity.Endereco;
import org.mapstruct.*;

@Mapper(
    componentModel = "spring",
    nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE
)
public interface EnderecoMapper {

    @Mapping(target = "pessoa", ignore = true)
    Endereco toEntity(EnderecoRequest request);

    EnderecoResponse toResponse(Endereco endereco);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "pessoa", ignore = true)
    void updateEntityFromRequest(EnderecoRequest request, @MappingTarget Endereco endereco);
}
