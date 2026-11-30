package com.acassio.tech.repository;

import com.acassio.tech.model.Pessoa;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.domain.*;
import java.util.*;

public interface PessoaRepository extends JpaRepository<Pessoa, Long> {
    boolean existsByEmailIgnoreCase(String email);
    boolean existsByEmailIgnoreCaseAndIdNot(String email, Long id);
}
