package Abstraction.Constructor;

abstract class Animal {
    Animal(){
        System.out.println("Animal Constructor");
    }
    abstract void sound();
}
class Dog extends Animal{
    Dog(){
        System.out.println("Dogs Constructor");
    }

    @Override
    void sound() {
        System.out.println("Dogs are the cutest");
    }
}
class Driver{
    static void main(String[] args) {
        Dog d = new Dog();
        d.sound();
    }
}