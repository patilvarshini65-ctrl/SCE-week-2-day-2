package Abstraction.Static;

abstract class Animal {
    static void info(){
        System.out.println("Animals are the cutest");
    }
  abstract void sound();
}
class Dog extends Animal{
    @Override
    void sound() {
        System.out.println("gave birth to a puppy");
    }
}
class Driver{
    static void main(String[] args) {
        Animal.info();
        Dog d = new Dog();
        d.sound();
    }
}
