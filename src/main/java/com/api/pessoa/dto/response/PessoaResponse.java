package com.api.pessoa.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Dados de retorno de uma Pessoa")
public class PessoaResponse {

    @Schema(description = "ID único da pessoa")
    private Long id;

    @Schema(description = "Nome completo")
    private String nome;

    @Schema(description = "CPF formatado")
    private String cpf;

    @Schema(description = "E-mail")
    private String email;

    @Schema(description = "Data de nascimento")
    private LocalDate dataNascimento;

    @Schema(description = "Lista de telefones")
    private List<String> telefones;

    @Schema(description = "Lista de endereços")
    private List<EnderecoResponse> enderecos;

    @Schema(description = "Data de criação do registro")
    private LocalDateTime criadoEm;

    @Schema(description = "Data da última atualização")
    private LocalDateTime atualizadoEm;
}
