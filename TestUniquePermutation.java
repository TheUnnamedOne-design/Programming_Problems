import java.util.*;

public class TestUniquePermutation {

    // DO NOT DEFINE uniqueSortedPermutation() here

    static void swap(StringBuilder s,int i,int j)
    {
        char ch=s.charAt(i);
        s.setCharAt(i, s.charAt(j));
        s.setCharAt(j, ch);
    }

    static void Permute(StringBuilder s,int ind,List<String> arr)
    {
        if(ind==s.length())
        {
            arr.add(s.toString());
            return;
        }
        for(int i=ind;i<s.length();i++)
        {
            swap(s,ind,i);
            Permute(s, ind+1, arr);
            swap(s,ind,i);
        }
    }

    public static List<String> uniqueSortedPermutation(String s1)
    {
        StringBuilder s=new StringBuilder(s1);
        List<String> arr=new ArrayList<>();
        Permute(s,0,arr);
        Collections.sort(arr);
        List<String> arr2=new ArrayList<>();
        Map<String,Integer> mp=new HashMap<>();
        for(String it:arr)
        {
            if(mp.getOrDefault(it, -1)==-1)
            {
                mp.put(it,1);
                arr2.add(it);
            }
        }
        return arr2;
    }

    public static void main(String[] args) {

        // ---------- TEST CASE 1 ----------
        String s1 = "ABC";      // all unique
        System.out.println("Test 1 (ABC):");
        List<String> res1 = uniqueSortedPermutation(s1);
        System.out.println(res1);
        System.out.println();

        // ---------- TEST CASE 2 ----------
        String s2 = "AAB";      // duplicates present
        System.out.println("Test 2 (AAB):");
        List<String> res2 = uniqueSortedPermutation(s2);
        System.out.println(res2);
        System.out.println();

        // ---------- TEST CASE 3 ----------
        String s3 = "AAA";      // all same
        System.out.println("Test 3 (AAA):");
        List<String> res3 = uniqueSortedPermutation(s3);
        System.out.println(res3);
        System.out.println();

        // ---------- TEST CASE 4 ----------
        String s4 = "BAC";      // random order
        System.out.println("Test 4 (BAC):");
        List<String> res4 = uniqueSortedPermutation(s4);
        System.out.println(res4);
        System.out.println();

        // ---------- TEST CASE 5 ----------
        String s5 = "ABCA";     // duplicate + length 4
        System.out.println("Test 5 (ABCA):");
        List<String> res5 = uniqueSortedPermutation(s5);
        System.out.println(res5);
        System.out.println();

        // ---------- TEST CASE 6 ----------
        String s6 = "XYZ"; 
        System.out.println("Test 6 (XYZ):");
        List<String> res6 = uniqueSortedPermutation(s6);
        System.out.println(res6);
        System.out.println();

        // ---------- TEST CASE 7 ----------
        String s7 = "112";      // numeric chars with duplicates
        System.out.println("Test 7 (112):");
        List<String> res7 = uniqueSortedPermutation(s7);
        System.out.println(res7);
        System.out.println();
    }
}
