package org.StructuralPatterns.CompositePattern.Problem;

import java.util.List;
import java.util.ArrayList;

public class Folder {

    private List<File> files;
    private String name;

    public Folder(String name) {
        this.files = new ArrayList<>();
        this.name = name;
    }

    public void showDetails() {
        System.out.println("Folder: " + name);
        for (File file : files) {
            file.showDetails();
        }
    }

    public void addFile(File file) {
        files.add(file);
    }

}
