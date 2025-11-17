import java.util.*;
import java.io.*;

public class QuickSort {

    private static int partition(int arr[], int low, int high) {
        int pivot = arr[high];   // pivot element
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (arr[j] <= pivot) {
                i++;

                // swap arr[i] and arr[j]
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        // place pivot in correct position
        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;

        return i + 1;    // return pivot index
    }

    private static void Quick_sort(int arr[], int low, int high) {
        if (low < high) {
            int index = partition(arr, low, high);

            Quick_sort(arr, low, index - 1);
            Quick_sort(arr, index + 1, high);
        }
    }

    public static void main(String args[]) {
        int[] arr1 = {64, 25, 12, 22, 11};
        int[] arr2 = {5, 1, 4, 2, 8};
        int[] arr3 = {20, 10, 30, 50, 40};
        int[] arr4 = {9, 7, 5, 3, 1};

        System.out.println("Before sorting arr1: " + Arrays.toString(arr1));
        Quick_sort(arr1, 0, arr1.length - 1);
        System.out.println("After sorting arr1:  " + Arrays.toString(arr1));

        System.out.println("\nBefore sorting arr2: " + Arrays.toString(arr2));
        Quick_sort(arr2, 0, arr2.length - 1);
        System.out.println("After sorting arr2:  " + Arrays.toString(arr2));

        System.out.println("\nBefore sorting arr3: " + Arrays.toString(arr3));
        Quick_sort(arr3, 0, arr3.length - 1);
        System.out.println("After sorting arr3:  " + Arrays.toString(arr3));

        System.out.println("\nBefore sorting arr4: " + Arrays.toString(arr4));
        Quick_sort(arr4, 0, arr4.length - 1);
        System.out.println("After sorting arr4:  " + Arrays.toString(arr4));
    }
}
