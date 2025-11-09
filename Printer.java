import java.util.List;

public interface Printer {
    public void print(String message);

    public void printLine(String message);

    public void printWelcomeMessage();

    public void printBookOperations();

    public void printBooks(List<Book> books);
}
