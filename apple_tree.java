import java.util.*;
import java.io.*;
public class apple_tree {
    

    private static int MinApples(int a,int b,int n,int e,int w,int s)
    {
        if(a<=s*b) return a;
        else if(a<=s*b+e+w)
        {
            return a;
        }
        else return -1;
    }
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int a,b,n,e,w,s;
        a=sc.nextInt();
        b=sc.nextInt();
        n=sc.nextInt();
        e=sc.nextInt();
        w=sc.nextInt();
        s=sc.nextInt();

        System.out.println("MInimum apples : "+MinApples(a,b,n,e,w,s));

    }

}
