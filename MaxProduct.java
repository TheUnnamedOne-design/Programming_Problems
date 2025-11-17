public class MaxProduct {

    // DO NOT DEFINE this method
    static int maxProduct(int[] nums) {

        int mx=Integer.MIN_VALUE;
        int prod=1;

        for(int i=0;i<nums.length;i++)
        {
            prod=1;
            for(int j=i;j<nums.length;j++)
            {
                prod*=nums[j];
                if(prod>mx) mx=prod;
            }
        }
        return mx; 
    }

    public static void main(String[] args) {

        // ---------- TEST CASE 1 ----------
        int[] arr1 = {2, 3, -2, 4};
        System.out.println("Test 1: " + maxProduct(arr1));

        // ---------- TEST CASE 2 ----------
        int[] arr2 = {-2, 0, -1};
        System.out.println("Test 2: " + maxProduct(arr2));

        // ---------- TEST CASE 3 ----------
        int[] arr3 = {-2, 3, -4};
        System.out.println("Test 3: " + maxProduct(arr3));

        // ---------- TEST CASE 4 ----------
        int[] arr4 = {0, 2, -5, -2, -4, 3};
        System.out.println("Test 4: " + maxProduct(arr4));

        // ---------- TEST CASE 5 ----------
        int[] arr5 = {-1, -3, -10, 0, 60};
        System.out.println("Test 5: " + maxProduct(arr5));

        // ---------- TEST CASE 6 ----------
        int[] arr6 = {6, -3, -10, 0, 2};
        System.out.println("Test 6: " + maxProduct(arr6));

        // ---------- TEST CASE 7 ----------
        int[] arr7 = {1, -2, -3, 4};
        System.out.println("Test 7: " + maxProduct(arr7));

        // ---------- TEST CASE 8 ----------
        int[] arr8 = {-1, -1, -1, -1};
        System.out.println("Test 8: " + maxProduct(arr8));

        // ---------- TEST CASE 9 ----------
        int[] arr9 = {0, 0, 0, 0};
        System.out.println("Test 9: " + maxProduct(arr9));

        // ---------- TEST CASE 10 ----------
        int[] arr10 = {5, -2, -1, 3, -4, 2};
        System.out.println("Test 10: " + maxProduct(arr10));
    }
}
