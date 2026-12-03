
public class Main {

    public static void main(String[] args) {

        StackOperations operations = new StackOperations();

        // Push elements
        operations.pushElement(1);
        operations.pushElement(2);
        operations.pushElement(3);

        // Check top
        operations.displayTop();

        // Pop element
        operations.popElement();

        // Check top again
        operations.displayTop();

        // Check whether stack is empty
        operations.checkEmpty();
    }
}
