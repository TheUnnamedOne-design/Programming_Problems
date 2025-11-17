import java.util.*;
import java.io.*;
public class gcd
{

    static int gcd(int a,int b)
    {
        if(b==0) return a;
        return gcd(b,a%b);
    }

    public static void main(String args[])
    {
        int a,b;
        Scanner sc=new Scanner(System.in);
        a=sc.nextInt();
        b=sc.nextInt();

        int ans=gcd(a,b);
        System.out.println(ans);
    }
}