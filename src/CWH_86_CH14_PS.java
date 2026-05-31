import java.util.Scanner;

class MaxTriesException extends Exception {
    public MaxTriesException(String message) {
        super(message);
    }
}

public class CWH_86_CH14_PS {
    public static void problem_5() throws MaxTriesException {
        boolean flag = true;
        int[] marks = new int[3];
        marks[0] = 7;
        marks[1] = 56;
        marks[2] = 6;
        Scanner sc = new Scanner(System.in);
        int index;
        int i = 0;
        while (flag && i < 5) {
            try {
                System.out.println("Enter the value of index:");
                index = sc.nextInt();
                System.out.println("The value of marks[index] is: " + marks[index]);
                break;
            } catch (Exception e) {
                System.out.println("Invalid index");
                i++;
            }
        }

        if (i >= 5) {
            throw new MaxTriesException("You have exceeded the number of tries!");
        }
    }
    public static void main(String[] args) {
//        Problem 1
//        Syntax Error - int a = 7

        int age = 78;
        int year_born = 2000-78; // Logical Error

//        System.out.println(6/0);

//        Problem 2
//        try {
////            System.out.println(6/0);
//            Thread.sleep(-1);
//        } catch (ArithmeticException e) {
//            System.out.println("HaHa");
//        } catch (IllegalArgumentException e) {
//            System.out.println("HeHe");
//        } catch (Exception e) {
//            System.out.println(e);
//        }

//        Problem 3


//        Problem 5
        try {
            problem_5();
        } catch (MaxTriesException e) {
            System.out.println(e);
        }
    }
}
