package org.SOLIDPrinciples.LSP.GoodCode;

import org.w3c.dom.ls.LSOutput;

public class Main {

    public static void main(String[] args) {
        ReadableFile readOnlyFile = new ReadOnlyFile();
        readOnlyFile.read();

        WritableFile writableFile = new WritableFile();
        writableFile.read();
        writableFile.write();

        System.out.println("-------------------------------");

        processFile(readOnlyFile);
        processFile(writableFile);

        System.out.println("-------------------------------");
        processWritableFile(writableFile);
    }

    public static void processFile(Readable file) {
        file.read();
    }

    public static void processWritableFile(Writable file) {
        file.write();
    }

    /*
    Here LSV is followed because ReadOnlyFile and WritableFile can be used interchangeably without affecting the correctness of the program. Both classes adhere to the same interface (Readable) and can be used in the same context without any issues. This design allows for flexibility and maintainability, as we can easily add new types of files (e.g., ReadWriteFile) without modifying existing code that relies on the Readable interface.
     */
}
