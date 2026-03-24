package com.api.pessoa.service;

import com.api.pessoa.dto.request.PessoaRequest;
import com.api.pessoa.dto.response.PessoaResponse;

import java.util.List;

public interface PessoaService {

    PessoaResponse criar(PessoaRequest request);

    List<PessoaResponse> listarTodos();

    PessoaResponse buscarPorId(Long id);

    PessoaResponse atualizar(Long id, PessoaRequest request);

    void deletar(Long id);
}
