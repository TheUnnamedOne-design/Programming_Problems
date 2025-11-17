public class josephus {

        private static int Josephus(int n,int k)
        {
            int ans=0;
            int i=1;
            while(i<=n)
            {
                ans=(ans+k)%i;
                i++;
            }
            return ans+1;
        }
    
        public static void main(String[] args) {
        // Test Case 1: Classic example
        int ans1 = Josephus(7, 3);
        System.out.println("N=7, k=3: Safe position = " + ans1);
        
        // Test Case 2: Step count of 2
        int ans2 = Josephus(5, 2);
        System.out.println("N=5, k=2: Safe position = " + ans2);
        
        // Test Case 3: Single person
        int ans3 = Josephus(1, 1);
        System.out.println("N=1, k=1: Safe position = " + ans3);
        
        // Test Case 4: Large step count
        int ans4 = Josephus(10, 5);
        System.out.println("N=10, k=5: Safe position = " + ans4);
        
        // Test Case 5: Step count equals N
        int ans5 = Josephus(8, 8);
        System.out.println("N=8, k=8: Safe position = " + ans5);
        
        // Test Case 6: Small values
        int ans6 = Josephus(3, 2);
        System.out.println("N=3, k=2: Safe position = " + ans6);


        // Test Case 6: Small values
        int ans7 = Josephus(6, 2);
        System.out.println("N=6, k=2: Safe position = " + ans7);
    }


}
