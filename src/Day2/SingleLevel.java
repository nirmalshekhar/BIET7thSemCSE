package Day2;
class Animal{
    void sound(){
        System.out.println("Animals makes sound ...");
    }
}
class cat extends Animal{
    void sound1(){
        System.out.println("Meow Meow");
    }
}
class kitten extends cat{
    void sound2(){
        System.out.println("Kit Kat");
    }
}
public class SingleLevel {
    public static void main(String[] args) {
        Animal a=new Animal();
        a.sound();
        //a.sound1(); limited Access
        cat c=new cat();
        c.sound();//Parent class method
        c.sound1();//its own
        //Multi level Inheritance
        kitten k=new kitten();
        k.sound();
        k.sound1();
        k.sound2();

    }
}
