package Day6;
class Node {
    int data;
    Node next;
    Node(int data){
        this.data = data;
        this.next = null;
    }
}

public class SinglyLL {
    Node head = null;

    public void addFirst(int data){
        Node newNode = new Node(data);
        newNode.next = head;
        head = newNode;
    }

    public void addLast(int data){
        Node newNode = new Node(data);
        if(head == null){
            head = newNode;
            return;
        }
        Node curr = head;
        while(curr.next != null){
            curr = curr.next;
        }
        curr.next = newNode;
    }

    public void addAtPosition(int data, int position){
        Node newNode = new Node(data);
        if(position == 1){
            addFirst(data);
            return;
        }
        Node curr = head;
        for(int i = 1; i < position - 1 && curr != null; i++){
            curr = curr.next;
        }
        if(curr == null){
            System.out.println("Out of Bounds");
            return;
        }
        newNode.next = curr.next;
        curr.next = newNode;
    }

    public void deleteFirst(){
        if(head == null){
            System.out.println("List is Empty");
            return;
        }
        head = head.next;
    }

    public void deleteLast(){
        if(head == null){
            System.out.println("List is Empty");
            return;
        }
        if(head.next == null){
            head = null;
            return;
        }
        Node curr = head;
        while(curr.next.next != null){
            curr = curr.next;
        }
        curr.next = null;
    }

    public void deleteAtPosition(int pos){
        if(head == null){
            System.out.println("List is Empty");
            return;
        }
        if(pos <= 0){
            System.out.println("Invalid Position");
            return;
        }
        if(pos == 1){
            deleteFirst();
            return;
        }
        Node curr = head;
        for(int i = 1; i < pos - 1 && curr != null; i++){
            curr = curr.next;
        }
        if(curr == null || curr.next == null){
            System.out.println("Position out of Bounds");
            return;
        }
        curr.next = curr.next.next;
    }

    public void display(){
        Node curr = head;
        while(curr != null){
            System.out.print(curr.data + " ->");
            curr = curr.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        SinglyLL list = new SinglyLL();
        list.addLast(1);
        list.addLast(2);
        list.addLast(3);
        list.addLast(4);
        list.addLast(5);
        list.display();

        list.deleteFirst();
        list.display();

        list.deleteLast();
        list.display();

        list.deleteAtPosition(2);
        list.display();
    }
}
