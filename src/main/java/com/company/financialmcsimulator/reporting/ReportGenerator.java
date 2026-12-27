package com.company.financialmcsimulator.reporting;

import java.io.FileWriter;
import java.io.IOException;
import java.util.List;
import org.springframework.stereotype.Component;

@Component
class ReportGenerator {
    public void generateReport(List<Double> results) throws IOException, Exception {
        try (FileWriter writer = new FileWriter("results.csv")) {
            for (double result : results) {
                writer.write(result + "\n");
            }
        }
    }
}