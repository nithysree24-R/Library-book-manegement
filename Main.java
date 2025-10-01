import java.util.*;

class Library {
    Stack<String> stack = new Stack<>();
    Queue<String> queue = new LinkedList<>();

    void addReturnedBook(String book) {
        stack.push(book);
        System.out.println("Returned: " + book);
    }

    void showReturnedBooks() {
        if (stack.isEmpty()) {
            System.out.println("No returned books.");
        } else {
            System.out.println("Returned Books (Stack): " + stack);
        }
    }

    void addRequest(String book) {
        queue.add(book);
        System.out.println("Requested: " + book);
    }

    void issueBook() {
        if (queue.isEmpty()) {
            System.out.println("No requests.");
        } else {
            System.out.println("Issued: " + queue.poll());
        }
    }

    void showRequests() {
        if (queue.isEmpty()) {
            System.out.println("No pending requests.");
        } else {
            System.out.println("Requests (Queue): " + queue);
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Library lib = new Library();

        while (true) {
            System.out.println("\n--- Library Menu ---");
            System.out.println("1. Return Book");
            System.out.println("2. Show Returned Books");
            System.out.println("3. Request Book");
            System.out.println("4. Issue Book");
            System.out.println("5. Show Requests");
            System.out.println("6. Exit");
            System.out.print("Choice: ");
            int ch = sc.nextInt();
            sc.nextLine();

            if (ch == 1) {1
                System.out.print("Enter book to return: ");
                lib.addReturnedBook(sc.nextLine());
            } else if (ch == 2) {
                lib.showReturnedBooks();
            } else if (ch == 3) {
                System.out.print("Enter book to request: ");
                lib.addRequest(sc.nextLine());
            } else if (ch == 4) {
                lib.issueBook();
            } else if (ch == 5) {
                lib.showRequests();
            } else if (ch == 6) {
                System.out.println("Goodbye!");
                break;
            } else {
                System.out.println("Invalid choice.");
            }
        }
    }
}
