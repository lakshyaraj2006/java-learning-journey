import java.util.Scanner;

public class CWH_19_CH4_PS {
    public static void main(String[] args) {
        // Problem 1
//        int a = 11;
//        if (a = 11) {
//            System.out.println("I am 11");
//        } else {
//            System.out.println("I am not 11");
//        }

        // Problem 2
//        byte m1, m2, m3;
//        Scanner sc = new Scanner(System.in);
//        System.out.println("Enter your marks in Physics: ");
//        m1 = sc.nextByte();
//
//        System.out.println("Enter your marks in Chemistry: ");
//        m2 = sc.nextByte();
//
//        System.out.println("Enter your marks in Mathematics: ");
//        m3 = sc.nextByte();
//
//        float avg = (m1 + m2 + m3)/3.0f;
//        System.out.println("Your overall percentage is: " + avg);
//        if (avg >= 40 && m1 >= 33 && m2 >= 33 && m3>= 33) {
//            System.out.println("Congratulations, You have been promoted");
//        } else {
//            System.out.println("Sorry, You have not been promoted! Please try again");
//        }

        // Problem 3
//        float tax = 0;
//        Scanner sc = new Scanner(System.in);
//        System.out.println("Enter your income in lakhs per annum: ");
//        float income = sc.nextFloat();
//        if (income < 2.5) {
//            tax = tax + 0;
//        } else if (income >= 2.5f && income <= 5.0f) {
//            tax = tax + (0.05f * (income - 2.5f));
//        } else if (income > 5.0f && income <= 10.0f) {
//            tax = tax + (0.05f * (5.0f - 2.5f));
//            tax = tax + (0.2f * (income - 5.0f));
//        } else {
//            tax = tax + (0.05f * (5.0f - 2.5f));
//            tax = tax + (0.2f * (10.0f - 5.0f));
//            tax = tax + (0.3f * (income - 10.0f));
//        }
//        System.out.println("The tax paid by the employee is: " + tax);

        // Problem 4
//        Scanner sc = new Scanner(System.in);
//        int day = sc.nextInt();
//        switch (day) {
//            case 1 -> System.out.println("Monday");
//            case 2 -> System.out.println("Tuesday");
//            case 3 -> System.out.println("Wednesday");
//            case 4 -> System.out.println("Thursday");
//            case 5 -> System.out.println("Friday");
//            case 6 -> System.out.println("Saturday");
//            case 7 -> System.out.println("Sunday");
//            default -> System.out.println("Invalid day number");
//        }

        // Problem 5
//        System.out.println("Enter the year: ");
//        Scanner sc = new Scanner(System.in);
//        int year = sc.nextInt();
//
//        if ((year % 4 == 0 || year % 100 != 0) || year % 400 == 0) {
//            System.out.println("The year is a leap year!");
//        } else {
//            System.out.println("The year is not a leap year!");
//        }

        // Problem 6
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter website url: ");
        String url = sc.nextLine();
        url = url.trim().toLowerCase();

        if (url.endsWith(".com")) {
            System.out.println("Commercial Website");
        } else if (url.endsWith(".org")) {
            System.out.println("Organisation Website");
        } else if (url.endsWith(".in")) {
            System.out.println("Indian Website");
        }
    }
}
