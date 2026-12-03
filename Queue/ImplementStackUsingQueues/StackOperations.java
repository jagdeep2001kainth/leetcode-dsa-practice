
public class StackOperations {

    private MyStack stack;

    public StackOperations() {
        stack = new MyStack();
    }

    public void pushElement(int x) {
        stack.push(x);
        System.out.println("Pushed: " + x);
    }

    public void popElement() {
        System.out.println("Popped: " + stack.pop());
    }

    public void displayTop() {
        System.out.println("Top element: " + stack.top());
    }

    public void checkEmpty() {
        System.out.println("Is stack empty? " + stack.empty());
    }
}
