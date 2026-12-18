package com.atazard.excuse_roulette.excuse.service;

import com.atazard.excuse_roulette.excuse.domain.Excuse;
import com.atazard.excuse_roulette.excuse.domain.ExcuseCriteria;

import java.util.List;

public interface ExcuseService {

    List<Excuse> generate(ExcuseCriteria excuseCriteria, int count);
}
