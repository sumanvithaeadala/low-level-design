package org.StructuralPatterns.CompositePattern.Solution;

import java.util.ArrayList;
import java.util.List;

public class Folder implements FileSystemComponent {

    private List<FileSystemComponent> components;
    private String name;

    public Folder(String name) {
        this.components = new ArrayList<>();
        this.name = name;
    }

    public void showDetails() {
        System.out.println("Folder: " + name);
        for (FileSystemComponent file : components) {
            file.showDetails();
        }
    }

    public void addFile(FileSystemComponent file) {
        components.add(file);
    }

    public void addFolder(FileSystemComponent folder) {
        components.add(folder);
    }
}
