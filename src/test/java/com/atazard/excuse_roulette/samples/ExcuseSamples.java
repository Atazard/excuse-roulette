package com.atazard.excuse_roulette.samples;

import com.atazard.excuse_roulette.excuse.domain.Excuse;
import com.atazard.excuse_roulette.excuse.domain.ExcuseCategory;
import com.atazard.excuse_roulette.excuse.domain.ExcuseSeverity;

import java.util.List;

public class ExcuseSamples {

    public static List<Excuse> getSampleExcuses() {
        return List.of(
                Excuse.builder().excuseText("My car broke down.").excuseCategory(ExcuseCategory.WORK).excuseSeverity(ExcuseSeverity.MODERATE).build(),
                Excuse.builder().excuseText("My alarm didn't ring.").excuseCategory(ExcuseCategory.WORK).excuseSeverity(ExcuseSeverity.MINOR).build(),
                Excuse.builder().excuseText("My dog ate my homework.").excuseCategory(ExcuseCategory.SCHOOL).excuseSeverity(ExcuseSeverity.MODERATE).build(),
                Excuse.builder().excuseText("I forgot about the appointment.").excuseCategory(ExcuseCategory.GENERAL).excuseSeverity(ExcuseSeverity.MINOR).build()
        );
    }
}
