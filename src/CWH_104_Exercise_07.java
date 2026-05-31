import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Scanner;

class User {
    private static final ArrayList<User> users = new ArrayList<>();
    private final String name;

    public User(String name) {
        if (findUser(name) != null) {
            throw new IllegalArgumentException("User already exists!");
        }

        this.name = name;
        users.add(this);
    }

    public String getName() {
        return name;
    }

    public static User findUser(String name) {
        for (User user : users) {
            if (user.name.equalsIgnoreCase(name)) {
                return user;
            }
        }
        return null;
    }
}

class Book {
    private final String name;
    private final String author;
    private User issuedTo;
    private boolean issued;
    private LocalDateTime issuedOn;

    public Book(String name, String author) {
        this.name = name;
        this.author = author;
    }

    public String getName() {
        return name;
    }

    public String getAuthor() {
        return author;
    }

    public User getIssuedTo() {
        return issuedTo;
    }

    public boolean isIssued() {
        return issued;
    }

    public LocalDateTime getIssuedOn() {
        return issuedOn;
    }

    public void issue(User user) {
        issued = true;
        issuedTo = user;
        issuedOn = LocalDateTime.now();
    }

    public void returnBook() {
        issued = false;
        issuedTo = null;
        issuedOn = null;
    }
}

class LMS {
    private final ArrayList<Book> books = new ArrayList<>();

    public Book findBook(String name) {
        for (Book book : books) {
            if (book.getName().equalsIgnoreCase(name)) {
                return book;
            }
        }
        return null;
    }

    public boolean addBook(Book book) {
        if (findBook(book.getName()) != null) {
            return false;
        }

        books.add(book);
        return true;
    }

    public boolean issueBook(String bookName, String userName) {
        Book book = findBook(bookName);

        if (book == null) {
            System.out.println("Error: Book not found!");
            return false;
        }

        User user = User.findUser(userName);

        if (user == null) {
            System.out.println("Error: User not registered!");
            return false;
        }

        if (book.isIssued()) {
            System.out.println("Error: Book is already issued!");
            return false;
        }

        book.issue(user);
        return true;
    }

    public boolean returnBook(String bookName) {
        Book book = findBook(bookName);

        if (book == null) {
            System.out.println("Error: Book not found!");
            return false;
        }

        if (!book.isIssued()) {
            System.out.println("Error: Book was not issued!");
            return false;
        }

        book.returnBook();
        return true;
    }

    public void showBooks() {
        if (books.isEmpty()) {
            System.out.println("No books available.\n");
            return;
        }

        System.out.println("\n===== BOOKS =====");

        for (Book book : books) {
            System.out.println("Name   : " + book.getName());
            System.out.println("Author : " + book.getAuthor());

            if (book.isIssued()) {
                System.out.println("Status : Issued");
                System.out.println("Issued To : " + book.getIssuedTo().getName());
                System.out.println("Issued On : " + book.getIssuedOn());
            } else {
                System.out.println("Status : Available");
            }

            System.out.println("---------------------------");
        }

        System.out.println();
    }
}

public class CWH_104_Exercise_07 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        LMS lms = new LMS();

        while (true) {

            System.out.println("""
                    1. Register User
                    2. Add Book
                    3. Issue Book
                    4. Return Book
                    5. Show Books
                    6. Exit
                    """);

            System.out.print("Enter choice: ");

            int choice;

            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input!\n");
                continue;
            }

            switch (choice) {

                case 1 -> {
                    System.out.print("Enter user name: ");
                    String name = sc.nextLine();

                    try {
                        new User(name);
                        System.out.println("Success: User registered!\n");
                    } catch (IllegalArgumentException e) {
                        System.out.println("Error: " + e.getMessage() + "\n");
                    }
                }

                case 2 -> {
                    System.out.print("Enter book name: ");
                    String bookName = sc.nextLine();

                    System.out.print("Enter author name: ");
                    String author = sc.nextLine();

                    if (lms.addBook(new Book(bookName, author))) {
                        System.out.println("Success: Book added!\n");
                    } else {
                        System.out.println("Error: Book already exists!\n");
                    }
                }

                case 3 -> {
                    System.out.print("Book name: ");
                    String bookName = sc.nextLine();

                    System.out.print("User name: ");
                    String userName = sc.nextLine();

                    if (lms.issueBook(bookName, userName)) {
                        System.out.println("Success: Book issued!\n");
                    }
                }

                case 4 -> {
                    System.out.print("Book name: ");
                    String bookName = sc.nextLine();

                    if (lms.returnBook(bookName)) {
                        System.out.println("Success: Book returned!\n");
                    }
                }

                case 5 -> lms.showBooks();

                case 6 -> {
                    System.out.println("Thanks for using the library!");
                    sc.close();
                    return;
                }

                default -> System.out.println("Invalid choice!\n");
            }
        }
    }
}