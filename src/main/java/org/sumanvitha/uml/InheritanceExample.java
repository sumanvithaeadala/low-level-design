package org.sumanvitha.uml;

 class Animal {

//    abstract void sleep();
    void eat() {
        System.out.println("Animal is eating");
    }
}

class Dog extends Animal {
    void bark() {
        System.out.println("Dog is barking");
    }

    @Override
    void eat() {
        System.out.println("Dog is eating");
    }

    void sleep() {
        System.out.println("Dog is sleeping");
    }
}
public class InheritanceExample {

    public static void main(String[] args){
        Animal a = new Dog();
        Dog d = new Dog();
        d.eat();

        a.eat();
        a= new Animal();
        a.eat();
    }
}
