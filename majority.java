import java.util.*;
import java.io.*;

public class majority {

    // DO NOT DEFINE THE METHOD — as requested
    static void printMajorityElement(int arr[]) {
        int n=arr.length;                    

        int i,j;

        int ans=arr[0];
        int v=0;
        for(i=0;i<n;i++)
        {

            if(arr[i]==ans) v++;
            else v--;
            if(v==0)
            {
                ans=arr[i];
                v++;
            }
        }
        System.out.println(ans);
    }

    public static void main(String args[]) {

        // Hardcoded test cases
        int[] arr1 = {3, 3, 4, 2, 4, 4, 2, 4, 4};
        int[] arr2 = {3, 3, 4, 2, 4, 4, 2, 4};
        int[] arr3 = {1, 1, 1, 2, 3, 4, 1};
        int[] arr4 = {5, 5, 5, 5, 2, 3, 4, 1};
        
        // Calls to method (just printing results)
        System.out.println("Array 1:");
        printMajorityElement(arr1);

        System.out.println("\nArray 2:");
        printMajorityElement(arr2);

        System.out.println("\nArray 3:");
        printMajorityElement(arr3);

        System.out.println("\nArray 4:");
        printMajorityElement(arr4);
    }
}
