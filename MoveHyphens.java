import java.util.*;
import java.io.*;

public class MoveHyphens {

    static String moveHyphens(String s)
    {
        int n=s.length();

        int i,j;
        int ct=0;

        String ans="";
        for(i=0;i<n;i++)
        {
            if(s.charAt(i)=='-')
            {
                ans='-'+ans;
            }
            else
            {
                ans=ans+s.charAt(i);
            }
        }
        return ans;

    }

    public static void main(String args[])
    {
        // Hardcoded test cases
        String s1 = "hello-world-";
        String s2 = "I - love--Java";
        String s3 = "--abc-def---ghi";
        String s4 = "no-hyphens-here-";
        String s5 = "----Java----Rocks--";

        // Method calls (returns String)
        System.out.println("Result 1: " + moveHyphens(s1));
        System.out.println("Result 2: " + moveHyphens(s2));
        System.out.println("Result 3: " + moveHyphens(s3));
        System.out.println("Result 4: " + moveHyphens(s4));
        System.out.println("Result 5: " + moveHyphens(s5));
    }
}
