package Abstraction;

abstract class Animal {
    abstract void sound();
    void run(){
        System.out.println("Running");
    }
}
class Lion extends Animal{
    void sound(){
        System.out.println("Roars");
    }
}
class Rabbit extends Animal{
    void sound(){
        System.out.println("Hopping");
    }
}
class Driver{
    public static void main(String[] args){
        Lion l = new Lion();
        l.sound();
        l.run();
        Rabbit r = new Rabbit();
        r.run();
        r.sound();
    }
}
