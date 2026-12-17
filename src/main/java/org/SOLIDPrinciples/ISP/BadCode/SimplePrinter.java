package org.SOLIDPrinciples.ISP.BadCode;

public class SimplePrinter implements Machine {

    @Override
    public void scan(Document document) {
        throw new UnsupportedOperationException("Simple Printer cannot scan documents.");
    }

    @Override
    public void copy(Document document) {
        throw new UnsupportedOperationException("Simple Printer cannot copy documents.");
    }

    @Override
    public void print(Document document) {
        System.out.println("Printing document: " + document.getDocumentName());
    }

    /*

    But this doesn't have scan functionality, so we have to throw some exception;
     */
}

