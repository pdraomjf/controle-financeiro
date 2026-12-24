package com.augustodev.api_controle_financeiro.repository;

import com.augustodev.api_controle_financeiro.models.Conta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.math.BigDecimal;
import java.util.Optional;
import java.util.UUID;

public interface ContaRepository extends JpaRepository<Conta, UUID> {

    @Query("SELECT COALESCE(SUM(c.saldo), 0) FROM Conta c WHERE c.usuario.id = :usuarioId")
    BigDecimal findTotalSaldoByUsuarioId(UUID usuarioId);

    Optional<Conta> findByIdAndUsuarioId(UUID id, UUID usuarioId);

}
