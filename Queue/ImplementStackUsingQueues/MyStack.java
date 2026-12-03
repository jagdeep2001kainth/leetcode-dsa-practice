
import java.util.LinkedList;
import java.util.Queue;

public class MyStack {

    private Queue<Integer> q1;
    private Queue<Integer> q2;

    public MyStack() {
        q1 = new LinkedList<>();
        q2 = new LinkedList<>();
    }

    // Push element onto stack
    public void push(int x) {

        q2.offer(x);

        while (!q1.isEmpty()) {
            q2.offer(q1.poll());
        }

        // Swap queues
        Queue<Integer> temp = q1;
        q1 = q2;
        q2 = temp;
    }

    // Remove and return top element
    public int pop() {
        return q1.poll();
    }

    // Return top element without removing it
    public int top() {
        return q1.peek();
    }

    // Check whether stack is empty
    public boolean empty() {
        return q1.isEmpty();
    }
}
