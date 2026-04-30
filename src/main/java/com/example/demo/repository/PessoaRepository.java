package com.example.demo.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.Pessoa;

@Repository
public interface PessoaRepository extends BaseRepository<Pessoa, Long> {

    @Query("SELECT u FROM Pessoa u WHERE u.email = :email AND u.ativo = TRUE")
    Optional<Pessoa> findByEmail( String email);
}
