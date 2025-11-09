import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ArrayListLibrary implements Library {
    private List<Book> library = new ArrayList<>();

    public void addBook(Book book) {
        library.add(book);
    }

    public boolean removeBookByTitle(String title) {
        return library.removeIf(book -> book.getTitle().equalsIgnoreCase(title.trim()));
    }

    public boolean removeBookByISBN(String ISBN) {
        return library.removeIf(book -> book.getISBN().equalsIgnoreCase(ISBN.trim()));
    }

    public List<Book> getBooksByTitle(String title) {
        List<Book> books = new ArrayList<>();
        title = title.toLowerCase();

        for (Book book : library) {
            if (book.getTitle().toLowerCase().contains(title))
                books.add(book);
        }

        return books;
    }

    public List<Book> getBooksByAuthor(String author) {
        List<Book> books = new ArrayList<>();
        author = author.toLowerCase();

        for (Book book : library) {
            if (book.getAuthor().toLowerCase().contains(author))
                books.add(book);
        }

        return books;
    }

    public Optional<Book> getBookByISBN(String ISBN) {
        for (Book book : library) {
            if (book.getISBN().equals(ISBN))
                return Optional.of(book);
        }

        return Optional.empty();
    }

    public boolean isEmpty() {
        return library.isEmpty();
    }

    public List<Book> getBooks() {
        return List.copyOf(library);
    }

}
