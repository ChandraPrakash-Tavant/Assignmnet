import java.util.Scanner;

public class USERTRAIL {

    private int val1;
    private int val2;

    // Constructor
    public USERTRAIL(int val1, int val2) {
        this.val1 = val1;
        this.val2 = val2;
    }

    // Custom exception inside the same class
    static class NegativeResultException extends Exception {

        public NegativeResultException(String message) {
            super(message);
        }
    }

    // Checks whether val1 and val2 are positive, negative or zero
    public void show() {

        if (val1 > 0) {
            System.out.println("val1 is greater than zero.");
        } else if (val1 < 0) {
            System.out.println("val1 is less than zero.");
        } else {
            System.out.println("val1 is equal to zero.");
        }

        if (val2 > 0) {
            System.out.println("val2 is greater than zero.");
        } else if (val2 < 0) {
            System.out.println("val2 is less than zero.");
        } else {
            System.out.println("val2 is equal to zero.");
        }
    }

    // Calculates val1 - val2
    // Throws an exception if the result is negative
    public void calculate() throws NegativeResultException {

        int result = val1 - val2;

        if (result < 0) {
            throw new NegativeResultException(
                    "Exception: The result of val1 - val2 is less than zero."
            );
        }

        System.out.println("Result of val1 - val2: " + result);
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter val1: ");
        int firstValue = scanner.nextInt();

        System.out.print("Enter val2: ");
        int secondValue = scanner.nextInt();

        USERTRAIL userTrail = new USERTRAIL(firstValue, secondValue);

        System.out.println("\nChecking the values:");
        userTrail.show();

        System.out.println("\nCalculating val1 - val2:");

        try {
            userTrail.calculate();
        } catch (NegativeResultException exception) {
            System.out.println(exception.getMessage());
        }

        scanner.close();
    }
}