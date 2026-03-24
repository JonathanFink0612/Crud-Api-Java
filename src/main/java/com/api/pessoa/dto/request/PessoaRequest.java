package com.api.pessoa.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.*;
import org.hibernate.validator.constraints.br.CPF;

import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Dados para criação ou atualização de uma Pessoa")
public class PessoaRequest {

    @NotBlank(message = "Nome é obrigatório")
    @Size(min = 2, max = 150, message = "Nome deve ter entre 2 e 150 caracteres")
    @Schema(description = "Nome completo da pessoa", example = "João da Silva", requiredMode = Schema.RequiredMode.REQUIRED)
    private String nome;

    @NotBlank(message = "CPF é obrigatório")
    @CPF(message = "CPF inválido")
    @Schema(description = "CPF da pessoa (somente números)", example = "12345678901", requiredMode = Schema.RequiredMode.REQUIRED)
    private String cpf;

    @Email(message = "E-mail inválido")
    @Size(max = 150, message = "E-mail deve ter no máximo 150 caracteres")
    @Schema(description = "E-mail da pessoa", example = "joao.silva@email.com")
    private String email;

    @Past(message = "Data de nascimento deve ser no passado")
    @Schema(description = "Data de nascimento (formato: YYYY-MM-DD)", example = "1990-05-15")
    private LocalDate dataNascimento;

    @Schema(description = "Lista de telefones da pessoa", example = "[\"(11) 91234-5678\"]")
    private List<@Pattern(regexp = "^[\\d\\s().+\\-]+$", message = "Telefone inválido") String> telefones;
}
