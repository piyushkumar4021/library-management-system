import java.util.List;

public class ConsolePrinter implements Printer {
    public void print(String message) {
        System.out.print(message);
    }

    public void printLine(String message) {
        System.out.println(message);
    }

    public void printWelcomeMessage() {
        System.out.println("________________________________________");
        System.out.println("| Welcome to Library Management System |");
        System.out.println("----------------------------------------");
    }

    public void printBookOperations() {
        System.out.println();
        System.out.println("___________________");
        System.out.println("| Book Operations |");
        System.out.println("-------------------");
        System.out.println("0. Populate books");
        System.out.println("1. Add a new book");
        System.out.println("2. Remove a book");
        System.out.println("3. View all books");
        System.out.println("4. Search a book");
        System.out.println("5. Print operations");
        System.out.println("-1. Exit");
        System.out.println();
    }

    public void printBooks(List<Book> books) {
        if (books.isEmpty()) {
            System.out.println("No books in the library.");
            return;
        }

        System.out.println("Available books :-");
        for (int i = 0; i < books.size(); i++) {
            System.out.print((i + 1) + ". ");
            System.out.println(books.get(i));
        }

    }
}
