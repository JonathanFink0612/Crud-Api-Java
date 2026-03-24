package com.api.pessoa.controller;

import com.api.pessoa.dto.request.EnderecoRequest;
import com.api.pessoa.dto.response.EnderecoResponse;
import com.api.pessoa.exception.ErrorResponse;
import com.api.pessoa.service.EnderecoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/pessoas/{pessoaId}/enderecos")
@RequiredArgsConstructor
@Tag(name = "Endereços", description = "Operações de CRUD para gerenciamento de Endereços vinculados a uma Pessoa")
public class EnderecoController {

    private final EnderecoService enderecoService;

    @PostMapping
    @Operation(summary = "Adicionar endereço", description = "Adiciona um novo endereço a uma pessoa. Se for o primeiro endereço ou se `principal=true`, será marcado como principal automaticamente.")
    @ApiResponses({
        @ApiResponse(responseCode = "201", description = "Endereço adicionado com sucesso"),
        @ApiResponse(responseCode = "400", description = "Dados inválidos",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
        @ApiResponse(responseCode = "404", description = "Pessoa não encontrada",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    public ResponseEntity<EnderecoResponse> adicionar(
            @PathVariable Long pessoaId,
            @Valid @RequestBody EnderecoRequest request) {
        EnderecoResponse response = enderecoService.adicionar(pessoaId, request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    @Operation(summary = "Listar endereços", description = "Retorna todos os endereços de uma pessoa")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Lista retornada com sucesso"),
        @ApiResponse(responseCode = "404", description = "Pessoa não encontrada",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    public ResponseEntity<List<EnderecoResponse>> listar(@PathVariable Long pessoaId) {
        return ResponseEntity.ok(enderecoService.listarPorPessoa(pessoaId));
    }

    @PutMapping("/{enderecoId}")
    @Operation(summary = "Atualizar endereço", description = "Atualiza os dados de um endereço de uma pessoa. Ao marcar `principal=true`, os demais endereços são automaticamente desmarcados.")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Endereço atualizado com sucesso"),
        @ApiResponse(responseCode = "400", description = "Dados inválidos",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
        @ApiResponse(responseCode = "404", description = "Pessoa ou Endereço não encontrado",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    public ResponseEntity<EnderecoResponse> atualizar(
            @PathVariable Long pessoaId,
            @PathVariable Long enderecoId,
            @Valid @RequestBody EnderecoRequest request) {
        return ResponseEntity.ok(enderecoService.atualizar(pessoaId, enderecoId, request));
    }

    @DeleteMapping("/{enderecoId}")
    @Operation(summary = "Deletar endereço", description = "Remove um endereço de uma pessoa")
    @ApiResponses({
        @ApiResponse(responseCode = "204", description = "Endereço deletado com sucesso"),
        @ApiResponse(responseCode = "404", description = "Pessoa ou Endereço não encontrado",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    public ResponseEntity<Void> deletar(
            @PathVariable Long pessoaId,
            @PathVariable Long enderecoId) {
        enderecoService.deletar(pessoaId, enderecoId);
        return ResponseEntity.noContent().build();
    }
}
