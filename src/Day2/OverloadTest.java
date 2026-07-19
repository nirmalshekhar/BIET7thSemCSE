package Day2;

public class OverloadTest {
    int add(int a,int b){
        System.out.println("Add two Integers");
        return a+b;
    }
    double add(double a, double b){
        System.out.println("Add two double values");
        return a+b;
    }
    String add(String a,String b){
        System.out.println("Two Strings");
        return a+b;
    }
    public static void main(String[] args) {
        OverloadTest ob=new OverloadTest();
        System.out.println(ob.add(7,18));
        System.out.println(ob.add(10.7,4.8));
        System.out.println(ob.add("Virat","Kohli"));
    }
}
