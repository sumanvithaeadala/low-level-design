package org.StructuralPatterns.FlyweightPattern.Solution;

public class BulletType {

    private String color;
    private int[] image;

    public BulletType(String color) {
        this.color = color;
    }

    public String getColor() {
        return color;
    }

    public int[] getImage() {
        return image;
    }

    public BulletType clone() {
        return new BulletType(this.color);
    }
}
