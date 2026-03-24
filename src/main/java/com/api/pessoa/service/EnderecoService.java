package com.api.pessoa.service;

import com.api.pessoa.dto.request.EnderecoRequest;
import com.api.pessoa.dto.response.EnderecoResponse;

import java.util.List;

public interface EnderecoService {

    EnderecoResponse adicionar(Long pessoaId, EnderecoRequest request);

    List<EnderecoResponse> listarPorPessoa(Long pessoaId);

    EnderecoResponse atualizar(Long pessoaId, Long enderecoId, EnderecoRequest request);

    void deletar(Long pessoaId, Long enderecoId);
}
