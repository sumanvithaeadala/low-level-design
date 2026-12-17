package org.BehaviouralPatterns.CommandPattern;

interface Command {
    void execute();
}

//concrete classes for commands
class BoldCommand implements Command {

    private TextEditorII textEditorII;

    public BoldCommand(TextEditorII textEditorII) {
        this.textEditorII = textEditorII;
    }

    @Override
    public void execute() {
        System.out.println("Text is now bold.");
    }
}

class ItalicCommand implements Command {

    private TextEditorII textEditorII;

    public ItalicCommand(TextEditorII textEditorII) {
        this.textEditorII = textEditorII;
    }

    @Override
    public void execute() {
        System.out.println("Text is now italic.");
    }
}

class UnderlineCommand implements Command {

    private TextEditorII textEditorII;

    public UnderlineCommand(TextEditorII textEditorII) {
        this.textEditorII = textEditorII;
    }

    @Override
    public void execute() {
        System.out.println("Text is now underlined.");
    }
}

class ChangeColorCommand implements Command {

    private TextEditorII textEditorII;

    public ChangeColorCommand(TextEditorII textEditorII) {
        this.textEditorII = textEditorII;
    }

    @Override
    public void execute() {
        System.out.println("Text color has been changed.");
    }
}

class Button {
    private Command command;

    public void setCommand(Command command) {
        this.command = command;
    }

    public void click() {
        command.execute();
    }
}

class TextEditorII {

    public void bold() {
        System.out.println("Text is now bold.");
    }

    public void italic() {
        System.out.println("Text is now italic.");
    }

    public void underline() {
        System.out.println("Text is now underlined.");
    }
}

public class WithCommandPattern {

    public static void main(String[] args) {
        TextEditorII textEditorII = new TextEditorII();

        Command boldCommand = new BoldCommand(textEditorII);
        Command italicCommand = new ItalicCommand(textEditorII);
        Command underlineCommand = new UnderlineCommand(textEditorII);

        Button boldButton = new Button();
        boldButton.setCommand(boldCommand);

        Button italicButton = new Button();
        italicButton.setCommand(italicCommand);

        Button underlineButton = new Button();
        underlineButton.setCommand(underlineCommand);

        boldButton.click();
        italicButton.click();
        underlineButton.click();

        Button changeColorButton = new Button();
        Command changeColorCommand = new ChangeColorCommand(textEditorII);
        changeColorButton.setCommand(changeColorCommand);
        changeColorButton.click();
    }
}
