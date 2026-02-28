package Abstraction.InterfacesDefaultmethods;

public interface Vehicle {
    void start();
    default void stop(){
        System.out.println("Engine Stopped");
    }
}
class Porsche implements Vehicle{
    public void start(){
        System.out.println("Porsche has started");
    }
}
class BMW implements Vehicle{
    public void start(){
        System.out.println("BMW has started");
    }
}
class Driver{
    static void main(String[] args) {
        Porsche p = new Porsche();
        p.start();
        BMW b = new BMW();
        b.start();
    }
}