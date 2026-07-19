package Day5;
import java.util.LinkedList;
import java.util.Queue;
public class QueueDemo {
    public static void main(String[] args) {
        Queue<Integer> q=new LinkedList<>();
        q.offer(10);
        q.offer(20);
        q.offer(30);
        q.offer(40);
        q.offer(50);
        //if queue is full-> return false
        System.out.println("Queue :"+q);
        System.out.println("Front Element :"+q.peek());
        System.out.println("Head Element :"+q.element());
        System.out.println("Poll Removal :"+q.poll());
        q.add(60);//If queue is full returns
        //IllegalState Exception
        System.out.println(q);
        System.out.println("Remove :"+q.remove());
    }
}
