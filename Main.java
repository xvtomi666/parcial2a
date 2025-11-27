import java.util.LinkedList;
import java.util.Stack;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== SISTEMA DE GESTION DE BIBLIOTECA ===\n");
        
        // Crear una biblioteca
        Library library = new Library("Biblioteca Central", new LinkedList<>(), false);
        
        // Crear libros
        Book book1 = new Book("El Quijote", "978-84-376-0494-7", "Miguel de Cervantes", 1605);
        Book book2 = new Book("Cien años de soledad", "978-84-376-0495-4", "Gabriel García Márquez", 1967);
        Book book3 = new Book("1984", "978-84-376-0496-1", "George Orwell", 1949);
        Book book4 = new Book("El amor en los tiempos del colera", "978-84-376-0497-8", "Gabriel García Márquez", 1985);
        
        // Crear autores
        Author author1 = new Author("Miguel de Cervantes", "Español", 1547);
        Author author2 = new Author("Gabriel García Márquez", "Colombiano", 1927);
        Author author3 = new Author("George Orwell", "Britanico", 1903);
        
        // Agregar libros a la biblioteca
        System.out.println("AGREGANDO LIBROS:");
        library.addBook(book1);
        library.addBook(book2);
        library.addBook(book3);
        library.addBook(book4);
        System.out.println("Se han agregado 4 libros correctamente\n");
        
        // Agregar autores
        System.out.println("AGREGANDO AUTORES:");
        library.addAuthor(author1);
        library.addAuthor(author2);
        library.addAuthor(author3);
        System.out.println("Se han agregado 3 autores correctamente\n");
        
        // Mostrar informacion
        System.out.println("INFORMACION DE LA BIBLIOTECA:");
        System.out.println(library);
        System.out.println(library.getStatistics());
        
        // Busqueda por titulo
        System.out.println("\nBUSQUEDA POR TITULO (contiene 'amor'):");
        LinkedList<Book> searchResults = library.findBookByDescription("amor");
        for (Book book : searchResults) {
            System.out.println("  - " + book);
        }
        
        // Busqueda por autor
        System.out.println("\nBUSQUEDA POR AUTOR ('García Márquez'):");
        LinkedList<Book> authorBooks = library.findBooksByAuthor("García Márquez");
        for (Book book : authorBooks) {
            System.out.println("  - " + book);
        }
        
        // Busqueda por ISBN
        System.out.println("\nBUSQUEDA POR ISBN ('978-84-376-0494-7'):");
        Book foundBook = library.findBookByIsbn("978-84-376-0494-7");
        if (foundBook != null) {
            System.out.println("  - " + foundBook);
        }
        
        // OPERACIONES DE PRESTAMO
        System.out.println("\n\n=== OPERACIONES DE PRESTAMO ===");
        
        // Registrar prestamos
        System.out.println("\nREGISTRANDO PRESTAMOS:");
        if (library.registerLoan("978-84-376-0494-7", "Juan Perez")) {
            System.out.println("Se ha registrado prestamo para Juan Perez");
        }
        
        if (library.registerLoan("978-84-376-0495-4", "Maria Garcia")) {
            System.out.println("Se ha registrado prestamo para Maria Garcia");
        }
        
        if (library.registerLoan("978-84-376-0496-1", "Carlos Lopez")) {
            System.out.println("Se ha registrado prestamo para Carlos Lopez");
        }
        
        // Ver ultimo prestamo
        System.out.println("\nULTIMO PRESTAMO REGISTRADO:");
        LoanOperation lastLoan = library.getLastLoan();
        if (lastLoan != null) {
            System.out.println("  " + lastLoan);
        }
        
        // Mostrar libros disponibles y prestados
        System.out.println("\nLIBROS DISPONIBLES:");
        LinkedList<Book> available = library.getAvailableBooks();
        for (Book book : available) {
            System.out.println("  - " + book);
        }
        
        System.out.println("\nLIBROS PRESTADOS:");
        LinkedList<Book> loaned = library.getLoanedBooks();
        for (Book book : loaned) {
            System.out.println("  - " + book);
        }
        
        // Historial de prestamos
        System.out.println("\nHISTORIAL COMPLETO DE PRESTAMOS:");
        Stack<LoanOperation> history = library.getLoanHistory();
        int count = 1;
        for (LoanOperation op : history) {
            System.out.println("  " + count + ". " + op);
            count++;
        }
        
        // Deshacer ultimo prestamo
        System.out.println("\nDESHACIENDO ULTIMO PRESTAMO:");
        if (library.undoLastLoan()) {
            System.out.println("Se ha deshecho el ultimo prestamo exitosamente");
            LoanOperation newLast = library.getLastLoan();
            if (newLast != null) {
                System.out.println("  Nuevo ultimo prestamo: " + newLast);
            }
        }
        
        // Mostrar estadisticas finales
        System.out.println("\nESTADISTICAS FINALES:");
        System.out.println(library.getStatistics());
        
        System.out.println("\nDemostracion completada.");
    }
}