import java.util.*;
import java.io.*;

public class MaxEquilibrium
{
    static int maxEquilibriumSum(int arr[])
    {
        int n=arr.length;
        int ind=-1;
        int total=0;
        for(int i=0;i<n;i++)
        {
            total+=arr[i];
        }

        int sm=0;

        int mn=1000000;


        for(int i=0;i<n;i++)
        {
            sm+=arr[i];
            int lh=total-sm;
            if(Math.abs(sm-lh)<mn)
            {
                mn=Math.abs(sm-lh);
                ind=i;
            }
        }
        return ind;
    }

    

    public static void main(String args[])
    {
        // Hardcoded test cases
        int[] arr1 = {1, 3, 5, 2, 2};        // Expected equilibrium sum example
        int[] arr2 = {2, 4, 6, 1, 3, 2};     // Another random test case
        int[] arr3 = {10, -10, 10, -10, 20}; // Another sample case

        // Function calls (method NOT defined)
        int res1 = maxEquilibriumSum(arr1);  
        int res2 = maxEquilibriumSum(arr2);
        int res3 = maxEquilibriumSum(arr3);

        // Display results
        System.out.println("Result 1 = " + res1);
        System.out.println("Result 2 = " + res2);
        System.out.println("Result 3 = " + res3);
    }
}
