import java.util.List;
import java.util.Optional;

public interface Library {

    public void addBook(Book book);

    public boolean removeBookByISBN(String ISBN);

    public boolean removeBookByTitle(String title);

    public boolean isEmpty();

    public Optional<Book> getBookByISBN(String ISBN);

    public List<Book> getBooks();

    public List<Book> getBooksByTitle(String title);

    public List<Book> getBooksByAuthor(String title);

}
