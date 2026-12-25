package org.StructuralPatterns.FlyweightPattern.Solution;

public class Game {

    public static void main(String[] args) {

        Bullet bullet1 = new Bullet("Red", 10, 20, 5);
        Bullet bullet2 = new Bullet("Red", 15, 25, 5);
        Bullet bullet3 = new Bullet("Blue", 20, 30, 5);

        // we reduced memory usage by sharing BulletType instances for bullets of the same color
        bullet1.display();
        bullet2.display();
        bullet3.display();
    }
}
