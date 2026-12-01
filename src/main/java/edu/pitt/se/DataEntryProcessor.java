package edu.pitt.se;

public class DataEntryProcessor {

    private DataProcessingStrategy strategy;

    public void setStrategy(DataProcessingStrategy strategy) {
        this.strategy = strategy;
    }

    public String run(String input) {
        if (strategy == null) {
            throw new IllegalStateException("No processing strategy configured!");
        }

        return strategy.process(input);
    }

    // TODO: REMOVE this entire method and SPLIT the logic below
    // into three classes that implement DataProcessingStrategy:
    // 1. PatientDataStrategy
    // 2. PhysicianNotesStrategy
    // 3. AppointmentScheduleStrategy
    // No need to make changes to the logic!
    
}
