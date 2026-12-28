import java.util.*;

public class InsertionSort {
    public static void main(String[] args) {

        int[] arr = {7, 3, 5, 2};

        // Start from the second element
        for (int i = 1; i < arr.length; i++) {

            // Store the element we want to insert
            int key = arr[i];

            // Start comparing with the previous element
            int j = i - 1;

            // Shift larger elements one position to the right
            while (j >= 0 && arr[j] > key) {

                arr[j + 1] = arr[j];
                j--;
            }

            // Insert key into its correct position
            arr[j + 1] = key;
        }

        System.out.println(Arrays.toString(arr));
    }
}

//Revise and Redo!!