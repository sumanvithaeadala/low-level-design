package org.BehaviouralPatterns.MemeontoPattern;

/*
 The memento pattern captures the internal state of an object in a memento,
 allowing the object to be restored to that state later without revealing internal details.

 This is the Memento class that stores state of editor.
 */
public class TextEditorMemento {

    private final String content;

    public TextEditorMemento(String content) {
        this.content = content;
    }

    public String getContent() {
        return content;
    }





}
