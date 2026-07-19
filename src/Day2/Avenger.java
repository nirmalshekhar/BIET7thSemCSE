package Day2;
public class Avenger {
    String name;
    int power;
    Avenger(String name,int power){
        this.name=name;
        this.power=power;
        System.out.println("Constructor");
    }
    //Default/Non- Parametrized
    Avenger(){
        System.out.println("Avengers Assemble");
    }
    void show(){
        System.out.println(name+" "+power);
    }
    public static void main(String[] args) {
        Avenger a1=
                new Avenger("Iron Man",3000);
        Avenger a2=new Avenger();//Call default
        a1.show();

    }
}
