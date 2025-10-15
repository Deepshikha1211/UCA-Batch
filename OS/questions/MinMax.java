package questions;

public class MinMax {
    class Node {
        public int val;
        public int minVal;
        public int maxVal;
        public Node next;

        public Node(int val) {
            this.val = val;
            this.minVal = val;
            this.maxVal = val;
        }
    }

    private Node head;

    public MinMax() {
        this.head = null;
    }

    public void push(int val) {
        Node newNode = new Node(val);
        newNode.next = head;

        if (head != null) {
            newNode.minVal = Math.min(newNode.minVal, head.minVal);
            newNode.maxVal = Math.max(newNode.maxVal, head.maxVal);
        }

        head = newNode;
    }

    public void pop() {
        if (head == null) {
            System.out.println("Stack is empty. Cannot pop.");
            return;
        }
        head = head.next;
    }

    public int top() {
        if (head == null) {
            System.out.println("Stack is empty. top() returns -1.");
            return -1;
        }
        return head.val;
    }

    public int getMin() {
        if (head == null) {
            System.out.println("Stack is empty. getMin() returns -1.");
            return -1;
        }
        return head.minVal;
    }

    public int getMax() {
        if (head == null) {
            System.out.println("Stack is empty. getMax() returns -1.");
            return -1;
        }
        return head.maxVal;
    }

    public static void main(String[] args) {
        MinMax stack = new MinMax();

        stack.push(5);
        stack.push(3);
        stack.push(7);
        stack.push(2);

        System.out.println("Top: " + stack.top());         // 2
        System.out.println("Min: " + stack.getMin());       // 2
        System.out.println("Max: " + stack.getMax());       // 7

        stack.pop();
        System.out.println("Top after pop: " + stack.top());   // 7
        System.out.println("Min after pop: " + stack.getMin()); // 3
        System.out.println("Max after pop: " + stack.getMax()); // 7

        stack.pop();
        System.out.println("Top after another pop: " + stack.top());   // 3
        System.out.println("Min after another pop: " + stack.getMin()); // 3
        System.out.println("Max after another pop: " + stack.getMax()); // 5

        // Pop all
        stack.pop();
        stack.pop();

        // Now stack empty, test
        System.out.println("Top on empty: " + stack.top());      // -1
        System.out.println("Min on empty: " + stack.getMin());   // -1
        System.out.println("Max on empty: " + stack.getMax());   // -1
        stack.pop();  // Stack is empty message
    }
}
    
