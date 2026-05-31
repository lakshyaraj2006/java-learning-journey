public class CWH_35_CH7_PS {
//    Problem 1
    static void multiplicationTable(int n) {
        for (int i=1; i<=10; i++) {
            System.out.printf("%d x %d = %d\n", n, i, n*i);
        }
    }

//    Problem 2
    static void pattern_1_iterative() {
        for (int i=0; i<4; i++) {
            for (int j=0; j<i+1; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

//    Problem 3
    static void sum_n_natural_recur(int n, int sum) {
        if (n == 0) {
            System.out.printf("Sum = %d", sum);
            return;
        } else {
            sum_n_natural_recur(n-1, sum+n);
        }
    }

//    Problem 4
    static void pattern_2_iterative() {
        for (int i=4; i>0; i--) {
            for (int j=0; j<i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

//    Problem 5
    static void nth_fibonacci_recur(int a, int b, int terms) {
        if (terms == 1) {
            System.out.printf("Nth Fibonacci term is: %d", a);
            return;
        } else {
            nth_fibonacci_recur(b, a + b, terms - 1);
        }
    }

//    Problem 6
    static void avg_set_of_nos(int ...arr) {
        int sum = 0;
        for (int item: arr) {
            sum += item;
        }
        float avg = (float) sum / arr.length;
        System.out.printf("Average = %f", avg);
    }

//    Problem 7
    static void pattern_2_recur(int n) {
        if (n == 0) return;

        for (int i = 0; i<n; i++) {
            System.out.print("* ");
        }
        System.out.println();

        pattern_2_recur(n-1);
    }

//    Problem 8
    static void pattern_1_recur(int n) {
        if (n == 4) return;

        for (int i = 0; i<n+1; i++) {
            System.out.print("* ");
        }
        System.out.println();

        pattern_1_recur(n+1);
    }

//    Problem 9
    static void c_to_f(float c) {
        float f = (c * 1.8f) + 32.0f;
        System.out.printf("%f degree C = %f degree F", c, f);
    }

//    Problem 10
    static void sum_n_natural_iter(int n) {
        int sum = 0;
        for (int i=1; i<=n; i++) {
            sum += i;
        }
        System.out.printf("Sum = %d", sum);
    }

    public static void main(String[] args) {
//        int n = 49;
//        multiplicationTable(n);

//        pattern_1_iterative();

//        sum_n_natural_recur(5, 0);

//        pattern_2_iterative();

//        nth_fibonacci_recur(0, 1, 5);

//        avg_set_of_nos(1, 2, 3, 4, 5, 6);

//        pattern_2_recur(4);

//        pattern_1_recur(0);

//        c_to_f(32);

        sum_n_natural_iter(5);
    }
}
