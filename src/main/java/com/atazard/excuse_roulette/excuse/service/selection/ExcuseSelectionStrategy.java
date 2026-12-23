package com.atazard.excuse_roulette.excuse.service.selection;

import com.atazard.excuse_roulette.excuse.domain.Excuse;

import java.util.List;

public interface ExcuseSelectionStrategy {

    List<Excuse> select(List<Excuse> candidates, int count);
}
