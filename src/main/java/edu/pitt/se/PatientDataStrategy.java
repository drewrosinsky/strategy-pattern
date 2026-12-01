package edu.pitt.se;

public class PatientDataStrategy implements DataProcessingStrategy{
    // TODO: implement.
    @Override 
    public String process(String text){
        String result = text;
        if(!result.contains("Name") || !result.contains("Condition")){
            return "Invalid patient record.";
        }
        result = result.replaceAll("Name: [A-Za-z ]+", "Name: *****");
        return "[PATIENT] " + result;
    }
}
