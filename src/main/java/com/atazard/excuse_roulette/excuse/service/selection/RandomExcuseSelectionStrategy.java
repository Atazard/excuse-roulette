package com.atazard.excuse_roulette.excuse.service.selection;

import com.atazard.excuse_roulette.excuse.domain.Excuse;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.List;

@Component
public class RandomExcuseSelectionStrategy extends AbstractExcuseSelectionStrategy {

    @Override
    List<Excuse> selectDistinctCandidates(List<Excuse> candidates, int count) {
        Collections.shuffle(candidates);

        return candidates.stream().limit(count).toList();
    }
}
