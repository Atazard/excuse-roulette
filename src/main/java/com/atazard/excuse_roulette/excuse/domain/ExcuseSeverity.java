package com.atazard.excuse_roulette.excuse.domain;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum ExcuseSeverity {
    MINOR("Minor"),
    MODERATE("Moderate"),
    MAJOR("Major"),;

    private final String label;
}
