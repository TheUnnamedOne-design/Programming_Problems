import java.util.*;


public class chineseRemainder {


    private static int findMinX(int m[],int a[],int n)
    {
        int i;
        int x=1;
        while(true)
        {
            int f=1;
            for(i=0;i<n;i++)
            {
                if(x%m[i]!=a[i])
                {
                    f=0;
                    break;
                }
            }
            if(f==1) break;
            x++;
        }
        return x;
    }



    public static void main(String[] args) {
    // Test Case 1: Five congruences
    int[] a1 = {2, 3, 2, 1, 4};
    int[] m1 = {3, 5, 7, 11, 13};
    int ans1 = findMinX(m1, a1, 5);
    System.out.println("Test 1 (5 congruences): x = " + ans1);
    
    // Test Case 2: Six congruences
    int[] a2 = {1, 4, 6, 3, 5, 2};
    int[] m2 = {3, 5, 7, 11, 13, 17};
    int ans2 = findMinX(m2, a2, 6);
    System.out.println("Test 2 (6 congruences): x = " + ans2);
    
    // Test Case 3: Seven congruences
    int[] a3 = {2, 3, 1, 5, 4, 6, 10};
    int[] m3 = {3, 4, 5, 7, 11, 13, 17};
    int ans3 = findMinX(m3, a3, 7);
    System.out.println("Test 3 (7 congruences): x = " + ans3);
    
    // Test Case 4: Eight congruences
    int[] a4 = {1, 2, 3, 4, 5, 6, 7, 8};
    int[] m4 = {3, 5, 7, 11, 13, 17, 19, 23};
    int ans4 = findMinX(m4, a4, 8);
    System.out.println("Test 4 (8 congruences): x = " + ans4);
    
    // Test Case 5: Nine congruences
    int[] a5 = {2, 4, 6, 8, 10, 12, 14, 16, 20};
    int[] m5 = {3, 5, 7, 11, 13, 17, 19, 23, 29};
    int ans5 = findMinX(m5, a5, 9);
    System.out.println("Test 5 (9 congruences): x = " + ans5);

}

    
}
