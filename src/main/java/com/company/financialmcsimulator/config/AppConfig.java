package com.company.financialmcsimulator.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
class AppConfig {
    @Bean
    public SimulationEngine simulationEngine() {
        return new SimulationEngine();
    }

    @Bean
    public TaxManagementModule taxManagementModule() {
        return new TaxManagementModule();
    }

    @Bean
    public ReportGenerator reportGenerator() {
        return new ReportGenerator();
    }
}