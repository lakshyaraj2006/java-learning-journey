import java.util.Scanner;

public class CWH_29_CH6_PS {
    public static void main(String[] args) {
//        Problem 1
//        float[] arr = {3.4f, 8.57f, 9.4f, 8.8f, 6.8f};
//        float sum = 0f;
//
//        for (int i=0; i<arr.length; i++) {
//            sum += arr[i];
//        }
//        System.out.printf("The sum of elements in the array is %f.", sum);

//        Problem 2
//        int[] arr = {2, 4, 5, 8, 11, 20};
//        System.out.print("Enter the number: ");
//        Scanner sc = new Scanner(System.in);
//        int n = sc.nextInt();
//        boolean flag = false;
//
//        for (int item: arr) {
//            if (item == n) {
//                flag = true;
//                break;
//            }
//        }
//
//        if (flag) {
//            System.out.println("The number is present in the array!");
//        } else {
//            System.out.println("The number is not present in the array!");
//        }

//        Problem 3
//        int[] marks = {98, 23, 49, 50, 68};
//        int sum = 0;
//
//        for (int item: marks) {
//            sum += item;
//        }
//        double average = (double) sum / 5d;
//        System.out.println("Average of the marks is " + average);

//        Problem 4
//        int[][] a = {{2, 3, 0}, {4, 5, 5}};
//        int[][] b = {{4, 8, 0}, {10, -1, -2}};
//        int[][] result = new int[2][3];
//
//        if (a.length == b.length && a[0].length == b[0].length) {
//            for (int i=0; i<a.length; i++) {
//                for (int j=0; j<a[i].length; j++) {
//                    result[i][j] = a[i][j] + b[i][j];
//                }
//            }
//
//            for (int i=0; i<result.length; i++) {
//                for (int j=0; j<result[i].length; j++) {
//                    System.out.printf("%d ", result[i][j]);
//                }
//                System.out.println();
//            }
//        } else {
//            System.out.println("Addition is not possible for two matrices of unequal dimensions!");
//        }

//        Problem 5
//        int[] a = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
//        int i = 0;
//        int j = a.length - 1;
//
//        while (i < j) {
//            int temp = a[i];
//            a[i] = a[j];
//            a[j] = temp;
//
//            i++; j--;
//        }
//
//        for (int item: a) {
//            System.out.printf("%d ", item);
//        }

//        Problem 6
//        int[] a = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
//        int mx = Integer.MIN_VALUE;
//
//        for (int item: a) {
//            if (item > mx) {
//                mx = item;
//            }
//        }
//        System.out.printf("The maximum value in the array is %d", mx);

//        Problem 7
//        int[] a = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
//        int mn = Integer.MAX_VALUE;
//
//        for (int item: a) {
//            if (item < mn) {
//                mn = item;
//            }
//        }
//        System.out.printf("The minimum value in the array is %d", mn);

//        Problem 8
        int[] a = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        boolean isSorted = true;

        for (int i=0; i<a.length-1; i++) {
            if (a[i] > a[i+1]) {
                isSorted = false;
                break;
            }
        }

        System.out.println(isSorted ? "The array is sorted" : "The array is not sorted");
    }
}
