package com.api.pessoa.exception;

public class RecursoNaoEncontradoException extends RuntimeException {

    public RecursoNaoEncontradoException(String mensagem) {
        super(mensagem);
    }

    public static RecursoNaoEncontradoException pessoaNaoEncontrada(Long id) {
        return new RecursoNaoEncontradoException("Pessoa não encontrada com o ID: " + id);
    }

    public static RecursoNaoEncontradoException enderecoNaoEncontrado(Long enderecoId, Long pessoaId) {
        return new RecursoNaoEncontradoException(
            "Endereço não encontrado com o ID: " + enderecoId + " para a Pessoa com ID: " + pessoaId
        );
    }
}
