import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Library library = new ArrayListLibrary();

        Scanner scanner = new Scanner(System.in);
        Printer printer = new ConsolePrinter();
        Reader reader = new ConsoleReader(scanner, printer);

        LibraryManagementSystem lms = new LibraryManagementSystem(library, reader, printer);
        lms.start();

        scanner.close();
    }
}
