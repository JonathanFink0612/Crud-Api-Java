package com.api.pessoa.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Dados para criação ou atualização de um Endereço")
public class EnderecoRequest {

    @NotBlank(message = "Logradouro é obrigatório")
    @Size(max = 200, message = "Logradouro deve ter no máximo 200 caracteres")
    @Schema(description = "Nome da rua, avenida, etc.", example = "Rua das Flores", requiredMode = Schema.RequiredMode.REQUIRED)
    private String logradouro;

    @NotBlank(message = "Número é obrigatório")
    @Size(max = 10, message = "Número deve ter no máximo 10 caracteres")
    @Schema(description = "Número do imóvel", example = "123", requiredMode = Schema.RequiredMode.REQUIRED)
    private String numero;

    @Size(max = 100, message = "Complemento deve ter no máximo 100 caracteres")
    @Schema(description = "Complemento do endereço (opcional)", example = "Apto 42")
    private String complemento;

    @NotBlank(message = "Bairro é obrigatório")
    @Size(max = 100, message = "Bairro deve ter no máximo 100 caracteres")
    @Schema(description = "Bairro", example = "Centro", requiredMode = Schema.RequiredMode.REQUIRED)
    private String bairro;

    @NotBlank(message = "Cidade é obrigatória")
    @Size(max = 100, message = "Cidade deve ter no máximo 100 caracteres")
    @Schema(description = "Cidade", example = "São Paulo", requiredMode = Schema.RequiredMode.REQUIRED)
    private String cidade;

    @NotBlank(message = "Estado é obrigatório")
    @Pattern(regexp = "^[A-Z]{2}$", message = "Estado deve ser uma UF válida com 2 letras maiúsculas (ex: SP)")
    @Schema(description = "Unidade Federativa (UF) com 2 letras maiúsculas", example = "SP", requiredMode = Schema.RequiredMode.REQUIRED)
    private String estado;

    @NotBlank(message = "CEP é obrigatório")
    @Pattern(regexp = "^\\d{8}$", message = "CEP deve conter exatamente 8 dígitos numéricos")
    @Schema(description = "CEP (somente números, 8 dígitos)", example = "01310100", requiredMode = Schema.RequiredMode.REQUIRED)
    private String cep;

    @Schema(description = "Indica se este é o endereço principal da pessoa", example = "true", defaultValue = "false")
    private Boolean principal = false;
}
