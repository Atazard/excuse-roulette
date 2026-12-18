package com.atazard.excuse_roulette.excuse;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface ExcuseRepository
        extends JpaRepository<Excuse, Long>, JpaSpecificationExecutor<Excuse> {
}
