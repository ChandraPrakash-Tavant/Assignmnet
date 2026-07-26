public class Fibonacci {
    public static void main(String[] args) {

        int firstNumber = 0;
        int secondNumber = 1;

        System.out.println("Fibonacci series up to 200:");

        while (firstNumber <= 200) {
            System.out.print(firstNumber + " ");

            int nextNumber = firstNumber + secondNumber;
            firstNumber = secondNumber;
            secondNumber = nextNumber;
        }
    }
}
