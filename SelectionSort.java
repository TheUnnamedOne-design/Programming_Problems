import java.util.*;
import java.io.*;

public class SelectionSort {


    private static void selectionSort(int arr[])
    {
        int i,j;
        int t;
        int mn=-1;
        int n=arr.length;
        for(i=0;i<n;i++)
        {
            mn=arr[i];
            int ind=i;
            for(j=i;j<n;j++)
            {
                if(arr[j]<mn)
                {
                    mn=arr[j];
                    ind=j;
                }
            }   

            t=arr[i];
            arr[i]=arr[ind];
            arr[ind]=t;
        }
    }



    public static void main(String args[])
    {
        // Hardcoded test cases
        int[] arr1 = {64, 25, 12, 22, 11};
        int[] arr2 = {5, 1, 4, 2, 8};
        int[] arr3 = {20, 10, 30, 50, 40};
        int[] arr4 = {9, 7, 5, 3, 1};

        // Method calls (method NOT defined)
        System.out.println("Before sorting arr1: " + Arrays.toString(arr1));
        selectionSort(arr1);
        System.out.println("After sorting arr1:  " + Arrays.toString(arr1));

        System.out.println("\nBefore sorting arr2: " + Arrays.toString(arr2));
        selectionSort(arr2);
        System.out.println("After sorting arr2:  " + Arrays.toString(arr2));

        System.out.println("\nBefore sorting arr3: " + Arrays.toString(arr3));
        selectionSort(arr3);
        System.out.println("After sorting arr3:  " + Arrays.toString(arr3));

        System.out.println("\nBefore sorting arr4: " + Arrays.toString(arr4));
        selectionSort(arr4);
        System.out.println("After sorting arr4:  " + Arrays.toString(arr4));
    }

}
