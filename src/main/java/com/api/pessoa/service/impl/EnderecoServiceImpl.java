package com.api.pessoa.service.impl;

import com.api.pessoa.dto.request.EnderecoRequest;
import com.api.pessoa.dto.response.EnderecoResponse;
import com.api.pessoa.entity.Endereco;
import com.api.pessoa.entity.Pessoa;
import com.api.pessoa.exception.RecursoNaoEncontradoException;
import com.api.pessoa.mapper.EnderecoMapper;
import com.api.pessoa.repository.EnderecoRepository;
import com.api.pessoa.repository.PessoaRepository;
import com.api.pessoa.service.EnderecoService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class EnderecoServiceImpl implements EnderecoService {

    private final EnderecoRepository enderecoRepository;
    private final PessoaRepository pessoaRepository;
    private final EnderecoMapper enderecoMapper;

    @Override
    @Transactional
    public EnderecoResponse adicionar(Long pessoaId, EnderecoRequest request) {
        log.info("Adicionando endereço para pessoa ID: {}", pessoaId);

        Pessoa pessoa = pessoaRepository.findById(pessoaId)
                .orElseThrow(() -> RecursoNaoEncontradoException.pessoaNaoEncontrada(pessoaId));

        Endereco endereco = enderecoMapper.toEntity(request);
        endereco.setPessoa(pessoa);

        if (Boolean.TRUE.equals(request.getPrincipal())) {
            enderecoRepository.desmarcarEnderecosPrincipais(pessoaId, -1L);
            endereco.setPrincipal(true);
        } else if (!enderecoRepository.existsByPessoaIdAndPrincipalTrue(pessoaId)) {
            // Primeiro endereço cadastrado vira principal automaticamente
            endereco.setPrincipal(true);
        }

        Endereco salvo = enderecoRepository.save(endereco);
        log.info("Endereço adicionado com sucesso. ID: {}", salvo.getId());
        return enderecoMapper.toResponse(salvo);
    }

    @Override
    @Transactional(readOnly = true)
    public List<EnderecoResponse> listarPorPessoa(Long pessoaId) {
        if (!pessoaRepository.existsById(pessoaId)) {
            throw RecursoNaoEncontradoException.pessoaNaoEncontrada(pessoaId);
        }
        return enderecoRepository.findByPessoaId(pessoaId)
                .stream()
                .map(enderecoMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional
    public EnderecoResponse atualizar(Long pessoaId, Long enderecoId, EnderecoRequest request) {
        log.info("Atualizando endereço ID: {} da pessoa ID: {}", enderecoId, pessoaId);

        if (!pessoaRepository.existsById(pessoaId)) {
            throw RecursoNaoEncontradoException.pessoaNaoEncontrada(pessoaId);
        }

        Endereco endereco = enderecoRepository.findByIdAndPessoaId(enderecoId, pessoaId)
                .orElseThrow(() -> RecursoNaoEncontradoException.enderecoNaoEncontrado(enderecoId, pessoaId));

        enderecoMapper.updateEntityFromRequest(request, endereco);

        if (Boolean.TRUE.equals(request.getPrincipal())) {
            enderecoRepository.desmarcarEnderecosPrincipais(pessoaId, enderecoId);
            endereco.setPrincipal(true);
        }

        Endereco atualizado = enderecoRepository.save(endereco);
        log.info("Endereço atualizado com sucesso. ID: {}", atualizado.getId());
        return enderecoMapper.toResponse(atualizado);
    }

    @Override
    @Transactional
    public void deletar(Long pessoaId, Long enderecoId) {
        log.info("Deletando endereço ID: {} da pessoa ID: {}", enderecoId, pessoaId);

        if (!pessoaRepository.existsById(pessoaId)) {
            throw RecursoNaoEncontradoException.pessoaNaoEncontrada(pessoaId);
        }

        Endereco endereco = enderecoRepository.findByIdAndPessoaId(enderecoId, pessoaId)
                .orElseThrow(() -> RecursoNaoEncontradoException.enderecoNaoEncontrado(enderecoId, pessoaId));

        enderecoRepository.delete(endereco);
        log.info("Endereço deletado com sucesso. ID: {}", enderecoId);
    }
}
