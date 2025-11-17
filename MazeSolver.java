import java.util.*;
import java.io.*;

public class MazeSolver {


    private static boolean solver(int arr[][],int soln[][],int r,int c)
    {
        if(r==arr.length-1&&c==arr[0].length-1)
        {

            for(int i=0;i<arr.length;i++)
            {
                for(int j=0;j<arr[0].length;j++)
                {
                    System.out.print(soln[i][j]+" ");
                }
                System.out.println();
            }

            return true;
        }

        if(r!=arr.length-1&&arr[r+1][c]==1)
        {
           soln[r+1][c]=1;
           boolean v1=solver(arr, soln, r+1, c);
           soln[r+1][c]=0;
           if(v1) return v1;
        }

        if(c!=arr.length-1&&arr[r][c+1]==1)
        {
           soln[r][c+1]=1;
           boolean v1=solver(arr, soln, r, c+1);
           soln[r][c+1]=0;
           if(v1) return v1;
        }

        return false;
    }


    private static void solveMaze(int arr[][])
    {
        int m=arr.length;
        int n=arr[0].length;

        int soln[][]=new int[m][n];
        soln[0][0]=1;

        solver(arr,soln,0,0);

        
    }

    public static void main(String args[]) {

        int[][] maze1 = {
        {1, 0, 0, 0},
        {1, 1, 0, 1},
        {0, 1, 0, 0},
        {1, 1, 1, 1}
    };

    // Hardcoded test case 2
    int[][] maze2 = {
        {1, 1, 0, 0},
        {0, 1, 1, 0},
        {0, 0, 1, 1},
        {0, 0, 0, 1}
    };

    // Hardcoded test case 3
    int[][] maze3 = {
        {1, 1, 1},
        {0, 1, 0},
        {0, 1, 1}
    };


    int[][] maze4 = {
        {1, 1, 1},
        {1, 0, 0},
        {1, 0, 1}
    };

    int[][] maze5 = {
        {1, 1, 0, 1},
        {1, 1, 1, 0},
        {0, 0, 1, 0},
        {1, 1, 0, 0}  // destination is 0 → unreachable
    };

    int[][] maze6 = {
        {1, 0},
        {0, 1}
    };

    // FUNCTION CALLS
    System.out.println("Maze 1 Solution:");
    solveMaze(maze1);

    System.out.println("\nMaze 2 Solution:");
    solveMaze(maze2);

    System.out.println("\nMaze 3 Solution:");
    solveMaze(maze3);

    System.out.println("\nMaze 4 Solution (No path exists):");
    solveMaze(maze4);

    System.out.println("\nMaze 5 Solution (No path exists):");
    solveMaze(maze5);

    System.out.println("\nMaze 6 Solution (No path exists):");
    solveMaze(maze6);
    }


}

