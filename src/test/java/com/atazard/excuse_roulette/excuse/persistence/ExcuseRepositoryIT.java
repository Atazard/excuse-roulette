package com.atazard.excuse_roulette.excuse.persistence;

import com.atazard.excuse_roulette.config.BaseIT;
import com.atazard.excuse_roulette.excuse.domain.Excuse;
import com.atazard.excuse_roulette.excuse.domain.ExcuseCategory;
import com.atazard.excuse_roulette.excuse.domain.ExcuseCriteria;
import com.atazard.excuse_roulette.excuse.domain.ExcuseSeverity;
import com.atazard.excuse_roulette.samples.ExcuseSamples;
import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ExcuseRepositoryIT extends BaseIT {

    @Autowired
    ExcuseRepository excuseRepository;

    @Autowired
    EntityManager entityManager;

    @BeforeEach
    void setUp() {
        // If tests start failing without any implementation changes, it might be due to adding new samples
        excuseRepository.saveAll(ExcuseSamples.getSampleExcuses());

        entityManager.flush();
        entityManager.clear();
    }

    @Test
    void shouldFilterByCategory() {
        ExcuseCriteria criteria = new ExcuseCriteria(ExcuseCategory.WORK, null);

        List<Excuse> results = excuseRepository.findAll(ExcuseSpecification.matching(criteria));

        assertEquals(2, results.size());
        assertTrue(results.stream().allMatch(excuse ->  excuse.getExcuseCategory() == ExcuseCategory.WORK));
    }

    @Test
    void shouldFilterBySeverity() {
        ExcuseCriteria criteria = new ExcuseCriteria(null, ExcuseSeverity.MINOR);

        List<Excuse> results = excuseRepository.findAll(ExcuseSpecification.matching(criteria));

        assertEquals(2, results.size());
        assertTrue(results.stream().allMatch(excuse -> excuse.getExcuseSeverity() == ExcuseSeverity.MINOR));
    }

    @Test
    void shouldFilterByCategoryAndSeverity() {
        ExcuseCriteria criteria = new ExcuseCriteria(ExcuseCategory.WORK, ExcuseSeverity.MINOR);

        List<Excuse> results = excuseRepository.findAll(ExcuseSpecification.matching(criteria));

        assertEquals(1, results.size());
        assertEquals("My alarm didn't ring.", results.getFirst().getExcuseText());
        assertEquals(ExcuseCategory.WORK, results.getFirst().getExcuseCategory());
        assertEquals(ExcuseSeverity.MINOR, results.getFirst().getExcuseSeverity());
    }

    @Test
    void shouldReturnAllExcusesWhenNoCriteriaAreSpecified() {
        ExcuseCriteria criteria = new ExcuseCriteria(null, null);

        List<Excuse> results = excuseRepository.findAll(ExcuseSpecification.matching(criteria));

        assertEquals(ExcuseSamples.getSampleExcuses().size(), results.size());
    }

    @Test
    void shouldReturnEmptyListWhenNoExcusesMatch() {
        ExcuseCriteria criteria = new ExcuseCriteria(ExcuseCategory.FAMILY, ExcuseSeverity.MAJOR);

        List<Excuse> results = excuseRepository.findAll(ExcuseSpecification.matching(criteria));

        assertTrue(results.isEmpty());
    }
}
