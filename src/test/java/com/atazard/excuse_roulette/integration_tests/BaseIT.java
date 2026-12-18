package com.atazard.excuse_roulette.integration_tests;

import com.atazard.excuse_roulette.config.PostgresTestConfig;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

@SpringBootTest
@ActiveProfiles("test")
@Transactional
@Import(PostgresTestConfig.class)
abstract class BaseIT {
}
