package com.api.pessoa.service;

import com.api.pessoa.dto.request.PessoaRequest;
import com.api.pessoa.dto.response.PessoaResponse;
import com.api.pessoa.entity.Pessoa;
import com.api.pessoa.exception.RecursoNaoEncontradoException;
import com.api.pessoa.exception.RegraNegocioException;
import com.api.pessoa.mapper.PessoaMapper;
import com.api.pessoa.repository.PessoaRepository;
import com.api.pessoa.service.impl.PessoaServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("PessoaService - Testes Unitários")
class PessoaServiceTest {

    @Mock
    private PessoaRepository pessoaRepository;

    @Mock
    private PessoaMapper pessoaMapper;

    @InjectMocks
    private PessoaServiceImpl pessoaService;

    private PessoaRequest pessoaRequest;
    private Pessoa pessoa;
    private PessoaResponse pessoaResponse;

    @BeforeEach
    void setUp() {
        pessoaRequest = PessoaRequest.builder()
                .nome("João da Silva")
                .cpf("529.982.247-25")
                .email("joao.silva@email.com")
                .dataNascimento(LocalDate.of(1990, 5, 15))
                .build();

        pessoa = Pessoa.builder()
                .id(1L)
                .nome("João da Silva")
                .cpf("52998224725")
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
    @DisplayName("Criar Pessoa")
    class CriarPessoa {

        @Test
        @DisplayName("Deve criar pessoa com sucesso quando dados são válidos")
        void deveCriarPessoaComSucesso() {
            when(pessoaRepository.existsByCpf(anyString())).thenReturn(false);
            when(pessoaMapper.toEntity(pessoaRequest)).thenReturn(pessoa);
            when(pessoaRepository.save(pessoa)).thenReturn(pessoa);
            when(pessoaMapper.toResponse(pessoa)).thenReturn(pessoaResponse);

            PessoaResponse resultado = pessoaService.criar(pessoaRequest);

            assertThat(resultado).isNotNull();
            assertThat(resultado.getId()).isEqualTo(1L);
            assertThat(resultado.getNome()).isEqualTo("João da Silva");

            verify(pessoaRepository, times(1)).existsByCpf("52998224725");
            verify(pessoaRepository, times(1)).save(pessoa);
        }

        @Test
        @DisplayName("Deve lançar RegraNegocioException quando CPF já está cadastrado")
        void deveLancarExcecaoQuandoCpfDuplicado() {
            when(pessoaRepository.existsByCpf(anyString())).thenReturn(true);

            assertThatThrownBy(() -> pessoaService.criar(pessoaRequest))
                    .isInstanceOf(RegraNegocioException.class)
                    .hasMessageContaining("CPF");

            verify(pessoaRepository, never()).save(any());
        }

        @Test
        @DisplayName("Deve limpar a formatação do CPF antes de salvar")
        void deveLimparCpfAntesDesSalvar() {
            pessoaRequest.setCpf("529.982.247-25");

            when(pessoaRepository.existsByCpf("52998224725")).thenReturn(false);
            when(pessoaMapper.toEntity(pessoaRequest)).thenReturn(pessoa);
            when(pessoaRepository.save(pessoa)).thenReturn(pessoa);
            when(pessoaMapper.toResponse(pessoa)).thenReturn(pessoaResponse);

            pessoaService.criar(pessoaRequest);

            verify(pessoaRepository).existsByCpf("52998224725");
            assertThat(pessoa.getCpf()).isEqualTo("52998224725");
        }
    }

    @Nested
    @DisplayName("Buscar Pessoa")
    class BuscarPessoa {

        @Test
        @DisplayName("Deve retornar pessoa quando ID existe")
        void deveRetornarPessoaQuandoIdExiste() {
            when(pessoaRepository.findById(1L)).thenReturn(Optional.of(pessoa));
            when(pessoaMapper.toResponse(pessoa)).thenReturn(pessoaResponse);

            PessoaResponse resultado = pessoaService.buscarPorId(1L);

            assertThat(resultado).isNotNull();
            assertThat(resultado.getId()).isEqualTo(1L);
        }

        @Test
        @DisplayName("Deve lançar RecursoNaoEncontradoException quando ID não existe")
        void deveLancarExcecaoQuandoIdNaoExiste() {
            when(pessoaRepository.findById(99L)).thenReturn(Optional.empty());

            assertThatThrownBy(() -> pessoaService.buscarPorId(99L))
                    .isInstanceOf(RecursoNaoEncontradoException.class)
                    .hasMessageContaining("99");
        }

        @Test
        @DisplayName("Deve retornar lista vazia quando não há pessoas cadastradas")
        void deveRetornarListaVaziaQuandoNaoHaPessoas() {
            when(pessoaRepository.findAll()).thenReturn(List.of());

            List<PessoaResponse> resultado = pessoaService.listarTodos();

            assertThat(resultado).isEmpty();
        }
    }

    @Nested
    @DisplayName("Atualizar Pessoa")
    class AtualizarPessoa {

        @Test
        @DisplayName("Deve atualizar pessoa com sucesso")
        void deveAtualizarPessoaComSucesso() {
            when(pessoaRepository.findById(1L)).thenReturn(Optional.of(pessoa));
            when(pessoaRepository.existsByCpfAndIdNot(anyString(), eq(1L))).thenReturn(false);
            when(pessoaRepository.save(pessoa)).thenReturn(pessoa);
            when(pessoaMapper.toResponse(pessoa)).thenReturn(pessoaResponse);

            PessoaResponse resultado = pessoaService.atualizar(1L, pessoaRequest);

            assertThat(resultado).isNotNull();
            verify(pessoaRepository).save(pessoa);
        }

        @Test
        @DisplayName("Deve lançar exceção ao atualizar com CPF de outra pessoa")
        void deveLancarExcecaoAoAtualizarComCpfDuplicado() {
            when(pessoaRepository.findById(1L)).thenReturn(Optional.of(pessoa));
            when(pessoaRepository.existsByCpfAndIdNot(anyString(), eq(1L))).thenReturn(true);

            assertThatThrownBy(() -> pessoaService.atualizar(1L, pessoaRequest))
                    .isInstanceOf(RegraNegocioException.class);

            verify(pessoaRepository, never()).save(any());
        }
    }

    @Nested
    @DisplayName("Deletar Pessoa")
    class DeletarPessoa {

        @Test
        @DisplayName("Deve deletar pessoa com sucesso")
        void deveDeletarPessoaComSucesso() {
            when(pessoaRepository.findById(1L)).thenReturn(Optional.of(pessoa));

            pessoaService.deletar(1L);

            verify(pessoaRepository, times(1)).delete(pessoa);
        }

        @Test
        @DisplayName("Deve lançar exceção ao deletar pessoa inexistente")
        void deveLancarExcecaoAoDeletarPessoaInexistente() {
            when(pessoaRepository.findById(99L)).thenReturn(Optional.empty());

            assertThatThrownBy(() -> pessoaService.deletar(99L))
                    .isInstanceOf(RecursoNaoEncontradoException.class);

            verify(pessoaRepository, never()).delete(any());
        }
    }
}
