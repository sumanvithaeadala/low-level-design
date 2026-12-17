package org.SOLIDPrinciples.ISP.GoodCode;

public class SimplePrinter implements Printer{

    @Override
    public void print(Document document) {
        // Implementation for printing the document
        System.out.println("Printing document: " + document.getDocumentName());
    }
}
