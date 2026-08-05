import java.util.*;

public class ArraysInput {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Input array size
        System.out.print("Enter the number of elements: ");
        int n = sc.nextInt();

        // Create array
        int[] numbers = new int[n];

        // Input elements
        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++) {
            numbers[i] = sc.nextInt();
        }

        // Display elements
        System.out.println("Array elements are:");
        for (int i = 0; i < n; i++) {
            System.out.println(numbers[i]);
        }

        sc.close();
    }
}