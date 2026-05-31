import java.util.Scanner;

public class CWH_23_CH5_For_Loop {
    public static void main(String[] args) {
//        for (int i=1; i<=10; i++) {
//            System.out.println(i);
//        }

//        Print first n odd numbers
//        System.out.print("Enter the value of n: ");
//        Scanner sc = new Scanner(System.in);
//        int n = sc.nextInt();
//
//        System.out.printf("The first %d odd numbers are: ", n);
//        for (int i=1; i<=n; i+=2) {
//            System.out.print(i + " ");
//        }

//        for (int i=5; i>0; i--) {
//            System.out.println(i);
//        }

//        Print first n natural numbers in reverse order
        System.out.print("Enter the value of n: ");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        System.out.printf("The first %d natural numbers are: ", n);
        for (int i=n; i>0; i--) {
            System.out.print(i + " ");
        }
    }
}
