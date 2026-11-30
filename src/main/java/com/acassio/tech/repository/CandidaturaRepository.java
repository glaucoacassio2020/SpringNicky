package com.acassio.tech.repository;

import com.acassio.tech.model.Candidatura;
import org.springframework.data.jpa.repository.*;
import java.util.List;
import java.util.Optional;

public interface CandidaturaRepository extends JpaRepository<Candidatura, Long> {
    List<Candidatura> findByPessoa_IdOrderById(Long pessoaId);
    Optional<Candidatura> findByIdAndPessoa_Id(Long id, Long pessoaId);
    boolean existsByPessoa_IdAndVaga_Id(Long pessoaId, Long vagaId);

    @Modifying
    @Query("delete from Candidatura c where c.pessoa.id = :pessoaId")
    void deleteDaPessoa(Long pessoaId);
}
