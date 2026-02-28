package Abstraction;

abstract class IceCream {
   abstract void flavour();
   void color(){
       System.out.println("Brown");
   }
}
class Dessert extends IceCream{
    void flavour(){
        System.out.println("DBC");
    }
}
class Sandwich extends IceCream{
    @Override
    void flavour() {
        System.out.println("Strawberry,Vanilla");
    }
}
class Inside{
    static void main(String[] args) {
        Dessert d = new Dessert();
        d.flavour();
        d.color();
        Sandwich s = new Sandwich();
        s.flavour();
        s.color();
    }
}