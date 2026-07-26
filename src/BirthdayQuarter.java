import java.time.DateTimeException;
import java.time.LocalDate;
import java.util.Scanner;

public class BirthdayQuarter {

    // Enumeration containing all months of the year
    enum Month {
        Jan, Feb, Mar,
        Apr, May, Jun,
        Jul, Aug, Sep,
        Oct, Nov, Dec
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Enter your birth date (1-31): ");
            int day = scanner.nextInt();

            System.out.print("Enter your birth month (Jan, Feb, Mar, etc.): ");
            String monthInput = scanner.next();

            System.out.print("Enter your birth year: ");
            int year = scanner.nextInt();

            // Convert input into the same format used by the enum
            String formattedMonth =
                    monthInput.substring(0, 1).toUpperCase()
                            + monthInput.substring(1).toLowerCase();

            // Check whether the month matches an enum value
            Month birthMonth = Month.valueOf(formattedMonth);

            // Convert enum position into a month number
            int monthNumber = birthMonth.ordinal() + 1;

            // Validate the complete birthday
            LocalDate birthday = LocalDate.of(year, monthNumber, day);

            String quarter;

            switch (birthMonth) {
                case Jan:
                case Feb:
                case Mar:
                    quarter = "Q1";
                    break;

                case Apr:
                case May:
                case Jun:
                    quarter = "Q2";
                    break;

                case Jul:
                case Aug:
                case Sep:
                    quarter = "Q3";
                    break;

                case Oct:
                case Nov:
                case Dec:
                    quarter = "Q4";
                    break;

                default:
                    quarter = "Unknown";
            }

            System.out.println("\nYour birthday is: " + birthday);
            System.out.println("You were born in " + quarter + " of the year.");

        } catch (IllegalArgumentException exception) {
            System.out.println(
                    "Invalid month. Enter Jan, Feb, Mar, Apr, May, Jun, "
                            + "Jul, Aug, Sep, Oct, Nov, or Dec."
            );

        } catch (DateTimeException exception) {
            System.out.println("Invalid birthday date.");

        } catch (Exception exception) {
            System.out.println("Invalid input. Enter the date and year as numbers.");

        } finally {
            scanner.close();
        }
    }
}