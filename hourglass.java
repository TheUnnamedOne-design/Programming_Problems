import java.io.*;
import java.util.*;
public class hourglass {
    
    static int hourglassCalculator(int arr[][],int m,int n)
    {
        int mx=-1;
        int sm=0;

        for(int i=0;i<m-3;i++)
        {
            for(int j=0;j<n-3;j++)
            {
                sm=arr[i][j]+arr[i][j+1]+arr[i][j+2]+arr[i+1][j+1]+arr[i+2][j]+arr[i+2][j+1]+arr[i+2][j+2];
                if(sm>mx)
                {
                    mx=sm;
                }
            }
        }

        return mx;
    }


    public static void main(String args[])
    {
        int m=6,n=6;
        int[][] arr = {
            {1, 1, 1, 0, 0, 0},
            {0, 1, 0, 0, 0, 0},
            {1, 1, 1, 0, 0, 0},
            {0, 0, 2, 4, 4, 0},
            {0, 0, 0, 2, 0, 0},
            {0, 0, 1, 2, 4, 0}
        };

        int ans=hourglassCalculator(arr,m,n);
        System.out.println(ans);

    }


}
