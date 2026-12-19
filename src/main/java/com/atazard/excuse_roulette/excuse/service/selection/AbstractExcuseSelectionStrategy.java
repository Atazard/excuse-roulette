package com.atazard.excuse_roulette.excuse.service.selection;

import com.atazard.excuse_roulette.excuse.domain.Excuse;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;

abstract class AbstractExcuseSelectionStrategy implements ExcuseSelectionStrategy {

    @Override
    public final List<Excuse> select(List<Excuse> candidates, int count) {
        if (count < 1) {
            throw new IllegalArgumentException("Count must be greater than zero");
        }

        if (candidates == null || candidates.isEmpty()) {
            return List.of();
        }

        // Remove duplicate candidates while preserving their original order.
        // This allows selection strategies to rely on deterministic input ordering.
        List<Excuse> distinctCandidates = new ArrayList<>(new LinkedHashSet<>(candidates));

        int effectiveCount = Math.min(count, distinctCandidates.size());

        List<Excuse> selected = selectDistinctCandidates(distinctCandidates, effectiveCount);

        if (new HashSet<>(selected).size() != selected.size()) {
            throw new IllegalStateException("Selection strategy produced duplicate excuses");
        }

        return List.copyOf(selected);
    }

    abstract List<Excuse> selectDistinctCandidates(List<Excuse> candidates, int count);
}
