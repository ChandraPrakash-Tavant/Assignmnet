public class FunctionCallCounter {

    // Shared counter for all objects of this class
    private static int callCount = 0;

    // Function whose calls are counted
    public void displayMessage() {
        callCount++;

        System.out.println("displayMessage() was called.");
    }

    // Returns the number of function calls
    public static int getCallCount() {
        return callCount;
    }

    public static void main(String[] args) {

        FunctionCallCounter object1 = new FunctionCallCounter();
        FunctionCallCounter object2 = new FunctionCallCounter();

        object1.displayMessage();
        object1.displayMessage();
        object2.displayMessage();

        System.out.println(
                "\nTotal number of function calls: "
                        + FunctionCallCounter.getCallCount()
        );
    }
}
