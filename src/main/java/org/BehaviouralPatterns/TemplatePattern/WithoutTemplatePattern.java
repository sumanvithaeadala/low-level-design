package org.BehaviouralPatterns.TemplatePattern;

class CSVParser{

    public void parseCSV(String filePath) {
       openFile(filePath);
       readData();
       closeFile();
    }

    private void openFile(String filePath) {
        System.out.println("Opening CSV file: " + filePath);
    }

    private void readData() {
        System.out.println("Reading data from CSV file...");
    }

    private void closeFile() {
        System.out.println("Closing CSV file.");
    }
}

class JSONParser {

    public void parseJSON(String filePath) {
        openFile(filePath);
        readData();
        closeFile();
    }


    private void openFile(String filePath) {
        System.out.println("Opening JSON file: " + filePath);
    }

    private void readData() {
        System.out.println("Reading data from JSON file...");
    }

    private void closeFile() {
        System.out.println("Closing JSON file.");
    }
}

public class WithoutTemplatePattern {

    public static void main(String[] args) {
        CSVParser csvParser = new CSVParser();
        csvParser.parseCSV("data.csv");

        JSONParser jsonParser = new JSONParser();
        jsonParser.parseJSON("data.json");
    }
}
