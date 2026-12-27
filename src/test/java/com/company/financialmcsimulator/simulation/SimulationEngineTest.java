package com.company.financialmcsimulator.simulation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

@SpringBootTest
class SimulationEngineTest {
    @Autowired
    private SimulationEngine simulationEngine;

    @BeforeEach
    void setUp() {
        // Setup test data
    }

    @Test
    void simulateTest() throws Exception {
        List<Double> initialValues = List.of(100.0, 200.0);
        int numberOfSimulations = 5;
        simulationEngine.simulate(initialValues, numberOfSimulations);
        // Verify the results (this would require a mock object for validation)
    }
}