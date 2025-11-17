public class Maneuvering
{

    static int countPaths(int m,int n)
    {
        int matrix[][]=new int[m][n];
        for(int i=m-1; i>=0; i--) {
            for(int j=n-1; j>=0; j--) {
                if(i == m-1 && j == n-1)
                    matrix[i][j] = 1;
                else {
                    int right = (j + 1 < n) ? matrix[i][j+1] : 0;
                    int down  = (i + 1 < m) ? matrix[i+1][j] : 0;
                    matrix[i][j] = right + down;
                }
            }
        }

        return matrix[0][0];
    }

    public static void main(String[] args) {
    // Test Case 1: 2x2 matrix
    int m1 = 2, n1 = 2;
    int ans1 = countPaths(m1, n1);
    System.out.println("Test 1 (m=2, n=2): " + ans1);
    
    // Test Case 2: 2x3 matrix
    int m2 = 2, n2 = 3;
    int ans2 = countPaths(m2, n2);
    System.out.println("Test 2 (m=2, n=3): " + ans2);
    
    // Test Case 3: 3x3 matrix
    int m3 = 3, n3 = 3;
    int ans3 = countPaths(m3, n3);
    System.out.println("Test 3 (m=3, n=3): " + ans3);
    
    // Test Case 4: 4x4 matrix
    int m4 = 4, n4 = 4;
    int ans4 = countPaths(m4, n4);
    System.out.println("Test 4 (m=4, n=4): " + ans4);
    
    // Test Case 5: 3x4 matrix
    int m5 = 3, n5 = 4;
    int ans5 = countPaths(m5, n5);
    System.out.println("Test 5 (m=3, n=4): " + ans5);
    
    // Test Case 6: 5x5 matrix
    int m6 = 5, n6 = 5;
    int ans6 = countPaths(m6, n6);
    System.out.println("Test 6 (m=5, n=5): " + ans6);
    
    // Test Case 7: 1x5 matrix (edge case)
    int m7 = 1, n7 = 5;
    int ans7 = countPaths(m7, n7);
    System.out.println("Test 7 (m=1, n=5): " + ans7);
    
    // Test Case 8: 5x1 matrix (edge case)
    int m8 = 5, n8 = 1;
    int ans8 = countPaths(m8, n8);
    System.out.println("Test 8 (m=5, n=1): " + ans8);
    
    // Test Case 9: 3x7 matrix
    int m9 = 3, n9 = 7;
    int ans9 = countPaths(m9, n9);
    System.out.println("Test 9 (m=3, n=7): " + ans9);
    
    // Test Case 10: 6x6 matrix
    int m10 = 6, n10 = 6;
    int ans10 = countPaths(m10, n10);
    System.out.println("Test 10 (m=6, n=6): " + ans10);
}

}