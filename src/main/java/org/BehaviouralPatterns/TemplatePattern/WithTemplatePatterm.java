package org.BehaviouralPatterns.TemplatePattern;

abstract class DataParser {

    protected final void parse(String filePath) {
        openFile(filePath);
        parseData(filePath);
        closeFile(filePath);
    }

    protected void openFile(String filePath) {
        System.out.println("Opening file: " + filePath);
    }

    protected void closeFile(String filePath) {
        System.out.println("Closing file.");
    }

    protected abstract void parseData(String filePath);
}

class CSVParserII extends DataParser {

    @Override
    protected void parseData(String filePath) {
        System.out.println("Reading data from CSV file...");
    }
}

class JSONParserII extends DataParser {

    @Override
    protected void parseData(String filePath) {
        System.out.println("Reading data from JSON file...");
    }
}

public class WithTemplatePatterm {

    public static void main(String[] args) {
        DataParser csvParser = new CSVParserII();
        csvParser.parse("data.csv");

        DataParser jsonParser = new JSONParserII();
        jsonParser.parse("data.json");
    }
}
