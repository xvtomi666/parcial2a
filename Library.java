import java.util.LinkedList;
import java.util.Stack;

/**
 * Esta clase representa una un tren de bibliotecas que maneja una colección de libros libres.
 */
public class Library {
    private String name;
    static boolean archived=false;
    private LinkedList<Book> books;
    private Stack<LoanOperation> loanHistory;
    private LinkedList<Author> authors;

    
    /**
     * Constructor para crear una biblioteca
     * @param name El nombre de la biblioteca
     */
    public Library(String name, LinkedList<Book> books, boolean archived) {
        this.name = name;
        this.books = new LinkedList<>();
        this.loanHistory = new Stack<>();
        this.authors = new LinkedList<>();
    }
    
    // Getters
    public String getName() {
        return name;
    }
    
    public LinkedList<Book> getBooks() {
        return books;
    }
    
    public LinkedList<Author> getAuthors() {
        return authors;
    }
    
    // Setters
    public void setName(String name) {
        this.name = name;
    }
    
    /**
     * Agrega un libro a la biblioteca
     * @param book El libro a agregar
     * @return true si se agregó exitosamente
     */
    public boolean addBook(Book book) {
        return books.add(book);
    }
    /**
     * Elimina un libro de la biblioteca
     * @param book El libro a eliminar
     * @return true si se eliminó exitosamente
     */
    public boolean removeBook(Book book) {
        return books.remove(book);
    }
    
    /**
     * Busca un libro por ISBN
     * @param isbn El ISBN a buscar
     * @return El libro encontrado o null si no existe
     */
    public Book findBookByIsbn(String isbn) {
        for (int i = 0; i < books.size(); i++) {
            Book book = books.get(i);
            if (book.getIsbn().equals(isbn)) {
                return book;
            }
        }
        return null;
    }
    
    /**
     * Busca libros por descripcion (búsqueda parcial). Quiás no se usa.
     * @param description La descripción o parte de la descripción a buscar
     * @return Lista enlazada con los libros encontrados
     */
    public LinkedList<Book> findBookByDescription(String title) {
        LinkedList<Book> foundBooks = new LinkedList<>();
        for (Book book : books) {
            if (book.getTitle().contains(title)) {
                foundBooks.add(book);
            }
        }
        return foundBooks;
    }
    
    /**
     * Busca libros por autor
     * @param authorName El nombre del autor a buscar
     * @return Lista enlazada con los libros del autor
     */
    public LinkedList<Book> findBooksByAuthor(String authorName) {
        LinkedList<Book> foundBooks = new LinkedList<>();
        for (Book book : books) {
            if (book.getAuthor().equals(authorName)) {
                foundBooks.add(book);
            }
        }
        return foundBooks;
    }
    
    /**
     * Obtiene todos los libros disponibles para préstamo
     * @return Lista enlazada con los libros disponibles
     */
    public LinkedList<Book> getAvailableBooks() {
        LinkedList<Book> availableBooks = new LinkedList<>();
        for (Book book : books) {
            if (book.isAvailable()) {
                availableBooks.add(book);
            }
        }
        return availableBooks;
    }
    
    /**
     * Obtiene todos los libros prestados
     * @return Lista enlazada con los libros prestados
     */
    public LinkedList<Book> getLoanedBooks() {
        LinkedList<Book> loanedBooks = new LinkedList<>();
        for (Book book : books) {
            if (!book.isAvailable()) {
                loanedBooks.add(book);
            }
        }
        return loanedBooks;
    }
    
    /**
     * Obtiene estadísticas de la biblioteca
     * @return String con las estadísticas
     */
    public String getStatistics() {
        int totalBooks = books.size();
        int availableBooks = 0;
        for (Book book : books) {
            if (book.isAvailable()) {
                availableBooks++;
            }
        }
        int loanedBooks = totalBooks - availableBooks;
        
        return String.format(
            "Estadísticas de la Biblioteca:\n" +
            "- Total de Libros: %d\n" +
            "- Libros Disponibles: %d\n" +
            "- Libros Prestados: %d\n",
            totalBooks, availableBooks, loanedBooks
        );
    }
    
    /**
     * Representación legible de la biblioteca
     * @return String con la información de la biblioteca
     */
    @Override
    public String toString() {
        return String.format("Biblioteca: %s - Total de Libros: %d", name, books.size());
    }
    
    /**
     * Registra un préstamo de un libro
     * @param isbn El ISBN del libro a prestar
     * @param userName El nombre del usuario que toma el préstamo
     * @return true si se registró exitosamente
     */
    public boolean registerLoan(String isbn, String userName) {
        Book book = findBookByIsbn(isbn);
        if (book != null && book.isAvailable()) {
            book.setAvailable(false);
            LoanOperation operation = new LoanOperation(isbn, userName, System.currentTimeMillis());
            loanHistory.push(operation);
            return true;
        }
        return false;
    }
    
    /**
     * Deshace el último préstamo registrado
     * @return true si se deshizo exitosamente
     */
    public boolean undoLastLoan() {
        if (loanHistory.isEmpty()) {
            return false;
        }
        LoanOperation lastOperation = loanHistory.pop();
        Book book = findBookByIsbn(lastOperation.getIsbn());
        if (book != null) {
            book.setAvailable(true);
            return true;
        }
        return false;
    }
    
    /**
     * Obtiene el último préstamo registrado
     * @return LoanOperation del último préstamo o null si no hay
     */
    public LoanOperation getLastLoan() {
        if (loanHistory.isEmpty()) {
            return null;
        }
        return loanHistory.peek();
    }
    
    /**
     * Obtiene el historial completo de préstamos
     * @return Stack con todas las operaciones de préstamo
     */
    public Stack<LoanOperation> getLoanHistory() {
        return loanHistory;
    }
    
    /**
     * Agrega un autor a la biblioteca
     * @param author El autor a agregar
     * @return true si se agregó exitosamente
     */
    public boolean addAuthor(Author author) {
        return authors.add(author);
    }
}
