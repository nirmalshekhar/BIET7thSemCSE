package Day3;
final class Bike{
    final int speed=100;
    final void run(){
        System.out.println("Bike is running at "+speed);
    }
}
//final class cant be extended
//class SportsBike extends Bike{}
class Vehicle{
    final void start(){
        System.out.println("Vehicle is starting");
    }
}
class Car extends Vehicle{
//    @Override
//    void start(){
//        System.out.println("Car is starting");
//    }
}
public class FinalDemo {
    public static void main(String[] args) {
        Bike b=new Bike();
        b.run();
        //b.speed=120; final Varible cant be updated
        Vehicle v=new Car();
        v.start();
    }
}
