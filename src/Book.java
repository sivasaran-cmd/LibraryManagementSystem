/**
 * Represents a single book record in the library.
 */
public class Book {
    private String bookId;
    private String title;
    private String author;
    private boolean issued;
    private String issuedTo; // member id, empty if not issued

    public Book(String bookId, String title, String author, boolean issued, String issuedTo) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.issued = issued;
        this.issuedTo = issuedTo;
    }

    public String getBookId() { return bookId; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public boolean isIssued() { return issued; }
    public String getIssuedTo() { return issuedTo; }

    public void markIssued(String memberId) {
        this.issued = true;
        this.issuedTo = memberId;
    }

    public void markReturned() {
        this.issued = false;
        this.issuedTo = "";
    }

    /** Serializes this book into a single pipe-delimited line for file storage. */
    public String toFileLine() {
        return bookId + "|" + title + "|" + author + "|" + issued + "|" + issuedTo;
    }

    /** Rebuilds a Book from a pipe-delimited line read from file. */
    public static Book fromFileLine(String line) {
        String[] parts = line.split("\\|", -1);
        String id = parts[0];
        String title = parts[1];
        String author = parts[2];
        boolean issued = Boolean.parseBoolean(parts[3]);
        String issuedTo = parts.length > 4 ? parts[4] : "";
        return new Book(id, title, author, issued, issuedTo);
    }

    @Override
    public String toString() {
        String status = issued ? ("Issued to " + issuedTo) : "Available";
        return String.format("%-8s %-30s %-20s %s", bookId, title, author, status);
    }
}
