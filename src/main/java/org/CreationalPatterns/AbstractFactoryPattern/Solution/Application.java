package org.CreationalPatterns.AbstractFactoryPattern.Solution;

// Abstract product interfaces
interface Button {
    void render();
}

interface ScrollBar {
    void scroll();
}

// Windows UI components

class WindowsButton implements Button {

    @Override
    public void render() {
        System.out.println("Rendering Windows button");
    }
}

class WindowsScrollBar implements ScrollBar{

    @Override
    public void scroll() {
        System.out.println("Scrolling Windows scrollbar");
    }
}

// Mac UI components

class MacButton implements Button {
    @Override
    public void render() {
        System.out.println("Rendering Mac button");
    }
}

class MacScrollBar implements ScrollBar {
    @Override
    public void scroll() {
        System.out.println("Scrolling Mac scrollbar");
    }
}

//interface for UI factory
interface UIFactory {
    Button createButton();
    ScrollBar createScrollBar();
}

class WindowsUIFactory implements UIFactory {

    @Override
    public Button createButton() {
        return new WindowsButton();
    }

    @Override
    public ScrollBar createScrollBar() {
        return new WindowsScrollBar();
    }
}

class MacUIFactory implements UIFactory {

    @Override
    public Button createButton() {
        return new MacButton();
    }

    @Override
    public ScrollBar createScrollBar() {
        return new MacScrollBar();
    }
}

public class Application {

    private Button button;
    private ScrollBar scrollBar;

    public Application(UIFactory factory) {
        button = factory.createButton();
        scrollBar = factory.createScrollBar();
    }

    public void renderUI() {
        button.render();
        scrollBar.scroll();
    }

    public static void main(String[] args) {
        UIFactory windowsFactory = new WindowsUIFactory();
        Application windowsApp = new Application(windowsFactory);
        windowsApp.renderUI();

        System.out.println("-------------------");

        Application macApp = new Application(new MacUIFactory());
        macApp.renderUI();
    }
}
