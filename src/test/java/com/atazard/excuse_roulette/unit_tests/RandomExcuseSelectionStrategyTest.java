package com.atazard.excuse_roulette.unit_tests;

import com.atazard.excuse_roulette.excuse.domain.Excuse;
import com.atazard.excuse_roulette.excuse.service.selection.ExcuseSelectionStrategy;
import com.atazard.excuse_roulette.excuse.service.selection.RandomExcuseSelectionStrategy;
import com.atazard.excuse_roulette.samples.ExcuseSamples;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class RandomExcuseSelectionStrategyTest {

    final ExcuseSelectionStrategy strategy = new RandomExcuseSelectionStrategy();
    final List<Excuse> candidates = ExcuseSamples.getSampleExcuses();

    @Test
    void testSelect_shouldReturnRequestedNumberOfExcuses() {
        List<Excuse> result = strategy.select(candidates, 2);

        assertEquals(2, result.size());
        assertTrue(candidates.containsAll(result));
    }

    @Test
    void testSelect_shouldReturnAllAvailableExcusesWhenCountExceedsCandidates() {
        List<Excuse> result = strategy.select(candidates, 10);

        assertEquals(candidates.size(), result.size());
        assertTrue(candidates.containsAll(result));
    }

    @Test
    void testSelect_shouldNotModifyOriginalCandidates() {
        List<Excuse> originalCandidates = new ArrayList<>(candidates);
        strategy.select(originalCandidates, 2);

        assertEquals(originalCandidates, candidates);
    }

    @Test
    void testSelect_shouldReturnEmptyListWhenNoCandidatesExist() {
        List<Excuse> result = strategy.select(new ArrayList<>(), 2);

        assertTrue(result.isEmpty());
    }

    @Test
    void testSelect_shouldNotReturnDuplicatedExcuses() {
        List<Excuse> result = strategy.select(candidates, 5);

        assertEquals(result.size(), new HashSet<>(result).size());
    }
}
