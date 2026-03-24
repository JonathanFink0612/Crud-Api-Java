package com.api.pessoa.repository;

import com.api.pessoa.entity.Endereco;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EnderecoRepository extends JpaRepository<Endereco, Long> {

    List<Endereco> findByPessoaId(Long pessoaId);

    Optional<Endereco> findByIdAndPessoaId(Long id, Long pessoaId);

    boolean existsByPessoaIdAndPrincipalTrue(Long pessoaId);

    @Modifying
    @Query("UPDATE Endereco e SET e.principal = false WHERE e.pessoa.id = :pessoaId AND e.id <> :enderecoId")
    void desmarcarEnderecosPrincipais(@Param("pessoaId") Long pessoaId, @Param("enderecoId") Long enderecoId);
}
