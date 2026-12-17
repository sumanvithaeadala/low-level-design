package org.CreationalPatterns.AbstractFactoryPattern.problem;

// Windows UI components

class WindowsButton {
    public void render() {
        System.out.println("Rendering Windows button");
    }
}

class WindowsScrollBar {
    public void scroll() {
        System.out.println("Scrolling Windows scrollbar");
    }
}

// Mac UI components

class MacButton {
    public void render() {
        System.out.println("Rendering Mac button");
    }
}

class MacScrollBar {
    public void scroll() {
        System.out.println("Scrolling Mac scrollbar");
    }
}

public class Application {

    public static void main(String[] args) {

        // Create Windows UI components
        WindowsButton windowsButton = new WindowsButton();
        WindowsScrollBar windowsScrollBar = new WindowsScrollBar();

        // Render Windows UI components
        windowsButton.render();
        windowsScrollBar.scroll();

        // Create Mac UI components
        MacButton macButton = new MacButton();
        MacScrollBar macScrollBar = new MacScrollBar();

        // Render Mac UI components
        macButton.render();
        macScrollBar.scroll();
    }
/*
code is tightly coupled with the concrete classes (WindowsButton, WindowsScrollBar, MacButton, MacScrollBar).
 */

}
