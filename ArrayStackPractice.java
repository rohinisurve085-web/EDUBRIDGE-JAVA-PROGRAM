public class ArrayStackPractice {
    private final int[] items = new int[5];
    private int top = -1;

    void push(int value) {
        if (top == items.length - 1) {
            System.out.println("Cannot add: stack overflow");
            return;
        }
        items[++top] = value;
        System.out.println(value + " added");
    }

    void pop() {
        if (top < 0) {
            System.out.println("Cannot remove: stack is empty");
            return;
        }
        int removed = items[top--];
        System.out.println("Removed value: " + removed);
    }

    void showStack() {
        if (top == -1) {
            System.out.println("Stack is empty");
            return;
        }
        System.out.println("Stack (top to bottom):");
        for (int index = top; index >= 0; index--) {
            System.out.println(items[index]);
        }
    }

    public static void main(String[] args) {
        ArrayStackPractice stack = new ArrayStackPractice();
        stack.push(12);
        stack.push(24);
        stack.push(36);
        stack.showStack();
        stack.pop();
        stack.showStack();
    }
}
