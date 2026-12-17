package org.BehaviouralPatterns.MemeontoPattern;

public class TextEditorMain {


    public static void main(String[] args) {
        TextEditor textEditor = new TextEditor();
        CareTaker careTaker = new CareTaker();

        textEditor.write("Hello World! ");
        careTaker.saveState(textEditor);
        textEditor.write("Hello Everyone! ");
        careTaker.saveState(textEditor);
        textEditor.write("Hi, I am Sumanvitha");
        careTaker.saveState(textEditor);

        System.out.println("Current Content: " + textEditor.getContent());

        //undo the last write
        careTaker.undo(textEditor);
        System.out.println("After Undo the last change: " + textEditor.getContent());

    }
}
