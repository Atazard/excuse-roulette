package com.atazard.excuse_roulette.excuse.persistence;

import com.atazard.excuse_roulette.excuse.domain.Excuse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface ExcuseRepository
        extends JpaRepository<Excuse, Long>, JpaSpecificationExecutor<Excuse> {
}
