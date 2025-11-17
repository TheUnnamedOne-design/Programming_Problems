import java.util.*;

public class CombinationsTest {

    private static void findAll(int arr[],int ind,int n,int r,int ct,int store[])
    {
        if(ct==r)
        {
            for(int i=0;i<r;i++)
            {
                System.out.print(store[i]+" ");
            }
            System.out.println();
            return;
        }
        if(ind==n) return;

        store[ct]=arr[ind];
        findAll(arr, ind+1, n, r, ct+1, store);
        findAll(arr, ind+1, n, r, ct, store);
    }

    private static void printCombination(int arr[],int n,int r)
    {
        int data[] = new int[r];
        findAll(arr, 0, n, r, 0, data);
    }

                   
    
    public static void main(String[] args) {
        // Test Case 1: 5C3 - Choose 3 from {1,2,3,4,5}
        int[] arr1 = {1, 2, 3, 4, 5};
        int r1 = 3;
        int n1 = arr1.length;
        System.out.println("Test 1: 5C3");
        printCombination(arr1, n1, r1);
        System.out.println();
        
        // Test Case 2: 4C2 - Choose 2 from {1,2,3,4}
        int[] arr2 = {1, 2, 3, 4};
        int r2 = 2;
        int n2 = arr2.length;
        System.out.println("Test 2: 4C2");
        printCombination(arr2, n2, r2);
        System.out.println();
        
        // Test Case 3: 6C4 - Choose 4 from {1,2,3,4,5,6}
        int[] arr3 = {1, 2, 3, 4, 5, 6};
        int r3 = 4;
        int n3 = arr3.length;
        System.out.println("Test 3: 6C4");
        printCombination(arr3, n3, r3);
        System.out.println();
        
        // Test Case 4: 7C3 - Choose 3 from {1,2,3,4,5,6,7}
        int[] arr4 = {1, 2, 3, 4, 5, 6, 7};
        int r4 = 3;
        int n4 = arr4.length;
        System.out.println("Test 4: 7C3");
        printCombination(arr4, n4, r4);
        System.out.println();
        
        // Test Case 5: 5C1 - Choose 1 from {1,2,3,4,5}
        int[] arr5 = {1, 2, 3, 4, 5};
        int r5 = 1;
        int n5 = arr5.length;
        System.out.println("Test 5: 5C1");
        printCombination(arr5, n5, r5);
        System.out.println();
        
        // Test Case 6: 5C5 - Choose all 5 from {1,2,3,4,5}
        int[] arr6 = {1, 2, 3, 4, 5};
        int r6 = 5;
        int n6 = arr6.length;
        System.out.println("Test 6: 5C5");
        printCombination(arr6, n6, r6);
        System.out.println();
        
        // Test Case 7: 8C5 - Choose 5 from {1,2,3,4,5,6,7,8}
        int[] arr7 = {1, 2, 3, 4, 5, 6, 7, 8};
        int r7 = 5;
        int n7 = arr7.length;
        System.out.println("Test 7: 8C5");
        printCombination(arr7, n7, r7);
        System.out.println();
        
        // Test Case 8: 3C2 - Choose 2 from {1,2,3}
        int[] arr8 = {1, 2, 3};
        int r8 = 2;
        int n8 = arr8.length;
        System.out.println("Test 8: 3C2");
        printCombination(arr8, n8, r8);

    }
}
