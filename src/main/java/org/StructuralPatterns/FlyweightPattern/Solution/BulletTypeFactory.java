package org.StructuralPatterns.FlyweightPattern.Solution;

import java.util.HashMap;

public class BulletTypeFactory {

    private static final HashMap<String, BulletType> bulletTypes = new HashMap<>();

    public static BulletType getBulletType(String color) {
        if(bulletTypes.containsKey(color)) {
            return bulletTypes.get(color);
        } else {
            BulletType bulletType = new BulletType(color);
            bulletTypes.put(color, bulletType);
            return bulletType;
        }
    }
}
