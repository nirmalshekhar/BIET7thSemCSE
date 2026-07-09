package Day1;

public class ImplicitExplicit {
    public static void main(String[] args) {
        int a=10;
        System.out.println(a);
        double d=a;//Impicit(Widening)
        System.out.println(d);
        int b=(int)d;//Explicit(narrowing)
        System.out.println(b);

        char ch='A';
        int imp=ch;
        System.out.println(ch);
        System.out.println(imp);

        int num=98;
        char exp=(char)num;
        System.out.println(num);
        System.out.println(exp);
    }
}
