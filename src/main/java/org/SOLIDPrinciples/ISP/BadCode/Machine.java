package org.SOLIDPrinciples.ISP.BadCode;

public interface Machine {

    void scan(Document document);

    void copy(Document document);

    void print(Document document);

    /*
    Interface Segregation Principle ensures that classes are not burdened with methods they don't need.
    It promotes better design by breaking large, general purpose interfaces into smaller, more specific ones.

    In this case, the Machine interface has methods for scanning, copying, and printing documents.
    However, not all machines may have all these functionalities.
    For example, a simple printer may only have the print method and not support scanning or copying.
    This violates the ISP because clients that use the Machine interface are forced to implement methods they do not need or use, leading to unnecessary code and potential errors.
     */
}
