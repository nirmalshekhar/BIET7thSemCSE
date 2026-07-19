package Day2;
abstract class Omnitrix{
    String owner;
    Omnitrix(String owner){
        this.owner=owner;
        System.out.println("Omnitrix is set for :"+owner);
    }
    //Non Abstract method
    void activate(){
        System.out.println("Omnitrix Activated");
    }
    abstract void transform();//Abstract method without method body
}
class Ben10 extends Omnitrix{
    Ben10(String owner){
        super(owner);
    }
    @Override
    void transform(){
        System.out.println(owner+"transform to Cannon Bolt");
    }
}
public class AbstractionDemo {
    public static void main(String[] args) {
        Omnitrix ob=new Ben10("Ben 10 ALien Force");
        ob.activate();
        ob.transform();
    }
}
