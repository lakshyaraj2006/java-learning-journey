import java.util.Scanner;

public class CWH_22_CH5_Do_While {
    public static void main(String[] args) {
//        int a = 10;
//        while (a < 5) {
//            System.out.println(a);
//            a++;
//        }

//        int b = 0;
//        do {
//            System.out.println(b);
//            b++;
//        } while (b<5);

        System.out.print("Enter the value of n: ");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        System.out.printf("The first %d natural numbers are: ", n);
        int i = 1;

        do {
            System.out.print(i + " ");
            i++;
        } while (i<=n);
    }
}
