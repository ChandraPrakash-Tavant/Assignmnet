import java.util.Scanner;

// Custom exception
class NoMatchException extends Exception {

    public NoMatchException(String message) {
        super(message);
    }
}

public class NoMatchExceptionDemo {

    // Checks whether the entered string matches the expected string
    public static void checkCompanyName(String companyName)
            throws NoMatchException {

        String expectedName = "Tavant Technologies";

        if (!companyName.equals(expectedName)) {
            throw new NoMatchException(
                    "NoMatchException: The entered string does not match \""
                            + expectedName + "\"."
            );
        }

        System.out.println("String matched successfully.");
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the company name: ");
        String companyName = scanner.nextLine();

        try {
            checkCompanyName(companyName);
        } catch (NoMatchException exception) {
            System.out.println(exception.getMessage());
        } finally {
            scanner.close();
        }
    }
}