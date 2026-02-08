import java.util.Scanner;

class Stack {
    private int[] stack;
    private int top;
    private int size;

    // Constructor
    Stack(int size) {
        this.size = size;
        stack = new int[size];
        top = -1;
    }

    // Push operation
    void push(int value) {
        if (top == size - 1) {
            System.out.println("❌ Stack Overflow! Cannot push.");
            return;
        }
        stack[++top] = value;
        System.out.println("✅ Pushed: " + value);
    }

    // Pop operation
    void pop() {
        if (top == -1) {
            System.out.println("❌ Stack Underflow! Cannot pop.");
            return;
        }
        System.out.println("🗑️ Popped: " + stack[top--]);
    }

    // Peek operation
    void peek() {
        if (top == -1) {
            System.out.println("⚠️ Stack is empty.");
            return;
        }
        System.out.println("👀 Top element: " + stack[top]);
    }

    // Display stack
    void display() {
        if (top == -1) {
            System.out.println("⚠️ Stack is empty.");
            return;
        }
        System.out.print("Stack elements: ");
        for (int i = top; i >= 0; i--) {
            System.out.print(stack[i] + " ");
        }
        System.out.println();
    }
}

public class StackImplementation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter stack size: ");
        int size = sc.nextInt();

        Stack s = new Stack(size);

        while (true) {
            System.out.println("\n====== STACK MENU ======");
            System.out.println("1. Push");
            System.out.println("2. Pop");
            System.out.println("3. Peek");
            System.out.println("4. Display");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter value to push: ");
                    int val = sc.nextInt();
                    s.push(val);
                    break;

                case 2:
                    s.pop();
                    break;

                case 3:
                    s.peek();
                    break;

                case 4:
                    s.display();
                    break;

                case 5:
                    System.out.println("👋 Exiting...");
                    sc.close();
                    return;

                default:
                    System.out.println("❌ Invalid choice!");
            }
        }
    }
}
