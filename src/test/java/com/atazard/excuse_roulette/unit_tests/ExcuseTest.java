package com.atazard.excuse_roulette.unit_tests;

import com.atazard.excuse_roulette.excuse.domain.Excuse;
import com.atazard.excuse_roulette.excuse.domain.ExcuseCategory;
import com.atazard.excuse_roulette.excuse.domain.ExcuseSeverity;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

public class ExcuseTest {

    static ValidatorFactory validatorFactory;
    static Validator validator;

    @BeforeAll
    static void init() {
        validatorFactory = Validation.buildDefaultValidatorFactory();
        validator = validatorFactory.getValidator();
    }

    @AfterAll
    static void cleanUp() {
        validatorFactory.close();
    }

    @Test
    void testExcuse_shouldCreateValidExcuse() {
        Excuse excuse = Excuse.builder()
                .excuseText("This is a valid excuse")
                .excuseCategory(ExcuseCategory.GENERAL)
                .excuseSeverity(ExcuseSeverity.MINOR)
                .build();

        assertNull(excuse.getId());
        assertEquals("This is a valid excuse", excuse.getExcuseText());
        assertEquals(ExcuseCategory.GENERAL, excuse.getExcuseCategory());
        assertEquals(ExcuseSeverity.MINOR, excuse.getExcuseSeverity());
    }

    @Test
    void testExcuse_shouldErrorIfMissingExcuseCategory() {
        Excuse excuse = Excuse.builder()
                .excuseText("test")
                .excuseSeverity(ExcuseSeverity.MINOR)
                .build();

        Set<ConstraintViolation<Excuse>> violations = validator.validate(excuse);

        assertEquals(1, violations.size());

        ConstraintViolation<Excuse> violation = violations.iterator().next();

        assertEquals("excuseCategory", violation.getPropertyPath().toString());
        assertEquals("Excuse category is required", violation.getMessage());
    }

    @Test
    void testExcuse_shouldErrorIfMissingExcuseSeverity() {
        Excuse excuse = Excuse.builder()
                .excuseText("test")
                .excuseCategory(ExcuseCategory.GENERAL)
                .build();

        Set<ConstraintViolation<Excuse>> violations = validator.validate(excuse);

        assertEquals(1, violations.size());

        ConstraintViolation<Excuse> violation = violations.iterator().next();

        assertEquals("excuseSeverity", violation.getPropertyPath().toString());
        assertEquals("Excuse severity is required", violation.getMessage());
    }
}
