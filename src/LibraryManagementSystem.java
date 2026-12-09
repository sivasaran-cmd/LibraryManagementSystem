import java.util.Scanner;

/**
 * Entry point for the Library Management System.
 * A menu-driven console application built with Core Java and OOP principles.
 */
public class LibraryManagementSystem {

    public static void main(String[] args) {
        Library library = new Library();
        Scanner sc = new Scanner(System.in);
        boolean running = true;

        System.out.println("=== Library Management System ===");

        while (running) {
            printMenu();
            String choice = sc.nextLine().trim();

            switch (choice) {
                case "1":
                    System.out.print("Book ID: ");
                    String bId = sc.nextLine().trim();
                    System.out.print("Title: ");
                    String title = sc.nextLine().trim();
                    System.out.print("Author: ");
                    String author = sc.nextLine().trim();
                    library.addBook(bId, title, author);
                    break;

                case "2":
                    library.listBooks();
                    break;

                case "3":
                    System.out.print("Member ID: ");
                    String mId = sc.nextLine().trim();
                    System.out.print("Name: ");
                    String name = sc.nextLine().trim();
                    System.out.print("Email: ");
                    String email = sc.nextLine().trim();
                    library.addMember(mId, name, email);
                    break;

                case "4":
                    library.listMembers();
                    break;

                case "5":
                    System.out.print("Book ID to issue: ");
                    String issueBookId = sc.nextLine().trim();
                    System.out.print("Member ID: ");
                    String issueMemberId = sc.nextLine().trim();
                    library.issueBook(issueBookId, issueMemberId);
                    break;

                case "6":
                    System.out.print("Book ID to return: ");
                    String returnBookId = sc.nextLine().trim();
                    library.returnBook(returnBookId);
                    break;

                case "7":
                    System.out.print("Search keyword (title/author): ");
                    String keyword = sc.nextLine().trim();
                    library.searchBook(keyword);
                    break;

                case "0":
                    running = false;
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice, please try again.");
            }
        }

        sc.close();
    }

    private static void printMenu() {
        System.out.println("\n1. Add Book");
        System.out.println("2. View All Books");
        System.out.println("3. Register Member");
        System.out.println("4. View All Members");
        System.out.println("5. Issue Book");
        System.out.println("6. Return Book");
        System.out.println("7. Search Book");
        System.out.println("0. Exit");
        System.out.print("Choose an option: ");
    }
}
