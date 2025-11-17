import java.util.Arrays;
import java.util.Comparator;


class MoveComparator implements Comparator<int[]> {

    @Override
    public int compare(int[] a, int[] b) {
        // Sort by first column (a[0])
        return Integer.compare(a[0], b[0]);
    }
}

public class KnightTourTest {

    static int dir[][]={{-2,1},{-1,2},{1,2},{2,1},{2,-1},{1,-2},{-1,-2},{-2,-1}};


    static int getcount(int board[][],int x,int y,int n)
    {
        int s=dir.length;
        int nx,ny;
        int ct=0;
        for(int i=0;i<s;i++)
        {
            nx=x+dir[i][0];
            ny=y+dir[i][1];
            if(nx>=0&&nx<n&&ny>=0&&ny<n&&board[nx][ny]==-1) ct++;
        }
        return ct;
    }

    static int[][] getAllMoves(int board[][],int x,int y,int n)
    {
        int s=dir.length;
        int nx,ny;
        int moves[][]=new int[8][2];
        int total=0;
        for(int i=0;i<s;i++)
        {
            nx=x+dir[i][0];
            ny=y+dir[i][1];
            if(nx>=0&&nx<n&&ny>=0&&ny<n&&board[nx][ny]==-1)
            {
                int ct=getcount(board,nx,ny,n);
                moves[i][0]=ct;
                moves[i][1]=i;
                total++;
            }
            else
            {
                moves[i][1]=-1;
            }
        }

        int valid[][]=new int[total][2];
        int ctr=0;
        for(int i=0;i<s;i++)
        {
            if(moves[i][1]!=-1)
            {
                valid[ctr][0]=moves[i][0];
                valid[ctr][1]=moves[i][1];
                ctr++;
            }
        }
        Arrays.sort(valid, new MoveComparator());

        return valid;
    }




    static boolean KnightFind(int board[][],int r,int c,int n,int ct)
    {
        if(ct==n*n) return true;

        int moves[][]=getAllMoves(board,r,c,n);

        int s=moves.length;
        for(int i=0;i<s;i++)
        {

            int move=moves[i][1];
            int nx=r+dir[move][0];
            int ny=c+dir[move][1];

            board[nx][ny]=ct;
            if(KnightFind(board, nx, ny, n, ct+1)) return true;
            board[nx][ny]=-1;

        }

        return false;
    }

    static int[][] knightsTour(int n)
    {
        int board[][]=new int[n][n];

        int i;
        for(i=0;i<n;i++) Arrays.fill(board[i], -1);

        board[0][0]=0;

        if(!KnightFind(board, 0, 0, n, 1))
        {
            return(new int[][] {{0}});
        }

        return board;
    }


    public static void main(String[] args) {

        // ---------- TEST CASE 1 ----------
        int n1 = 5;
        System.out.println("Test 1 (n = 5):");
        print(knightsTour(n1));
        System.out.println();

        // ---------- TEST CASE 2 ----------
        int n2 = 6;
        System.out.println("Test 2 (n = 6):");
        print(knightsTour(n2));
        System.out.println();

        // ---------- TEST CASE 3 ----------
        int n3 = 8;
        System.out.println("Test 3 (n = 8):");
        print(knightsTour(n3));
        System.out.println();

        // ---------- TEST CASE 4 ----------
        int n4 = 3;     // No solution exists
        System.out.println("Test 4 (n = 3):");
        print(knightsTour(n4));
        System.out.println();

        // ---------- TEST CASE 5 ----------
        int n5 = 1;     // Trivial case
        System.out.println("Test 5 (n = 1):");
        print(knightsTour(n5));
        System.out.println();
    }


    // Helper printer
    static void print(int[][] board) {
        if (board == null) {
            System.out.println("No Knight's Tour exists.");
            return;
        }
        for (int[] row : board) {
            for (int x : row) {
                System.out.printf("%2d ", x);
            }
            System.out.println();
        }
    }


}
