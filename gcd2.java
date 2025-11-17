import java.util.*;
import java.io.*;
public class gcd2 {

    static class Result {

        int x,y;
        Result()
        {
            x=1;
            y=1;
        }        
    }


    private static int gcdexended(int a,int b,Result result)
    {
        if(a==0)
        {
            result.x=0;
            result.y=1;
            return b;
        }
        Result hold=new Result();
        int gcd=gcdexended(b%a,a,hold);
        result.x=hold.y-(b/a)*hold.x;
        result.y=hold.x;

        return gcd;
    }

    public static void main(String args[])
    {
       int a = 35, b = 15;
        Result result = new Result();
        int g = gcdexended(a, b, result);
        System.out.println("GCD is " + g);
        System.out.println("x is " + result.x + ", y is " + result.y);

    }
}
