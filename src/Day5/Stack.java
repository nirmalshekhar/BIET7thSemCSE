package Day5;
public class Stack {
    int []arr;
    int top;
    int capacity;
    Stack(int size){
        arr=new int[size];
        capacity=size;
        top=-1;
    }
    public void push(int x){
        if(top==capacity-1){
            System.out.println("Stack Overflow");
            return;
        }
        arr[++top]=x;
    }
    public int pop(){
        if(top==-1){
            System.out.println("Stack Underflow");
            return -1;
        }
        return arr[top--];
    }
    public int peek(){
        if(top==-1){
            System.out.println("STack is Empty");
            return -1;
        }
        return arr[top];
    }
    public boolean isEmpty(){
        return top==-1;
    }
    public static void main(String[] args) {
        Stack st=new Stack(5);
        st.push(10);
        st.push(20);
        st.push(30);
        System.out.println("Top Element :"+st.peek());
        System.out.println("Popped :"+st.pop());
        System.out.println("Is Stack Empty ?"+st.isEmpty());

    }
}
