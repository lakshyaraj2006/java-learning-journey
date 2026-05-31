import java.util.Scanner;

class InvalidInputException extends Exception {
    public InvalidInputException(String message) {
        super(message);
    }
}

class CannotDivideByZeroException extends Exception {
    public CannotDivideByZeroException(String message) {
        super(message);
    }
}

class MaxInputException extends Exception {
    public MaxInputException(String message) {
        super(message);
    }
}

class MaxMultiplierReachedException extends Exception {
    public MaxMultiplierReachedException(String message) {
        super(message);
    }
}

class CustomCalculator {
    private int a;
    private int b;

    public CustomCalculator() {};

    public CustomCalculator(int a, int b) throws MaxInputException {
        if (a > 100000 || b > 100000) {
            throw new MaxInputException("Input size should be smaller than 100000");
        }
        this.a = a;
        this.b = b;
    };

    public int evaluate(char op) throws InvalidInputException, MaxMultiplierReachedException, CannotDivideByZeroException  {
        switch (op) {
            case '+':
                return this.a + this.b;
            case '-':
                return this.a - this.b;
            case '*':
                if (this.a > 7000) throw new MaxMultiplierReachedException("Multiplier should be less then 7000");
                return this.a * this.b;
            case '/':
                if (this.b == 0) throw new CannotDivideByZeroException("Divisor must not be 0");
                return this.a / this.b;
            default:
                throw new InvalidInputException("Invalid operator: " + op);
        }
    }
}

public class CWH_87_Exercise_06 {
    public static void main(String[] args) {
        /*
        Exercise 6: You have to create a custom calculator with following operations
        1. + -> Addition
        2. - -> Subtraction
        3. * -> Multiplication
        4. / -> Division

        which throws the following exceptions:
        1. Invalid input exception
        2. Cannot divide by zero exception
        3. Max input exception if any of the inputs is greater than 100,000
        4. Max multiplier reached exception - don't allow any multiplication input to be greater than 7000

         */

        Scanner sc = new Scanner(System.in);

        while (true) {
            try {
                System.out.println("\nEnter first number (or type -1 to exit): ");
                int a = sc.nextInt();

                if (a == -1) {
                    System.out.println("Calculator exited.");
                    break;
                }

                System.out.println("Enter second number: ");
                int b = sc.nextInt();

                CustomCalculator calc = new CustomCalculator(a, b);

                System.out.println("Enter operator (+, -, *, /): ");
                char op = sc.next().charAt(0);


                int result = calc.evaluate(op);

                System.out.println("Result: " + result);

            } catch (MaxInputException e) {
                System.out.println("Max Input Exception: " + e.getMessage());
            } catch (InvalidInputException e) {
                System.out.println("Invalid Input Exception: " + e.getMessage());
            } catch (MaxMultiplierReachedException e) {
                System.out.println("Max Multiplier Exception: " + e.getMessage());
            } catch (CannotDivideByZeroException e) {
                System.out.println("Cannot Divide By Zero: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Invalid input type. Please enter valid numbers.");
                sc.nextLine(); // clear buffer
            }
        }

        sc.close();
    }
}
