package com.atazard.excuse_roulette.integration_tests;

import com.atazard.excuse_roulette.excuse.domain.Excuse;
import com.atazard.excuse_roulette.excuse.domain.ExcuseCategory;
import com.atazard.excuse_roulette.excuse.domain.ExcuseSeverity;
import com.atazard.excuse_roulette.excuse.persistence.ExcuseRepository;
import com.atazard.excuse_roulette.excuse.persistence.ExcuseSpecification;
import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.domain.Specification;
import org.testcontainers.junit.jupiter.Testcontainers;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@Testcontainers
public class ExcuseRepositoryIT extends BaseIT {

    @Autowired
    ExcuseRepository excuseRepository;

    @Autowired
    EntityManager entityManager;

    @BeforeEach
    void setUp() {
        excuseRepository.saveAll(List.of(
                Excuse.builder().excuseText("My car broke down.").excuseCategory(ExcuseCategory.WORK).excuseSeverity(ExcuseSeverity.MODERATE).build(),
                Excuse.builder().excuseText("My alarm didn't ring.").excuseCategory(ExcuseCategory.WORK).excuseSeverity(ExcuseSeverity.MINOR).build(),
                Excuse.builder().excuseText("My dog ate my homework.").excuseCategory(ExcuseCategory.SCHOOL).excuseSeverity(ExcuseSeverity.MODERATE).build(),
                Excuse.builder().excuseText("I forgot about the appointment.").excuseCategory(ExcuseCategory.GENERAL).excuseSeverity(ExcuseSeverity.MINOR).build()
        ));

        entityManager.flush();
        entityManager.clear();
    }

    @Test
    void shouldFilterByCategory() {
        Specification<Excuse> specification = ExcuseSpecification.hasCategory(ExcuseCategory.WORK);

        List<Excuse> results = excuseRepository.findAll(specification);

        assertEquals(2, results.size());
        assertTrue(results.stream().allMatch(excuse ->  excuse.getExcuseCategory() == ExcuseCategory.WORK));
    }

    @Test
    void shouldFilterBySeverity() {
        Specification<Excuse> specification = ExcuseSpecification.hasSeverity(ExcuseSeverity.MINOR);

        List<Excuse> results = excuseRepository.findAll(specification);

        assertEquals(2, results.size());
        assertTrue(results.stream().allMatch(excuse -> excuse.getExcuseSeverity() == ExcuseSeverity.MINOR));
    }

    @Test
    void shouldFilterByCategoryAndSeverity() {
        Specification<Excuse> specification = ExcuseSpecification.hasCategory(ExcuseCategory.WORK)
                .and(ExcuseSpecification.hasSeverity(ExcuseSeverity.MINOR));

        List<Excuse> results = excuseRepository.findAll(specification);

        assertEquals(1, results.size());
        assertEquals("My alarm didn't ring.", results.getFirst().getExcuseText());
        assertEquals(ExcuseCategory.WORK, results.getFirst().getExcuseCategory());
        assertEquals(ExcuseSeverity.MINOR, results.getFirst().getExcuseSeverity());
    }
}
