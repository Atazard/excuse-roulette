package com.atazard.excuse_roulette.web;

import com.atazard.excuse_roulette.excuse.domain.ExcuseCategory;
import com.atazard.excuse_roulette.excuse.domain.ExcuseSeverity;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ExcuseGenerationForm {

    ExcuseCategory category;

    ExcuseSeverity severity;

    @NotNull(message = "Number of excuses can't be empty.")
    @Min(value = 1, message = "is not a valid number of excuses. Count must be greater than 0.")
    Integer count = 1;
}
