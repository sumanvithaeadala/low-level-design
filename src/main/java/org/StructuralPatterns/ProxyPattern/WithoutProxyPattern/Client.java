package org.StructuralPatterns.ProxyPattern.WithoutProxyPattern;

public class Client {

    public static void main(String[] args) {
        Image image = new RealImage("test_image.jpg");
        image.display();

        Image image2 = new RealImage("test_image2.jpg");
        image2.display();

        //we need to display the first image again, but we don't want to load it from disk again
        // with proxy pattern, we do lazy loading and caching, but without proxy pattern, we have to load it again from disk
    }
}
