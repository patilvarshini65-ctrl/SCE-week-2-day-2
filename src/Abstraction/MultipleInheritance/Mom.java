package Abstraction.MultipleInheritance;

interface Mom {
    default void cook(){
        System.out.println("indian");
    }
}
interface Dad{
    default void cook(){
        System.out.println("Chinese");
    }
}
class Child implements Mom,Dad{
    @Override
    public void cook() {
        Mom.super.cook();
    }
}
class Driver{
    static void main(String[] args) {
        Child c = new Child();
        c.cook();
    }
}