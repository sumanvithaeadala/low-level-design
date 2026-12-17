package org.StructuralPatterns.CompositePattern.Solution;

public class FileSystemApp {

    public static void main(String[] args) {
        Folder folder1 = new Folder("Folder 1");

        folder1.addFile(new File("File 1"));
        folder1.addFile(new File("File 2"));
        folder1.addFolder(new Folder("Subfolder 1"));
        Folder subfolder2 = new Folder("Subfolder 2");
        subfolder2.addFile(new File("File 4"));
        folder1.addFolder(subfolder2);
        folder1.showDetails();

        System.out.println("----------------------------------------------------------");
        Folder folder2 = new Folder("Folder 2");
        folder2.addFile(new File("File 3"));;
        folder2.showDetails();

    }
}
