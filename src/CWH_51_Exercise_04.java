import java.util.Objects;
import java.util.Scanner;

class Library {
    private String[] availableBooks = {
            "Cengage Physics Mechanics Part 1",
            "Cengage Physics Mechanics Part 2",
            "Cengage Physics Electricity and Magnetism",
            "Cengage Physics Waves and Thermodynamics",
            "Cengage Physics Optics and Modern Physics",

            "Cengage Mathematics Algebra",
            "Cengage Mathematics Trigonometry",
            "Cengage Mathematics Coordinate Geometry",
            "Cengage Mathematics Calculus",
            "Cengage Mathematics Vectors and 3D Geometry",

            "Cengage Chemistry Physical Chemistry Part 1",
            "Cengage Chemistry Physical Chemistry Part 2",
            "Cengage Chemistry Organic Chemistry Part 1",
            "Cengage Chemistry Organic Chemistry Part 2",
            "Cengage Chemistry Inorganic Chemistry Part 1",
            "Cengage Chemistry Inorganic Chemistry Part 2"
    };

    private String[] issuedBooks = new String[availableBooks.length];

    public void issueBook(String bookName) {
        for(int i=0; i < availableBooks.length; i++) {
            if (availableBooks[i].equalsIgnoreCase(bookName)) {
                issuedBooks[i] = availableBooks[i];
                availableBooks[i] = "";
                System.out.println("Book issued successfully.");
                return;
            }
        }
        System.out.println("Book not available.");
    }

    public void returnBook(String bookName) {
        for(int i=0; i < issuedBooks.length; i++) {
            if (issuedBooks[i] != null && issuedBooks[i].equalsIgnoreCase(bookName)) {
                availableBooks[i] = issuedBooks[i];
                issuedBooks[i] = null;
                System.out.println("Book returned successfully.");
                return;
            }
        }
        System.out.println("This book was not issued.");
    }

    public void showAvailableBooks() {
        for(int i=0; i < availableBooks.length; i++) {
            if (Objects.equals(availableBooks[i], "")) continue;
            System.out.println(i+1 + ". " + availableBooks[i]);
        }
    }
}

public class CWH_51_Exercise_04 {
    public static void main(String[] args) {
        Library library = new Library();

        System.out.println("Welcome to Harry Potter Library!");
        System.out.println("Menu: ");
        System.out.println("1. Show available books");
        System.out.println("2. Borrow a book");
        System.out.println("3. Return a book");
        System.out.println("4. Exit library");

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.print("Enter option: ");
            int option = sc.nextInt();
            sc.nextLine();

            if (option == 1) {
                library.showAvailableBooks();
            } else if (option == 2) {
                System.out.print("Enter book name to issue: ");
                String bookName = sc.nextLine();

                library.issueBook(bookName);
            } else if (option == 3) {
                System.out.print("Enter book name to return: ");
                String bookName = sc.nextLine();

                library.returnBook(bookName);
            } else if (option == 4) {
                System.out.println("Thanks for visiting the library!");
                break;
            } else {
                System.out.println("Please enter a valid option!");
            }
        }

    }
}
