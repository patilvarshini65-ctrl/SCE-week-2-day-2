package Abstraction.Interfacesnot100;

public interface Demo {
    void show();
    default void display(){
        System.out.println("Default Method!");
    }
    static void message(){
        System.out.println("Static Method!");
    }
}
class Driver{
    static void main(String[] args) {
        Demo.message();
    }
}

