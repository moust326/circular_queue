import java.util.Scanner;

public class assignment_queue {

    public class circular_queue {

        int[] Queue;
        int front, rear, size;

        circular_queue(int capacity) {
            Queue = new int[capacity];
            size = capacity;
            front = -1;
            rear = -1;
        }

        boolean isEmpty() {
            return front == -1;
        }

        boolean isFull() {
            return (rear + 1) % size == front;
        }

        boolean isDuplicate(int value) {
            if (isEmpty()) {
                return false;
            }

            int i = front;

            while (true) {
                if (Queue[i] == value) {
                    return true;
                }

                if (i == rear) {
                    break;
                }

                i = (i + 1) % size;
            }

            return false;
        }

        void enqueue(int value) {
            if (isFull()) {
                System.out.println("Queue is full");
                return;
            }

            if (isDuplicate(value)) {
                System.out.println("Duplicate value");
                return;
            }

            if (isEmpty()) {
                front = 0;
            }

            rear = (rear + 1) % size;
            Queue[rear] = value;

            System.out.println(value + " successfully inserted");
        }

        void dequeue() {
            if (isEmpty()) {
                System.out.println("It's empty");
                return;
            }

            System.out.println("Removed: " + Queue[front]);

            if (front == rear) {
                front = -1;
                rear = -1;
            } else {
                front = (front + 1) % size;
            }
        }

        void display() {
            if (isEmpty()) {
                System.out.println("Queue is empty");
                return;
            }

            System.out.println("Queue elements:");

            int i = front;

            while (true) {
                System.out.println(Queue[i]);

                if (i == rear) {
                    break;
                }

                i = (i + 1) % size;
            }
        }

        // Search Method
        void search(int value) {
            if (isEmpty()) {
                System.out.println("Queue is empty");
                return;
            }

            int i = front;

            while (true) {
                if (Queue[i] == value) {
                    System.out.println(value + " found in the queue");
                    return;
                }

                if (i == rear) {
                    break;
                }

                i = (i + 1) % size;
            }

            System.out.println(value + " not found in the queue");
        }
    }

    // Main Method
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        assignment_queue obj = new assignment_queue();

        circular_queue q = obj.new circular_queue(5);

        int choice, value;

        do {
            System.out.println("\n1. Enqueue");
            System.out.println("2. Dequeue");
            System.out.println("3. Display");
            System.out.println("4. Search");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = input.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter value: ");
                    value = input.nextInt();
                    q.enqueue(value);
                    break;

                case 2:
                    q.dequeue();
                    break;

                case 3:
                    q.display();
                    break;

                case 4:
                    System.out.print("Enter value to search: ");
                    value = input.nextInt();
                    q.search(value);
                    break;

                case 5:
                    System.out.println("Program exited");
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } while (choice != 5);

        input.close();
    }
}