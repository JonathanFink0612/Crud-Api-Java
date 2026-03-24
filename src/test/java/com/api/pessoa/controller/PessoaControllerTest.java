package com.api.pessoa.controller;

import com.api.pessoa.dto.request.PessoaRequest;
import com.api.pessoa.dto.response.PessoaResponse;
import com.api.pessoa.exception.RecursoNaoEncontradoException;
import com.api.pessoa.exception.RegraNegocioException;
import com.api.pessoa.service.PessoaService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.util.List;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(PessoaController.class)
@DisplayName("PessoaController - Testes de Integração")
class PessoaControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private PessoaService pessoaService;

    private PessoaRequest pessoaRequest;
    private PessoaResponse pessoaResponse;

    @BeforeEach
    void setUp() {
        pessoaRequest = PessoaRequest.builder()
                .nome("João da Silva")
                .cpf("529.982.247-25")
                .email("joao.silva@email.com")
                .dataNascimento(LocalDate.of(1990, 5, 15))
                .build();

        pessoaResponse = PessoaResponse.builder()
                .id(1L)
                .nome("João da Silva")
                .cpf("52998224725")
                .email("joao.silva@email.com")
                .build();
    }

    @Nested
    @DisplayName("POST /pessoas")
    class CriarPessoa {

        @Test
        @DisplayName("Deve retornar 201 ao criar pessoa com dados válidos")
        void deveRetornar201AoCriarPessoa() throws Exception {
            when(pessoaService.criar(any())).thenReturn(pessoaResponse);

            mockMvc.perform(post("/pessoas")
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(objectMapper.writeValueAsString(pessoaRequest)))
                    .andDo(print())
                    .andExpect(status().isCreated())
                    .andExpect(jsonPath("$.id").value(1L))
                    .andExpect(jsonPath("$.nome").value("João da Silva"))
                    .andExpect(jsonPath("$.cpf").value("52998224725"));
        }

        @Test
        @DisplayName("Deve retornar 400 quando nome está em branco")
        void deveRetornar400QuandoNomeEmBranco() throws Exception {
            pessoaRequest.setNome("");

            mockMvc.perform(post("/pessoas")
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(objectMapper.writeValueAsString(pessoaRequest)))
                    .andDo(print())
                    .andExpect(status().isBadRequest())
                    .andExpect(jsonPath("$.errosCampo").isArray());
        }

        @Test
        @DisplayName("Deve retornar 400 quando CPF é inválido")
        void deveRetornar400QuandoCpfInvalido() throws Exception {
            pessoaRequest.setCpf("111.111.111-11");

            mockMvc.perform(post("/pessoas")
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(objectMapper.writeValueAsString(pessoaRequest)))
                    .andDo(print())
                    .andExpect(status().isBadRequest());
        }

        @Test
        @DisplayName("Deve retornar 422 quando CPF já está cadastrado")
        void deveRetornar422QuandoCpfDuplicado() throws Exception {
            when(pessoaService.criar(any())).thenThrow(new RegraNegocioException("CPF já cadastrado"));

            mockMvc.perform(post("/pessoas")
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(objectMapper.writeValueAsString(pessoaRequest)))
                    .andDo(print())
                    .andExpect(status().isUnprocessableEntity())
                    .andExpect(jsonPath("$.mensagem").value("CPF já cadastrado"));
        }
    }

    @Nested
    @DisplayName("GET /pessoas")
    class ListarPessoas {

        @Test
        @DisplayName("Deve retornar 200 com lista de pessoas")
        void deveRetornar200ComListaDePessoas() throws Exception {
            when(pessoaService.listarTodos()).thenReturn(List.of(pessoaResponse));

            mockMvc.perform(get("/pessoas"))
                    .andDo(print())
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$").isArray())
                    .andExpect(jsonPath("$[0].id").value(1L));
        }

        @Test
        @DisplayName("Deve retornar 200 com lista vazia quando não há pessoas")
        void deveRetornar200ComListaVazia() throws Exception {
            when(pessoaService.listarTodos()).thenReturn(List.of());

            mockMvc.perform(get("/pessoas"))
                    .andDo(print())
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$").isEmpty());
        }
    }

    @Nested
    @DisplayName("GET /pessoas/{id}")
    class BuscarPorId {

        @Test
        @DisplayName("Deve retornar 200 quando pessoa existe")
        void deveRetornar200QuandoPessoaExiste() throws Exception {
            when(pessoaService.buscarPorId(1L)).thenReturn(pessoaResponse);

            mockMvc.perform(get("/pessoas/1"))
                    .andDo(print())
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.id").value(1L));
        }

        @Test
        @DisplayName("Deve retornar 404 quando pessoa não existe")
        void deveRetornar404QuandoPessoaNaoExiste() throws Exception {
            when(pessoaService.buscarPorId(99L))
                    .thenThrow(RecursoNaoEncontradoException.pessoaNaoEncontrada(99L));

            mockMvc.perform(get("/pessoas/99"))
                    .andDo(print())
                    .andExpect(status().isNotFound())
                    .andExpect(jsonPath("$.mensagem").exists());
        }
    }

    @Nested
    @DisplayName("DELETE /pessoas/{id}")
    class DeletarPessoa {

        @Test
        @DisplayName("Deve retornar 204 ao deletar pessoa existente")
        void deveRetornar204AoDeletarPessoa() throws Exception {
            doNothing().when(pessoaService).deletar(1L);

            mockMvc.perform(delete("/pessoas/1"))
                    .andDo(print())
                    .andExpect(status().isNoContent());
        }

        @Test
        @DisplayName("Deve retornar 404 ao tentar deletar pessoa inexistente")
        void deveRetornar404AoDeletarPessoaInexistente() throws Exception {
            doThrow(RecursoNaoEncontradoException.pessoaNaoEncontrada(99L))
                    .when(pessoaService).deletar(99L);

            mockMvc.perform(delete("/pessoas/99"))
                    .andDo(print())
                    .andExpect(status().isNotFound());
        }
    }
}
