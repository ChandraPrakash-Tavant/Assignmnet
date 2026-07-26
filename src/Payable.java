public interface Payable {

    // Retrieves the amount due
    double retrieveAmountDue();

    // Adds an amount to the existing amount due
    void addToAmountDue(double amount);

    // Returns the address where payment should be sent
    String paymentAddress();
}