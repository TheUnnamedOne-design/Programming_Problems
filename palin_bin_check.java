import java.io.*;
import java.util.*;

public class palin_bin_check {

    private static boolean bin_checker(int n)
    {
        String bin=Integer.toBinaryString(n);
        System.out.println(bin);
        boolean ans=true;

        int i=0,j=bin.length()-1;

        while(i<j)
        {
            if(bin.charAt(i)!=bin.charAt(j))
            {
                ans=false;
                break;
            }
            i++;
            j--;
        }

        return ans;
    }

    public static void main(String args[])
    {
        int n;
        Scanner sc=new Scanner(System.in);
        n=sc.nextInt();

        System.out.println(bin_checker(n));

    }
    
}
