package Day2;
class Bahubali{
    void fight(){
        System.out.println("Amrendra Bahubali fights with Bhallaldev");
    }
}
class MahendraBahubali extends Bahubali{
    @Override
    void fight(){
        System.out.println("Betrayed by Kattapa");
    }
}
public class Overriding {
    public static void main(String[] args) {
        Bahubali b=new MahendraBahubali();
        b.fight();

    }
}
