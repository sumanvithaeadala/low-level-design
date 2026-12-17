package org.BehaviouralPatterns.MemeontoPattern;

/*
A text editor where the user can undo changes, such as addition or formatting.
The editor stores the history of changes, allowing the user to revert to previous states.
The Memento pattern is used to capture and restore the state of the text editor without exposing its internal structure.

if we store all states in stack, but if we make changes here, it violates SRP.
 */

public class TextEditor {

    private String content;
    private String heading;
    private String codeSnippet;


    public void write(String text) {
        content = text;
    }

    public String getContent() {
            return content;
    }

    //Save the current state of the editor
    public TextEditorMemento save() {
        return new TextEditorMemento(content);
    }

    //Restore the editor to a previous state
    public void restore(TextEditorMemento memento) {
        content = memento.getContent();
    }


}
