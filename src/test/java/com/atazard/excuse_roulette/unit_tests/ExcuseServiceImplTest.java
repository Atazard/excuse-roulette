package com.atazard.excuse_roulette.unit_tests;

import com.atazard.excuse_roulette.excuse.domain.Excuse;
import com.atazard.excuse_roulette.excuse.domain.ExcuseCategory;
import com.atazard.excuse_roulette.excuse.domain.ExcuseCriteria;
import com.atazard.excuse_roulette.excuse.domain.ExcuseSeverity;
import com.atazard.excuse_roulette.excuse.persistence.ExcuseRepository;
import com.atazard.excuse_roulette.excuse.service.ExcuseServiceImpl;
import com.atazard.excuse_roulette.excuse.service.selection.ExcuseSelectionStrategy;
import com.atazard.excuse_roulette.samples.ExcuseSamples;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentMatchers;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.jpa.domain.Specification;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class ExcuseServiceImplTest {

    @Mock
    ExcuseRepository excuseRepository;

    @Mock
    ExcuseSelectionStrategy excuseSelectionStrategy;

    @InjectMocks
    ExcuseServiceImpl service;

    List<Excuse> sampleExcuses = ExcuseSamples.getSampleExcuses();

    @Test()
    void testGenerate_shouldThrowIllegalArgumentExceptionWhenCountIsLessThanZero() {
        ExcuseCriteria criteria = new ExcuseCriteria(ExcuseCategory.GENERAL, ExcuseSeverity.MINOR);

        assertThrows(IllegalArgumentException.class, () -> service.generate(criteria, -1));
        verifyNoInteractions(excuseSelectionStrategy);
    }

    @Test
    void testGenerate_shouldReturnEmptyListWhenNoExcusesMatch() {
        when(excuseRepository.findAll(ArgumentMatchers.<Specification<Excuse>>any())).thenReturn(List.of());

        List<Excuse> result = service.generate(new ExcuseCriteria(ExcuseCategory.GENERAL, ExcuseSeverity.MINOR), 1);

        assertTrue(result.isEmpty());
    }
}
