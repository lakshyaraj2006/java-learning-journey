import java.util.Scanner;

public class CWH_06_Exercise_01 {
    public static void main(String[] args) {
        System.out.println("CBSE Percentage Calculator: ");
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter marks in subject 1: ");
        int sub1 = sc.nextInt();
        System.out.println("Enter marks in subject 2: ");
        int sub2 = sc.nextInt();
        System.out.println("Enter marks in subject 3: ");
        int sub3 = sc.nextInt();
        System.out.println("Enter marks in subject 4: ");
        int sub4 = sc.nextInt();
        System.out.println("Enter marks in subject 5: ");
        int sub5 = sc.nextInt();

        double total = sub1 + sub2 + sub3 + sub4 + sub5;
        double avg = total / 500;
        double percentage = avg * 100;

        System.out.print("Percentage of marks scored: ");
        System.out.println(percentage);
    }
}
