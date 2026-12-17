package org.SOLIDPrinciples.LSP.BadCode;

public class Main {

    public static void main(String[] args) {
        File readOnlyFile = new ReadOnlyClass();
        readOnlyFile.read();
        readOnlyFile.write();
    }

    /*
    Liskov Substitution Principle states that objects of a superclass should be replaceable with objects of a subclass without affecting the correctness of the program.
     In this case, the ReadOnlyClass cannot be substituted for a File object because it does not support the write operation, which is expected by the File interface. This leads to an UnsupportedOperationException when the write method is called on a ReadOnlyClass instance, violating the Liskov Substitution Principle.

    Solution:
    No client should be forced to depend on methods it doesn't use. Split large interfaces into smaller, more specific ones so that clients only need to know about the methods that are relevant to them.
     */
}
