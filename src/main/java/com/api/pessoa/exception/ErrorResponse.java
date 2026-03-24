package com.api.pessoa.exception;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@Schema(description = "Payload de resposta de erro")
public class ErrorResponse {

    @Schema(description = "Momento do erro")
    private LocalDateTime timestamp;

    @Schema(description = "Código HTTP")
    private int status;

    @Schema(description = "Tipo do erro")
    private String erro;

    @Schema(description = "Mensagem descritiva")
    private String mensagem;

    @Schema(description = "Caminho da requisição")
    private String caminho;

    @Schema(description = "Lista de erros de validação de campos")
    private List<CampoErro> errosCampo;

    @Getter
    @Setter
    @AllArgsConstructor
    @NoArgsConstructor
    @Schema(description = "Erro de validação de campo específico")
    public static class CampoErro {
        @Schema(description = "Nome do campo")
        private String campo;

        @Schema(description = "Mensagem de erro do campo")
        private String mensagem;
    }
}
