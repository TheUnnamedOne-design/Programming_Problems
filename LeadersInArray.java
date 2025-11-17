import java.util.*;
import java.io.*;

public class LeadersInArray
{

    static void printLeaders(int arr[])
    {
        int n=arr.length;

        int mx=-100000;
        for(int i=n-1;i>=0;i--)
        {
            if(arr[i]>=mx)
            {
                System.out.println(arr[i]+" ");
            }
            mx=Math.max(mx,arr[i]);
        }
    }

    public static void main(String args[])
    {
        // Hardcoded test cases
        int[] arr1 = {2, 4, 3, 6, 1, 0};
        int[] arr2 = {16, 17, 4, 3, 5, 2};
        int[] arr3 = {7, 10, 4, 10, 6, 5, 2};

        // Function calls
        System.out.println("Leaders in arr1:");
        printLeaders(arr1);   

        System.out.println("\nLeaders in arr2:");
        printLeaders(arr2);

        System.out.println("\nLeaders in arr3:");
        printLeaders(arr3);
    }
}
