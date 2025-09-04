package com.mnbeleza.Repository;

import com.mnbeleza.Model.Profissional;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ProfissionalRepository extends JpaRepository<Profissional,Long> {
    Optional<Profissional> findByNomeIgnoreCase( String nome);

    Optional<Profissional> findById(Long id);
}
