import java.util.Scanner;

public class ConsoleReader implements Reader {
    private final Scanner scanner;
    private final Printer printer;

    public ConsoleReader(Scanner scanner, Printer printer) {
        this.scanner = scanner;
        this.printer = printer;
    }

    public int readInt() {
        return this.readInt("");
    }

    public int readInt(String prompt) {
        printer.print(prompt);
        int result = Integer.parseInt(scanner.nextLine());

        return result;
    }

    public String readLine() {
        return this.readLine("");
    }

    public String readLine(String prompt) {
        printer.print(prompt);
        String result = scanner.nextLine();

        return result;
    }
}
