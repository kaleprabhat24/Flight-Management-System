package com.rcoem;

import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Profile;

/**
 * Test configuration for disabling unnecessary beans during testing
 */
@TestConfiguration
@Profile("test")
public class TestConfig {
    // Configuration for test profile can be added here if needed
}
