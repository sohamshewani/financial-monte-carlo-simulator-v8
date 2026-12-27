package com.company.financialmcsimulator;

import com.company.financialmcsimulator.config.AppConfig;
import com.company.financialmcsimulator.simulation.SimulationEngine;

public class App {
    public static void main(String[] args) {
        AppConfig appConfig = new AppConfig();
        SimulationEngine simulationEngine = new SimulationEngine(appConfig);
        simulationEngine.runSimulation();
    }
}