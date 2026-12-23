package com.atazard.excuse_roulette.excuse.service;

import com.atazard.excuse_roulette.excuse.domain.Excuse;
import com.atazard.excuse_roulette.excuse.domain.ExcuseCriteria;
import com.atazard.excuse_roulette.excuse.persistence.ExcuseRepository;
import com.atazard.excuse_roulette.excuse.persistence.ExcuseSpecification;
import com.atazard.excuse_roulette.excuse.service.selection.ExcuseSelectionStrategy;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ExcuseServiceImpl implements ExcuseService {

    final ExcuseRepository excuseRepository;
    final ExcuseSelectionStrategy excuseSelectionStrategy;

    @Override
    public List<Excuse> generate(ExcuseCriteria excuseCriteria, int count) {
        if (count < 1) {
            throw new IllegalArgumentException("Count must be greater than zero");
        }

        List<Excuse> excuses = excuseRepository.findAll(ExcuseSpecification.matching(excuseCriteria));

        return excuseSelectionStrategy.select(excuses, count);
    }
}
