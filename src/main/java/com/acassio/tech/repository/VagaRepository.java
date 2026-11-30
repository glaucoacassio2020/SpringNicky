package com.acassio.tech.repository;

import com.acassio.tech.model.Vaga;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.domain.*;
import java.util.*;

public interface VagaRepository extends JpaRepository<Vaga, Long> {
    boolean existsByEmpresa_Slug(String slug);
    long countByAceitaInicianteTrue();

    @Query("select v.area, count(v) from Vaga v group by v.area order by v.area")
    List<Object[]> contarPorArea();

    @Query("select v.senioridade, count(v) from Vaga v group by v.senioridade order by v.senioridade")
    List<Object[]> contarPorSenioridade();

    @EntityGraph(attributePaths = {"empresa","tecnologias"})
    @Query("""
            select v from Vaga v where
            (:area is null or lower(v.area) = lower(cast(:area as String))) and
            (:senioridade is null or lower(v.senioridade) = lower(cast(:senioridade as String))) and
            (:iniciante is null or v.aceitaIniciante = :iniciante) and
            (:empresa is null or v.empresa.slug = :empresa) and
            (:tecnologia is null or exists (
                select t.id from v.tecnologias t where t.nome = :tecnologia
            ))
            order by v.id
            """)
    List<Vaga> buscar(String area, String senioridade, Boolean iniciante, String empresa, String tecnologia);

    @Query("""
            select count(v.id) from Empresa e left join Vaga v on v.empresa = e
            where e.slug = :slug group by e.id
            """)
    Optional<Long> contarDaEmpresa(String slug);

    @Query("""
            select v from Vaga v join fetch v.empresa left join fetch v.tecnologias
            where v.id in (select item.id from Vaga item where item.empresa.slug = :slug
                           order by item.id offset :inicio rows fetch first :tamanho rows only)
            order by v.id
            """)
    List<Vaga> paginaDaEmpresa(String slug, long inicio, int tamanho);

    @EntityGraph(attributePaths = {"empresa"})
    Page<Vaga> findAll(Pageable pagina);
}
