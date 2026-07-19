package Day2;
public class BlockDemo {
    int x;//Instance Variable
    static{
        System.out.println("Hello Folks");
    }
    //IIB->Instance Initialization Block
    {
        x=10;
        System.out.println("IIB :x ="+x);
    }
    BlockDemo(int x){
        this.x=x;
        System.out.println("Constructor Called "+x);
    }
    public static void main(String[] args) {
       BlockDemo b=new BlockDemo(5);
       BlockDemo b1=new BlockDemo(10);

    }
}
