package com.company.financialmcsimulator.reporting;

import static org.junit.jupiter.api.Assertions.assertEquals;
import java.io.IOException;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

@SpringBootTest
class ReportGeneratorTest {
    @Autowired
    private ReportGenerator reportGenerator;

    @BeforeEach
    void setUp() {
        // Setup test data
    }

    @Test
    void generateReportTest() throws IOException, Exception {
        List<Double> results = List.of(100.0, 95.0, 85.0);
        reportGenerator.generateReport(results);
        // Verify the file content (this would require a mock object for validation)
    }
}