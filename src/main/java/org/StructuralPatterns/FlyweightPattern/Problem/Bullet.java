package org.StructuralPatterns.FlyweightPattern.Problem;

public class Bullet {

    private String color; // intrinsic state shared by all bullets of the same type
    private int x,y; // Position of the bullet, extrinsic state
    private int velocity; // Speed of the bullet, extrinsic state

    public Bullet(String color, int x, int y, int velocity) {
        this.color = color;
        this.x = x;
        this.y = y;
        this.velocity = velocity;
        System.out.println("Bullet created with color: " + color + ", position: (" + x + ", " + y + "), velocity: " + velocity);
    }

    public void display() {
        System.out.println("Bullet color: " + color + ", position: (" + x + ", " + y + "), velocity: " + velocity);
    }





}
