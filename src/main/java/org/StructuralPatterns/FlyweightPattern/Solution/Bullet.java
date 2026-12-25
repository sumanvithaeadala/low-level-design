package org.StructuralPatterns.FlyweightPattern.Solution;

public class Bullet {

    private BulletType bulletType;
    private int x,y; // Position of the bullet, extrinsic state
    private int velocity; // Speed of the bullet, extrinsic state

    public Bullet(String color, int x, int y, int velocity) {
        this.bulletType = BulletTypeFactory.getBulletType(color);
        this.x = x;
        this.y = y;
        this.velocity = velocity;
        System.out.println("Bullet created with color: " + bulletType.getColor() + ", position: (" + x + ", " + y + "), velocity: " + velocity);
    }

    public void display() {
        System.out.println("Bullet color: " + bulletType.getColor() + ", position: (" + x + ", " + y + "), velocity: " + velocity);
    }





}

