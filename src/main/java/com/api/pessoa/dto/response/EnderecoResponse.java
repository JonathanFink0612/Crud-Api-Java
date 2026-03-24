package com.api.pessoa.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Dados de retorno de um Endereço")
public class EnderecoResponse {

    @Schema(description = "ID único do endereço")
    private Long id;

    @Schema(description = "Logradouro")
    private String logradouro;

    @Schema(description = "Número")
    private String numero;

    @Schema(description = "Complemento")
    private String complemento;

    @Schema(description = "Bairro")
    private String bairro;

    @Schema(description = "Cidade")
    private String cidade;

    @Schema(description = "Estado (UF)")
    private String estado;

    @Schema(description = "CEP")
    private String cep;

    @Schema(description = "Endereço principal")
    private Boolean principal;

    @Schema(description = "Data de criação do registro")
    private LocalDateTime criadoEm;

    @Schema(description = "Data da última atualização")
    private LocalDateTime atualizadoEm;
}
