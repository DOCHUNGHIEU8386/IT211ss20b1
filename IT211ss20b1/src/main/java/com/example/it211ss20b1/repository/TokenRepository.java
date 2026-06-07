package com.example.it211ss20b1.repository;

import com.example.it211ss20b1.entity.Token;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface TokenRepository
        extends JpaRepository<Token,Long> {

    Optional<Token> findByTokenValue(String token);

    List<Token> findByEmployeeIdAndRevokedFalseAndExpiredFalse(Long id);
}