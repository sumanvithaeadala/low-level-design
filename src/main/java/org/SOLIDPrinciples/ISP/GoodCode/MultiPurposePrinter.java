package org.SOLIDPrinciples.ISP.GoodCode;

public class MultiPurposePrinter implements Copier,Scanner,Printer {
    @Override
    public void copy(Document document) {
        System.out.println("Copying document...");
    }

    @Override
    public void scan(Document document) {
        System.out.println("Scanning document...");
    }

    @Override
    public void print(Document document) {
        System.out.println("Printing document...");
    }
}
