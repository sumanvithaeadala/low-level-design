package org.SOLIDPrinciples.ISP.GoodCode;

public class Main {

    public static void main(String[] args) {
        Document document = new Document("sample-file.txt", "/path/to/sample-file.txt");

        Printer printer = new SimplePrinter();
        printer.print(document);

        MultiPurposePrinter multiPurposePrinter = new MultiPurposePrinter();
        multiPurposePrinter.copy(document);
        multiPurposePrinter.scan(document);
        multiPurposePrinter.print(document);

    }
}
