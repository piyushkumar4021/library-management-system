import java.util.List;

public class LibraryManagementSystem {
    private Library library;
    private Reader reader;
    private Printer printer;

    public LibraryManagementSystem(Library library, Reader reader, Printer printer) {
        this.library = library;
        this.reader = reader;
        this.printer = printer;
    }

    public void start() {
        printer.printWelcomeMessage();
        printer.printBookOperations();

        while (true) {
            printer.print("Your choice : ");

            int choice;
            try {
                choice = reader.readInt();
            } catch (Exception ex) {
                choice = 999;
            }

            if (choice == -1) {
                printer.printLine("Exiting the Library Management System.");
                break;
            }

            printer.printLine("");

            switch (choice) {
                case 0 -> this.populateBooks();
                case 1 -> this.addBook();
                case 2 -> this.removeBook();
                case 3 -> this.printBooks();
                case 4 -> this.searchBook();
                case 5 -> printer.printBookOperations();
                default -> printer.printLine("Invalid choice");
            }

            printer.printLine("");
        }

    }

    // Populate books
    private void populateBooks() {
        String[] titles = {
                "Effective Java",
                "Clean Code",
                "Design Patterns"
        };

        String[] authors = {
                "Joshua Bloch",
                "Robert C. Martin",
                "Erich Gamma, Richard Helm, Ralph Johnson, John Vlissides"
        };

        String[] isbns = {
                "978-0134685991",
                "978-0132350884",
                "978-0201633610"
        };

        for (int i = 0; i < titles.length; i++) {
            library.addBook(new Book(titles[i], authors[i], isbns[i]));
        }

        printer.printLine("Sucessfully populated.");
    }

    // Printing books
    private void printBooks() {
        printer.printBooks(library.getBooks());
    }

    // Adding a book
    private void addBook() {

        String title = reader.readLine("Book name : ");
        String author = reader.readLine("Author name : ");
        String ISBN = reader.readLine("ISBN : ");

        Book newBook = new Book(title, author, ISBN);
        library.addBook(newBook);

        printer.printLine("");
        printer.printLine("Book added sucessfully...");
    }

    // Remove a book
    // By ISBN
    private void removeBook() {
        String ISBN = reader.readLine();

        if (library.removeBookByISBN(ISBN)) {
            printer.printLine("Book removed sucessfully.");
        } else {
            printer.printLine("Book not found.");
        }
    }

    // Search a book
    private void searchBook() {
        printer.printLine("1. Title");
        printer.printLine("2. Author");
        printer.print("Search by : ");

        List<Book> books;
        int choice = Integer.parseInt(reader.readLine());
        if (choice == 1) {
            String title = reader.readLine("Search a book by title : ");

            books = library.getBooksByTitle(title);
        } else if (choice == 2) {
            String author = reader.readLine("Search a book by author : ");

            books = library.getBooksByAuthor(author);
        } else {
            printer.printLine("Invalid choice");
            return;
        }

        if (books.isEmpty())
            printer.printLine("No book found");
        else
            printer.printLine(books.size() + " book found");

        for (Book book : books) {
            printer.printLine("- " + book);
        }

    }
}
