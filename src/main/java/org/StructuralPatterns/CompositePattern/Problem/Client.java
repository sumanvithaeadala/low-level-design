package org.StructuralPatterns.CompositePattern.Problem;

public class Client {

    public static void main(String[] args) {
        File file1 = new File("file1.txt");
        File file2 = new File("file2.txt");
        File file3 = new File("file3.txt");

        Folder folder1 = new Folder("sumanvita");
        folder1.addFile(file1);
        folder1.addFile(file2);

        folder1.showDetails();
    }
}
