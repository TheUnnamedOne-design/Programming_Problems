public class SimpleSieve {

    private static void simpleSieve(int n)
    {
        boolean nums[]=new boolean[n+1];
        int i;
        nums[0]=nums[1]=false;
        for(i=2;i<=n;i++) nums[i]=true;

        for(i=2;i*i<=n;i++)
        {
            if(nums[i])
            {
                int k=i;
                for(int j=2*k;j<=n;j+=k) nums[j]=false;
            }
        }

        for(i=0;i<=n;i++) if(nums[i]) System.out.print(i+" ");
    }

    public static void main(String[] args) {
    // Test Case 1: Small range
    System.out.println("Test 1 - Primes up to 10:");
    simpleSieve(10);
    System.out.println();
    
    // Test Case 2: Classic example
    System.out.println("Test 2 - Primes up to 30:");
    simpleSieve(30);
    System.out.println();
    
    // Test Case 3: Primes up to 50
    System.out.println("Test 3 - Primes up to 50:");
    simpleSieve(50);
    System.out.println();
    
    // Test Case 4: Edge case - very small
    System.out.println("Test 4 - Primes up to 2:");
    simpleSieve(2);
    System.out.println();
    
    // Test Case 5: Medium range
    System.out.println("Test 5 - Primes up to 100:");
    simpleSieve(100);
    System.out.println();
    
    // Test Case 6: Larger range
    System.out.println("Test 6 - Primes up to 200:");
    simpleSieve(200);
}

}
