import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;

public class Person {

    // Person information
    private String firstName;
    private String lastName;
    private String emailAddress;
    private LocalDate dateOfBirth;

    // Constructor 1: Accepts all four parameters
    public Person(String firstName, String lastName,
                  String emailAddress, LocalDate dateOfBirth) {

        this.firstName = firstName;
        this.lastName = lastName;
        this.emailAddress = emailAddress;
        this.dateOfBirth = dateOfBirth;
    }

    // Constructor 2: Accepts first name, last name and email
    public Person(String firstName, String lastName,
                  String emailAddress) {

        this.firstName = firstName;
        this.lastName = lastName;
        this.emailAddress = emailAddress;
        this.dateOfBirth = null;
    }

    // Constructor 3: Accepts first name, last name and date of birth
    public Person(String firstName, String lastName,
                  LocalDate dateOfBirth) {

        this.firstName = firstName;
        this.lastName = lastName;
        this.emailAddress = null;
        this.dateOfBirth = dateOfBirth;
    }

    // Displays whether the person is 18 or older
    public void adult() {

        if (dateOfBirth == null) {
            System.out.println(
                    "Adult status cannot be calculated because "
                            + "date of birth is not available."
            );
            return;
        }

        LocalDate today = LocalDate.now();

        if (dateOfBirth.isAfter(today)) {
            System.out.println("Invalid date of birth.");
            return;
        }

        int age = Period.between(dateOfBirth, today).getYears();

        if (age >= 18) {
            System.out.println(firstName + " is an adult.");
        } else {
            System.out.println(firstName + " is not an adult.");
        }

        System.out.println("Age: " + age);
    }

    // Returns the traditional Western sun sign
    public String sunSign() {

        if (dateOfBirth == null) {
            return "Cannot calculate because date of birth is unavailable.";
        }

        int day = dateOfBirth.getDayOfMonth();
        int month = dateOfBirth.getMonthValue();

        switch (month) {
            case 1:
                return day <= 19 ? "Capricorn" : "Aquarius";

            case 2:
                return day <= 18 ? "Aquarius" : "Pisces";

            case 3:
                return day <= 20 ? "Pisces" : "Aries";

            case 4:
                return day <= 19 ? "Aries" : "Taurus";

            case 5:
                return day <= 20 ? "Taurus" : "Gemini";

            case 6:
                return day <= 20 ? "Gemini" : "Cancer";

            case 7:
                return day <= 22 ? "Cancer" : "Leo";

            case 8:
                return day <= 22 ? "Leo" : "Virgo";

            case 9:
                return day <= 22 ? "Virgo" : "Libra";

            case 10:
                return day <= 22 ? "Libra" : "Scorpio";

            case 11:
                return day <= 21 ? "Scorpio" : "Sagittarius";

            case 12:
                return day <= 21 ? "Sagittarius" : "Capricorn";

            default:
                return "Invalid date";
        }
    }

    // Checks whether today is the person's birthday
    public void birthday() {

        if (dateOfBirth == null) {
            System.out.println(
                    "Birthday cannot be checked because "
                            + "date of birth is unavailable."
            );
            return;
        }

        LocalDate today = LocalDate.now();

        if (today.getDayOfMonth() == dateOfBirth.getDayOfMonth()
                && today.getMonthValue() == dateOfBirth.getMonthValue()) {

            System.out.println(
                    "Happy Birthday, " + firstName + " " + lastName + "!"
            );

        } else {
            System.out.println(
                    "Today is not " + firstName + "'s birthday."
            );
        }
    }

    // Generates a default screen name
    public String screenName() {

        String cleanFirstName = firstName
                .toLowerCase()
                .replaceAll("[^a-z0-9]", "");

        String cleanLastName = lastName
                .toLowerCase()
                .replaceAll("[^a-z0-9]", "");

        String screenName =
                cleanFirstName.substring(0, 1) + cleanLastName;

        if (dateOfBirth != null) {
            DateTimeFormatter formatter =
                    DateTimeFormatter.ofPattern("Mdd");

            screenName += dateOfBirth.format(formatter);
        }

        return screenName;
    }

    // Displays the person's information
    public void displayDetails() {

        System.out.println("First name    : " + firstName);
        System.out.println("Last name     : " + lastName);

        if (emailAddress == null) {
            System.out.println("Email address : Not provided");
        } else {
            System.out.println("Email address : " + emailAddress);
        }

        if (dateOfBirth == null) {
            System.out.println("Date of birth : Not provided");
        } else {
            System.out.println("Date of birth : " + dateOfBirth);
        }
    }
}