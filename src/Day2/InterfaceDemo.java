package Day2;
interface Human{
    void power();//100% abstract method
    //Non abstract method using default keyword
    default void identity(){
        System.out.println("Gangadhar");
    }
}
interface Energy{
    void energy();//100% abstract method
}
class Shaktiman implements Human,Energy{
    @Override
    public void power(){
        System.out.println("Five elements");
    }
    @Override
    public void energy(){
        System.out.println("Sun");
    }
}
public class InterfaceDemo {
    public static void main(String[] args) {
        Shaktiman s=new Shaktiman();
        s.energy();
        s.power();

        Human h1=new Shaktiman();
        h1.power();
        h1.identity();

    }
}
