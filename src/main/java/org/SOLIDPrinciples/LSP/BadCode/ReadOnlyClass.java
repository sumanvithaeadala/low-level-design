package org.SOLIDPrinciples.LSP.BadCode;

public class ReadOnlyClass implements File{

    @Override
    public void read() {
        System.out.println("Reading data...");
    }

    @Override
    public void write() {
        throw new UnsupportedOperationException("Write operation is not supported.");
    }
}
