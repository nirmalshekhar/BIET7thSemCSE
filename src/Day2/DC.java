package Day2;
class SuperHero{
    void fight(){
        System.out.println("SUperheroes Save world");
    }
}
class SuperMan extends SuperHero{
    void identity(){
        System.out.println("Henry Cavil");
    }
}
class WonderWomen extends SuperHero{
    void identity1(){
        System.out.println("Gal Gadot");
    }
}
//Hierarchial Inheritance
public class DC {
    public static void main(String[] args) {
        SuperMan s=new SuperMan();
        s.fight();
        s.identity();
        //s.identity1();Limited access

        WonderWomen w=new WonderWomen();
        w.fight();
        w.identity1();

    }
}
