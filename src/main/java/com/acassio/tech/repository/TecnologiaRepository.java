package com.acassio.tech.repository;

import com.acassio.tech.model.Tecnologia;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.domain.*;
import java.util.*;

public interface TecnologiaRepository extends JpaRepository<Tecnologia, Long> {
    Optional<Tecnologia> findByNome(String nome);
}
