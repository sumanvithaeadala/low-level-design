package org.sumanvitha.uml;

class Document {
    String content;

    Document(String content) {
        this.content = content;
    }

    public String getContent() {
        return content;
    }
}

// depending on document to print it, but document does not depend on printer
class Printer {
    public void print(Document document) {
        System.out.println("Printing document: " + document.getContent());
    }
}
public class DependencyExample {

    public static void main(String[] args) {
        Document doc = new Document("Hello, World!");
        Printer printer = new Printer();
        printer.print(doc);
    }

}
