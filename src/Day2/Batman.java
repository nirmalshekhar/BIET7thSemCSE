package Day2;
//Constructor Chaining using this()
public class Batman {
    String name;
    String city;
    String weapon;
    Batman(){
        System.out.println("Dark Knight");
    }
    Batman(String name){
        this();//Calling default constructor
        this.name=name;
        System.out.println("Name "+name);
    }
    Batman(String name,String city){
        this(name);
        this.city=city;
        System.out.println(name+" "+city);
    }
    Batman(String name,String city,String weapon){
        this(name,city);
        this.weapon=weapon;
        System.out.println(name+" "+city+" "+weapon);
    }
    public static void main(String[] args) {
        Batman b=new Batman("Bruce Wayne",
                "Gotham","batrang");
    }
}
