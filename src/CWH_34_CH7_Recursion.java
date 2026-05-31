public class CWH_34_CH7_Recursion {
    static int factorial(int n) {
        if (n==0 || n==1) {
            return 1;
        } else {
            return n * factorial(n-1);
        }
    }

    static int factorial_iterative(int n) {
        if (n==0 || n==1) {
            return 1;
        } else {
            int product = 1;
            for (int i=1; i<=n; i++) {
                product *= i;
            }
            return product;
        }
    }

    static void fibonacci(int a, int b, int terms) {
        if (terms == 0) return;

        System.out.printf("%d ", a);
        if (terms == 1) return;

        fibonacci(b, a + b, terms - 1);
    }

    public static void main(String[] args) {
        int x = 0;
        System.out.println("The value of factorial n is: " + factorial(x));
        System.out.println("The value of factorial n is: " + factorial_iterative(x));

        fibonacci(0, 1, 10);
    }
}
