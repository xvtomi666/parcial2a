
public class LoanOperation {
    private String isbn;
    private String userName;
    private long loanDate;

    /**
     * Constructor para crear una operación de préstamo
     * @param isbn El ISBN del libro prestado
     * @param userName El nombre del usuario que toma el préstamo
     * @param loanDate La fecha del préstamo en milisegundos
     */
    public LoanOperation(String isbn, String userName, long loanDate) {
        this.isbn = isbn;
        this.userName = userName;
        this.loanDate = loanDate;
    }

    // Getters
    public String getIsbn() {
        return isbn;
    }

    public String getUserName() {
        return userName;
    }

    public long getLoanDate() {
        return loanDate;
    }

    @Override
    public String toString() {
        return String.format("LoanOperation{isbn='%s', userName='%s', loanDate=%d}", isbn, userName, loanDate);
    }
}