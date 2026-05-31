import java.math.BigInteger;
import java.util.Scanner;

public class CWH_25_CH5_PS {
    public static void main(String[] args) {
//        Problem 1
//        for (int i=4; i>0; i--) {
//            for (int j=0; j<i; j++) {
//                System.out.print("* ");
//            }
//            System.out.println();
//        }

//        Problem 2
//        System.out.print("Enter the value of n: ");
//        Scanner sc = new Scanner(System.in);
//        int n = sc.nextInt();
//        int sum = 0;
//        int i = 0;
//        while (i<=n){
//            sum += i;
//            i+=2;
//        }
//        System.out.printf("The sum of the even numbers till %d is %d", n, sum);

//        Problem 3
//      System.out.print("Enter the value of n: ");
//      Scanner sc = new Scanner(System.in);
//      int n = sc.nextInt();
//
//      System.out.printf("Multiplication table of %d:\n", n);
//      for (int i=1; i<=10; i++) {
//          System.out.printf("%d x %d = %d\n", n, i, n*i);
//      }

//        Problem4
//        System.out.printf("Multiplication table of %d in reverse order:\n", 10);
//        for (int i=10; i>=1; i--) {
//            System.out.printf("%d x %d = %d\n", 10, i, 10*i);
//        }

//        Problem 5
//        System.out.print("Enter the value of n: ");
//        Scanner sc = new Scanner(System.in);
//        int n = sc.nextInt();
//        BigInteger f = BigInteger.ONE;
//        if (n < 0) {
//            System.out.println("Factorial of negative numbers is not defined!");
//        } else if (n == 0) {
//            System.out.println("Factorial of 0 is 1.");
//        } else {
//            for (int i=1; i<=n; i++) {
//                f = f.multiply(BigInteger.valueOf(i));
//            }
//            System.out.printf("%d! = %s", n, f);
//        }

//        Problem 6
//        System.out.print("Enter the value of n: ");
//        Scanner sc = new Scanner(System.in);
//        int n = sc.nextInt();
//        BigInteger f = BigInteger.ONE;
//        if (n < 0) {
//            System.out.println("Factorial of negative numbers is not defined!");
//        } else if (n == 0) {
//            System.out.println("Factorial of 0 is 1.");
//        } else {
//            int i = 1;
//            while (i <= n) {
//                f = f.multiply(BigInteger.valueOf(i));
//                i++;
//            }
//            System.out.printf("%d! = %s", n, f);
//        }

//        Problem 7
//        int i = 4;
//        while (i > 0){
//            int j = 0;
//            while (j < i){
//                System.out.print("* ");
//                j++;
//            }
//            System.out.println();
//            i--;
//        }

//        Problem 8
//        True

//        Problem 9
//        int sum = 0;
//        for (int i=1; i<=10; i++) {
//            sum = sum + (8*i);
//        }
//        OR
//        sum = sum + (12*((10*11)/2));
//        System.out.printf("Sum = %d", sum);

//        Problem 10
//        At least once

//        Problem 11
        System.out.print("Enter the value of n: ");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int sum = 0;
        for (int i=0; i<=n; i+=2) {
            sum += i;
        }
        System.out.printf("The sum of the even numbers till %d is %d", n, sum);
    }
}
