package org.StructuralPatterns.FlyweightPattern.Problem;

public class Client {

    public static void main(String[] args) {
        Bullet bullet1 = new Bullet("Red", 10, 20, 78);
        Bullet bullet2 = new Bullet("Red", 10, 20, 50);
        Bullet bullet3 = new Bullet("Blue", 15, 25, 50);
        Bullet bullet4 = new Bullet("Blue", 15, 25, 50);
        Bullet bullet5 = new Bullet("Green", 20, 30, 50);

        for(int i = 0; i < 5; i++) {
            bullet1.display();
            bullet2.display();
            bullet3.display();
            bullet4.display();
            bullet5.display();
        }

        System.out.println("size of all bullets");
    }
}
