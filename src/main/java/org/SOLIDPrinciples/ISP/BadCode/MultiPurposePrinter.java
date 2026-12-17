package org.SOLIDPrinciples.ISP.BadCode;

public class MultiPurposePrinter implements Machine{

    public void scan(Document document) {
        System.out.println("Scanning the document...");
    }

    public void copy(Document document) {
        System.out.println("Copying the document...");
    }

    public void print(Document document) {
        System.out.println("Printing the document...");
    }
}
