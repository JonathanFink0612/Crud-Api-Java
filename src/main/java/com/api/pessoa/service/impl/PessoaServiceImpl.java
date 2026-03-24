package com.api.pessoa.service.impl;

import com.api.pessoa.dto.request.PessoaRequest;
import com.api.pessoa.dto.response.PessoaResponse;
import com.api.pessoa.entity.Pessoa;
import com.api.pessoa.exception.RecursoNaoEncontradoException;
import com.api.pessoa.exception.RegraNegocioException;
import com.api.pessoa.mapper.PessoaMapper;
import com.api.pessoa.repository.PessoaRepository;
import com.api.pessoa.service.PessoaService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class PessoaServiceImpl implements PessoaService {

    private final PessoaRepository pessoaRepository;
    private final PessoaMapper pessoaMapper;

    @Override
    @Transactional
    public PessoaResponse criar(PessoaRequest request) {
        log.info("Criando pessoa com CPF: {}", request.getCpf());

        String cpfLimpo = limparCpf(request.getCpf());

        if (pessoaRepository.existsByCpf(cpfLimpo)) {
            throw new RegraNegocioException("Já existe uma pessoa cadastrada com o CPF: " + request.getCpf());
        }

        Pessoa pessoa = pessoaMapper.toEntity(request);
        pessoa.setCpf(cpfLimpo);

        Pessoa salva = pessoaRepository.save(pessoa);
        log.info("Pessoa criada com sucesso. ID: {}", salva.getId());
        return pessoaMapper.toResponse(salva);
    }

    @Override
    @Transactional(readOnly = true)
    public List<PessoaResponse> listarTodos() {
        log.info("Listando todas as pessoas");
        return pessoaRepository.findAll()
                .stream()
                .map(pessoaMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public PessoaResponse buscarPorId(Long id) {
        log.info("Buscando pessoa com ID: {}", id);
        Pessoa pessoa = pessoaRepository.findById(id)
                .orElseThrow(() -> RecursoNaoEncontradoException.pessoaNaoEncontrada(id));
        return pessoaMapper.toResponse(pessoa);
    }

    @Override
    @Transactional
    public PessoaResponse atualizar(Long id, PessoaRequest request) {
        log.info("Atualizando pessoa com ID: {}", id);

        Pessoa pessoa = pessoaRepository.findById(id)
                .orElseThrow(() -> RecursoNaoEncontradoException.pessoaNaoEncontrada(id));

        String cpfLimpo = limparCpf(request.getCpf());

        if (pessoaRepository.existsByCpfAndIdNot(cpfLimpo, id)) {
            throw new RegraNegocioException("Já existe outra pessoa cadastrada com o CPF: " + request.getCpf());
        }

        pessoaMapper.updateEntityFromRequest(request, pessoa);
        pessoa.setCpf(cpfLimpo);

        Pessoa atualizada = pessoaRepository.save(pessoa);
        log.info("Pessoa atualizada com sucesso. ID: {}", atualizada.getId());
        return pessoaMapper.toResponse(atualizada);
    }

    @Override
    @Transactional
    public void deletar(Long id) {
        log.info("Deletando pessoa com ID: {}", id);
        Pessoa pessoa = pessoaRepository.findById(id)
                .orElseThrow(() -> RecursoNaoEncontradoException.pessoaNaoEncontrada(id));
        pessoaRepository.delete(pessoa);
        log.info("Pessoa deletada com sucesso. ID: {}", id);
    }

    private String limparCpf(String cpf) {
        return cpf.replaceAll("[^\\d]", "");
    }
}
