import java.io.*;
import java.util.*;

/**
 * Core class that manages books, members and transactions.
 * Data is persisted using plain file handling (BufferedReader / BufferedWriter)
 * instead of a database, so the whole project runs standalone with no JDBC
 * or external database setup required.
 */
public class Library {

    private static final String DATA_DIR = "data";
    private static final String BOOKS_FILE = DATA_DIR + File.separator + "books.txt";
    private static final String MEMBERS_FILE = DATA_DIR + File.separator + "members.txt";
    private static final String TRANSACTIONS_FILE = DATA_DIR + File.separator + "transactions.txt";

    private Map<String, Book> books = new LinkedHashMap<>();
    private Map<String, Member> members = new LinkedHashMap<>();

    public Library() {
        new File(DATA_DIR).mkdirs();
        loadBooks();
        loadMembers();
    }

    // ---------- Book operations ----------

    public void addBook(String id, String title, String author) {
        if (books.containsKey(id)) {
            System.out.println("A book with ID " + id + " already exists.");
            return;
        }
        books.put(id, new Book(id, title, author, false, ""));
        saveBooks();
        System.out.println("Book added successfully.");
    }

    public void listBooks() {
        if (books.isEmpty()) {
            System.out.println("No books in the library yet.");
            return;
        }
        System.out.printf("%-8s %-30s %-20s %s%n", "ID", "Title", "Author", "Status");
        for (Book b : books.values()) {
            System.out.println(b);
        }
    }

    public void searchBook(String keyword) {
        boolean found = false;
        for (Book b : books.values()) {
            if (b.getTitle().toLowerCase().contains(keyword.toLowerCase())
                    || b.getAuthor().toLowerCase().contains(keyword.toLowerCase())) {
                System.out.println(b);
                found = true;
            }
        }
        if (!found) System.out.println("No matching books found.");
    }

    // ---------- Member operations ----------

    public void addMember(String id, String name, String email) {
        if (members.containsKey(id)) {
            System.out.println("A member with ID " + id + " already exists.");
            return;
        }
        members.put(id, new Member(id, name, email));
        saveMembers();
        System.out.println("Member registered successfully.");
    }

    public void listMembers() {
        if (members.isEmpty()) {
            System.out.println("No members registered yet.");
            return;
        }
        System.out.printf("%-8s %-20s %s%n", "ID", "Name", "Email");
        for (Member m : members.values()) {
            System.out.println(m);
        }
    }

    // ---------- Issue / Return operations ----------

    public void issueBook(String bookId, String memberId) {
        Book book = books.get(bookId);
        Member member = members.get(memberId);

        if (book == null) {
            System.out.println("No book found with ID " + bookId);
            return;
        }
        if (member == null) {
            System.out.println("No member found with ID " + memberId);
            return;
        }
        if (book.isIssued()) {
            System.out.println("This book is already issued to member " + book.getIssuedTo());
            return;
        }

        book.markIssued(memberId);
        saveBooks();
        logTransaction("ISSUE", bookId, memberId);
        System.out.println("Book \"" + book.getTitle() + "\" issued to " + member.getName());
    }

    public void returnBook(String bookId) {
        Book book = books.get(bookId);
        if (book == null) {
            System.out.println("No book found with ID " + bookId);
            return;
        }
        if (!book.isIssued()) {
            System.out.println("This book is not currently issued.");
            return;
        }

        String memberId = book.getIssuedTo();
        book.markReturned();
        saveBooks();
        logTransaction("RETURN", bookId, memberId);
        System.out.println("Book \"" + book.getTitle() + "\" has been returned.");
    }

    // ---------- File handling ----------

    private void loadBooks() {
        File file = new File(BOOKS_FILE);
        if (!file.exists()) return;
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                Book b = Book.fromFileLine(line);
                books.put(b.getBookId(), b);
            }
        } catch (IOException e) {
            System.out.println("Could not load books: " + e.getMessage());
        }
    }

    private void saveBooks() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(BOOKS_FILE))) {
            for (Book b : books.values()) {
                writer.write(b.toFileLine());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Could not save books: " + e.getMessage());
        }
    }

    private void loadMembers() {
        File file = new File(MEMBERS_FILE);
        if (!file.exists()) return;
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                Member m = Member.fromFileLine(line);
                members.put(m.getMemberId(), m);
            }
        } catch (IOException e) {
            System.out.println("Could not load members: " + e.getMessage());
        }
    }

    private void saveMembers() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(MEMBERS_FILE))) {
            for (Member m : members.values()) {
                writer.write(m.toFileLine());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Could not save members: " + e.getMessage());
        }
    }

    private void logTransaction(String type, String bookId, String memberId) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(TRANSACTIONS_FILE, true))) {
            writer.write(type + "|" + bookId + "|" + memberId + "|" + new Date());
            writer.newLine();
        } catch (IOException e) {
            System.out.println("Could not log transaction: " + e.getMessage());
        }
    }
}
