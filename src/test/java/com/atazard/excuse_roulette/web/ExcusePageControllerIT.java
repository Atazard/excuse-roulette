package com.atazard.excuse_roulette.web;

import com.atazard.excuse_roulette.config.BaseIT;
import com.atazard.excuse_roulette.excuse.domain.Excuse;
import com.atazard.excuse_roulette.excuse.domain.ExcuseCategory;
import com.atazard.excuse_roulette.excuse.domain.ExcuseSeverity;
import com.atazard.excuse_roulette.excuse.persistence.ExcuseRepository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.hamcrest.Matchers.*;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@AutoConfigureMockMvc
class ExcusePageControllerIT extends BaseIT {

    @Autowired
    MockMvc mockMvc;

    @Autowired
    ExcuseRepository excuseRepository;

    @Test
    void shouldDisplayGeneratorPage() throws Exception {

        mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(view().name("index"))
                .andExpect(model().attributeExists("categories", "severities"))
                .andExpect(content().string(containsString("Generate Excuse")));
    }

    @Test
    void shouldGenerateOneExcuseByDefault() throws Exception {

        excuseRepository.saveAndFlush(createExcuse("My alarm didn't ring.",ExcuseCategory.WORK,ExcuseSeverity.MINOR));

        mockMvc.perform(get("/generate"))
                .andExpect(status().isOk())
                .andExpect(view().name("index"))
                .andExpect(model().attribute("form",hasProperty("count",equalTo(1))))
                .andExpect(model().attribute("noResults", false))
                .andExpect(model().attribute("excuses", hasSize(1)));
    }

    @Test
    void shouldGenerateExcuseMatchingCriteria() throws Exception {

        excuseRepository.saveAllAndFlush(List.of(
                createExcuse("My car broke down.",ExcuseCategory.WORK,ExcuseSeverity.MODERATE),
                createExcuse("My dog ate my homework.",ExcuseCategory.SCHOOL,ExcuseSeverity.MODERATE)
        ));

        mockMvc.perform(get("/generate")
                        .param("category", ExcuseCategory.WORK.name())
                        .param("severity", ExcuseSeverity.MODERATE.name()))
                .andExpect(status().isOk())
                .andExpect(model().attribute("form", hasProperty("category", equalTo(ExcuseCategory.WORK))))
                .andExpect(model().attribute("form", hasProperty("severity", equalTo(ExcuseSeverity.MODERATE))))
                .andExpect(content().string(containsString("My car broke down.")
                )).andExpect(content().string(org.hamcrest.Matchers.not(
                        containsString("My dog ate my homework."))));
    }

    @Test
    void shouldGenerateMultipleDistinctExcuses() throws Exception {

        excuseRepository.saveAllAndFlush(List.of(
                createExcuse("Excuse A", ExcuseCategory.WORK, ExcuseSeverity.MINOR),
                createExcuse("Excuse B", ExcuseCategory.WORK, ExcuseSeverity.MINOR),
                createExcuse("Excuse C", ExcuseCategory.WORK, ExcuseSeverity.MINOR)
        ));

        mockMvc.perform(get("/generate")
                        .param("category", ExcuseCategory.WORK.name())
                        .param("severity", ExcuseSeverity.MINOR.name())
                        .param("count", "3"))
                .andExpect(status().isOk())
                .andExpect(model().attribute("form",hasProperty("count",equalTo(3))))
                .andExpect(content().string(
                        org.hamcrest.Matchers.allOf(
                                containsString("Excuse A"),
                                containsString("Excuse B"),
                                containsString("Excuse C")
                        )
                ));
    }

    @Test
    void shouldDisplayFallbackWhenNoExcusesMatch() throws Exception {

        assertEquals(0, excuseRepository.count());

        mockMvc.perform(get("/generate")
                        .param("category", ExcuseCategory.WORK.name())
                        .param("severity", ExcuseSeverity.MAJOR.name()))
                .andExpect(status().isOk())
                .andExpect(model().attribute("noResults",true))
                .andExpect(content().string(containsString("The excuse generator wasn't working.")));
    }

    @Test
    void shouldRejectCountLessThanZero() throws Exception {

        mockMvc.perform(get("/generate")
                        .param("count", "-1"))
                .andExpect(status().isBadRequest())
                .andExpect(view().name("index"))
                .andExpect(model().attributeHasFieldErrors("form","count"))
                .andExpect(content().string(containsString("Count must be greater than 0.")));
    }

    @Test
    void shouldRejectInvalidCategory() throws Exception {

        mockMvc.perform(get("/generate")
                        .param("category", "INVALID"))
                .andExpect(status().isBadRequest())
                .andExpect(view().name("index"))
                .andExpect(model().attributeHasFieldErrors("form","category"))
                .andExpect(content().string(containsString("&quot;INVALID&quot; is not a valid category.")));
    }

    @Test
    void shouldRejectInvalidSeverity() throws Exception {

        mockMvc.perform(get("/generate")
                        .param("severity", "INVALID"))
                .andExpect(status().isBadRequest())
                .andExpect(view().name("index"))
                .andExpect(model().attributeHasFieldErrors("form","severity"))
                .andExpect(content().string(containsString("&quot;INVALID&quot; is not a valid severity.")));
    }

    @Test
    void shouldRejectNonNumericCount() throws Exception {

        mockMvc.perform(get("/generate")
                        .param("count", "abc"))
                .andExpect(status().isBadRequest())
                .andExpect(view().name("index"))
                .andExpect(model().attributeHasFieldErrors("form","count"))
                .andExpect(content().string(containsString("&quot;abc&quot; is not a valid whole number.")));
    }

    @Test
    void shouldDisplayErrorsForMultipleInvalidFields() throws Exception {

        mockMvc.perform(get("/generate")
                        .param("category", "abc")
                        .param("severity", "xyz"))
                .andExpect(status().isBadRequest())
                .andExpect(view().name("index"))
                .andExpect(model().attributeHasFieldErrors("form", "category", "severity"))
                .andExpect(content().string(containsString("&quot;abc&quot; is not a valid category.")))
                .andExpect(content().string(containsString("&quot;xyz&quot; is not a valid severity.")));
    }

    private Excuse createExcuse(String text, ExcuseCategory category, ExcuseSeverity severity) {
        return Excuse.builder()
                .excuseText(text)
                .excuseCategory(category)
                .excuseSeverity(severity)
                .build();
    }
}