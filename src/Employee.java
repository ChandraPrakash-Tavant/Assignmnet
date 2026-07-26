import java.time.LocalDate;
import java.util.Scanner;

public class Employee extends Person implements Payable {

    private double salary;
    private String mailingAddress;
    private double amountDue;

    // Employee constructor
    public Employee(String firstName,
                    String lastName,
                    String emailAddress,
                    LocalDate dateOfBirth,
                    double salary,
                    String mailingAddress) {

        // Calls the Person constructor
        super(firstName, lastName, emailAddress, dateOfBirth);

        this.salary = salary;
        this.mailingAddress = mailingAddress;

        // Salary is initially the amount payable to the employee
        this.amountDue = salary;
    }

    // Accepts employee values
    public static Employee acceptValues(Scanner scanner) {

        System.out.print("Enter first name: ");
        String firstName = scanner.nextLine();

        System.out.print("Enter last name: ");
        String lastName = scanner.nextLine();

        System.out.print("Enter email address: ");
        String emailAddress = scanner.nextLine();

        System.out.print("Enter birth year: ");
        int year = scanner.nextInt();

        System.out.print("Enter birth month: ");
        int month = scanner.nextInt();

        System.out.print("Enter birth date: ");
        int day = scanner.nextInt();

        System.out.print("Enter salary: ");
        double salary = scanner.nextDouble();

        scanner.nextLine();

        System.out.print("Enter mailing address: ");
        String mailingAddress = scanner.nextLine();

        LocalDate dateOfBirth = LocalDate.of(year, month, day);

        return new Employee(
                firstName,
                lastName,
                emailAddress,
                dateOfBirth,
                salary,
                mailingAddress
        );
    }

    // Displays person and employee values
    public void displayEmployeeDetails() {

        System.out.println("\nEMPLOYEE DETAILS");
        System.out.println("----------------");

        // Method inherited from Person
        displayDetails();

        System.out.println("Salary          : " + salary);
        System.out.println("Mailing address : " + mailingAddress);
    }

    // Payable interface method 1
    @Override
    public double retrieveAmountDue() {
        return amountDue;
    }

    // Payable interface method 2
    @Override
    public void addToAmountDue(double amount) {

        if (amount > 0) {
            amountDue += amount;
            System.out.println("Amount added successfully.");
        } else {
            System.out.println("Amount must be greater than zero.");
        }
    }

    // Payable interface method 3
    @Override
    public String paymentAddress() {
        return mailingAddress;
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Employee employee = acceptValues(scanner);

        employee.displayEmployeeDetails();

        // Methods inherited from Person
        System.out.println("\nPERSON METHODS");
        System.out.println("--------------");

        employee.adult();
        System.out.println("Sun sign        : " + employee.sunSign());
        System.out.println("Screen name     : " + employee.screenName());
        employee.birthday();

        // Methods implemented from Payable
        System.out.println("\nPAYMENT DETAILS");
        System.out.println("---------------");

        System.out.println(
                "Initial amount due : " + employee.retrieveAmountDue()
        );

        System.out.println(
                "Payment address    : " + employee.paymentAddress()
        );

        System.out.print("\nEnter additional amount due: ");
        double additionalAmount = scanner.nextDouble();

        employee.addToAmountDue(additionalAmount);

        System.out.println(
                "Updated amount due : " + employee.retrieveAmountDue()
        );

        scanner.close();
    }
}