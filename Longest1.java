

public class Longest1 {


    private static int longestOnesAfterKFlips(int arr[],int k)
    {
        int mx=Integer.MIN_VALUE;
        int nr=0;
        int l=0;

        for(int u=0;u<arr.length;u++)
        {
            if(arr[u]==0)
            {
                nr++;
            }

            while(nr>k)
            {
                if(arr[l]==0) nr--;
                l++;
            }

            int hold=u-l+1;
            if(hold>mx) mx=hold;
        }
        return mx;
    }
    

        public static void main(String[] args) {
        // Test Case 1: Basic example
        int[] arr1 = {1, 0, 0, 1, 1, 0, 1, 0, 1, 1, 1};
        int k1 = 2;
        int ans1 = longestOnesAfterKFlips(arr1, k1);
        System.out.println("Test 1: " + ans1);
        
        // Test Case 2: Single flip
        int[] arr2 = {1, 1, 0, 1, 0, 1, 0, 1};
        int k2 = 1;
        int ans2 = longestOnesAfterKFlips(arr2, k2);
        System.out.println("Test 2: " + ans2);
        
        // Test Case 3: No flips needed
        int[] arr3 = {1, 1, 1, 1, 1};
        int k3 = 0;
        int ans3 = longestOnesAfterKFlips(arr3, k3);
        System.out.println("Test 3: " + ans3);
        
        // Test Case 4: All zeros
        int[] arr4 = {0, 0, 0, 0, 0};
        int k4 = 3;
        int ans4 = longestOnesAfterKFlips(arr4, k4);
        System.out.println("Test 4: " + ans4);
        
        // Test Case 5: Larger array
        int[] arr5 = {1, 1, 0, 0, 1, 1, 0, 1, 1, 1};
        int k5 = 2;
        int ans5 = longestOnesAfterKFlips(arr5, k5);
        System.out.println("Test 5: " + ans5);
        
        // Test Case 6: Multiple flips
        int[] arr6 = {0, 1, 0, 1, 0, 1, 0, 1, 0};
        int k6 = 3;
        int ans6 = longestOnesAfterKFlips(arr6, k6);
        System.out.println("Test 6: " + ans6);
        
        // Test Case 7: Long sequence
        int[] arr7 = {1, 1, 1, 0, 0, 0, 1, 1, 1, 1, 0};
        int k7 = 3;
        int ans7 = longestOnesAfterKFlips(arr7, k7);
        System.out.println("Test 7: " + ans7);
        
        // Test Case 8: k equals number of zeros
        int[] arr8 = {1, 0, 1, 0, 1, 0, 1};
        int k8 = 3;
        int ans8 = longestOnesAfterKFlips(arr8, k8);
        System.out.println("Test 8: " + ans8);
    }

}
