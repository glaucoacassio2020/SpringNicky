package com.acassio.tech.repository;

import com.acassio.tech.model.Empresa;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.domain.*;
import java.util.*;

public interface EmpresaRepository extends JpaRepository<Empresa, Long> {
    Optional<Empresa> findBySlug(String slug);
    List<Empresa> findByNomeContainingIgnoreCaseOrderById(String nome);
}
