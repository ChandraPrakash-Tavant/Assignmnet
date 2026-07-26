import java.util.Arrays;
import java.util.Scanner;

public class MergeSortedArrays {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Read array A
        System.out.print("Enter the size of array A: ");
        int sizeA = scanner.nextInt();

        int[] A = new int[sizeA];

        System.out.println("Enter elements of array A in ascending order:");

        for (int i = 0; i < sizeA; i++) {
            A[i] = scanner.nextInt();
        }

        // Read array B
        System.out.print("Enter the size of array B: ");
        int sizeB = scanner.nextInt();

        int[] B = new int[sizeB];

        System.out.println("Enter elements of array B in ascending order:");

        for (int i = 0; i < sizeB; i++) {
            B[i] = scanner.nextInt();
        }

        // Array C stores elements from both A and B
        int[] C = new int[sizeA + sizeB];

        int i = 0; // Index for array A
        int j = 0; // Index for array B
        int k = 0; // Index for array C

        // Compare elements from A and B
        while (i < sizeA && j < sizeB) {

            if (A[i] <= B[j]) {
                C[k] = A[i];
                i++;
            } else {
                C[k] = B[j];
                j++;
            }

            k++;
        }

        // Copy remaining elements from array A
        while (i < sizeA) {
            C[k] = A[i];
            i++;
            k++;
        }

        // Copy remaining elements from array B
        while (j < sizeB) {
            C[k] = B[j];
            j++;
            k++;
        }

        System.out.println("\nArray A: " + Arrays.toString(A));
        System.out.println("Array B: " + Arrays.toString(B));
        System.out.println("Merged sorted array C: " + Arrays.toString(C));

        scanner.close();
    }
}