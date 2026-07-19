package Day5;

public class ReverseString {
    public String reverseString(String s){
        StringBuilder sb=new StringBuilder();
        for(int i=s.length()-1;i>=0;i--){
            sb.append(s.charAt(i));
        }
        return sb.toString();
    }
    public static void main(String[] args) {
        ReverseString r=new ReverseString();
        String input="hello";
        String out=r.reverseString(input);
        System.out.println("Original String :"+input);
        System.out.println("Reversed :"+out);
    }
}
