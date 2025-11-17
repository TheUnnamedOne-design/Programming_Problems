import java.util.*;
import java.io.*;

public class NQueensTest {

    static boolean IsSafe(int mat[][],int r,int c,int n)
    {
        int i=r,j=c;
        for(i=r-1;i>=0;i--) if(mat[i][c]==1) return false;
        i=r;
        j=c;
        for(i=c-1;i>=0;i--) if(mat[r][i]==1) return false;
         i=r;
         j=c;
        while(i>=0&&j>=0)
        {
            if(mat[i][j]==1) return false;
            i--;
            j--;
        }
         i=r;
        j=c;
        while(i>=0&&j<n)
        {
            if(mat[i][j]==1) return false;
            i--;
            j++;
        }
        return true;
    }

    static boolean Solver(int mat[][],int r)
    {
        if(r==mat.length) 
        {
            int n=mat.length;
            for(int i=0;i<n;i++)
            {
                for(int j=0;j<n;j++)
                {
                    System.out.print(mat[i][j]+" ");
                }
                System.out.println();
            }
            return  true;
        }
        int i;
        for(i=0;i<mat[0].length;i++)
        {
            if(IsSafe(mat, r, i,mat.length))
            {
                mat[r][i]=1;
                if(Solver(mat, r+1)) return true;
                mat[r][i]=0;
            }
        }
        return false;
    }

    static void solveNQueens(int n) {

        int mat[][]=new int[n][n];
        boolean b=Solver(mat, 0);

       
    }

    public static void main(String args[]) {

        // Hardcoded test cases
        int N1 = 4;
        int N2 = 5;
        int N3 = 6;
        int N4 = 7;
        int N5 = 8;

        // Function calls
        System.out.println("Solution for N = " + N1);
        solveNQueens(N1);

        System.out.println("\nSolution for N = " + N2);
        solveNQueens(N2);

        System.out.println("\nSolution for N = " + N3);
        solveNQueens(N3);

        System.out.println("\nSolution for N = " + N4);
        solveNQueens(N4);

        System.out.println("\nSolution for N = " + N5);
        solveNQueens(N5);
    }
}
