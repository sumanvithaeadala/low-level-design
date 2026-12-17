package org.BehaviouralPatterns.CommandPattern;

class TextEditor {
    public void boldText() {
        System.out.println("Text has been bolded.");
    }

    public void italicText() {
        System.out.println("Text has been italicized.");
    }

    public void underlineText() {
        System.out.println("Text has been underlined.");
    }
}

//UI Button classes

class BoldButton {
    private TextEditor textEditor;

    public BoldButton(TextEditor textEditor) {
        this.textEditor = textEditor;
    }

    public void click() {
        textEditor.boldText();
    }
}

class ItalicButton {
    private TextEditor textEditor;

    public ItalicButton(TextEditor textEditor) {
        this.textEditor = textEditor;
    }

    public void click() {
        textEditor.italicText();
    }
}

class UnderlineButton {
    private TextEditor textEditor;

    public UnderlineButton(TextEditor textEditor) {
        this.textEditor = textEditor;
    }

    public void click() {
        textEditor.underlineText();
    }
}

public class BeforeCommandPattern {

    public static void main(String[] args) {

        BoldButton boldButton = new BoldButton(new TextEditor());
        ItalicButton italicButton = new ItalicButton(new TextEditor());
        UnderlineButton underlineButton = new UnderlineButton(new TextEditor());

        boldButton.click();
        italicButton.click();
        underlineButton.click();
    }
}
