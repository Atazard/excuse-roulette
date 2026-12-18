package com.atazard.excuse_roulette.excuse.domain;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum ExcuseCategory {
    WORK("Work"),
    SCHOOL("School"),
    SOCIAL("Social"),
    FAMILY("Family"),
    GENERAL("General"),;

    final String label;
}
