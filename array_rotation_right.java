import java.io.*;
import java.util.*;

public class array_rotation_right
{

    static void reverse(int arr[],int l,int u)
    {
        while(l<u)
        {
            int t=arr[l];
            arr[l]=arr[u];
            arr[u]=t;
            l++;
            u--;
        }
    }

    static void arrayRotate(int arr[],int k)
    {
        k=k%arr.length;
        reverse(arr, 0, arr.length-k-1);
        reverse(arr, arr.length-k, arr.length-1);
        reverse(arr, 0, arr.length-1);
    }
    

    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        String ArrStr=sc.nextLine();

        String Strarr[]=(ArrStr.split(" "));
        int arr[]=new int[Strarr.length];

        int i,j;
        for(i=0;i<Strarr.length;i++)
        {
            arr[i]=Integer.parseInt(Strarr[i]);
        }

       


        int k=sc.nextInt();
        System.out.println();

        arrayRotate(arr,k);

         for(i=0;i<Strarr.length;i++)
        {
            System.out.print(arr[i]+" ");
        }
    }
}