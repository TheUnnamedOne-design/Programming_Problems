import java.io.*;
import java.util.*;

public class HamiltonianCycle {


    private static boolean FindCycle(int graph[][],int current,int visited[],int start,int visitedCount,ArrayList cycle)
    {

        if(visitedCount==graph.length&&graph[current][start]==1)
        {
            if(graph[current][start]==1)
            {
                cycle.add(start);
                return true;
            }
            else 
            {
                return false;
            }
        }
        for(int i=0;i<graph.length;i++)
        {
            if(visited[i]==0&&graph[current][i]==1)
            {
                cycle.add(i);
                visited[i]=1;
                visitedCount++;
                if(FindCycle(graph,i,visited,start,visitedCount,cycle)) return true;
                visitedCount--;
                visited[i]=0;
                cycle.remove(cycle.size()-1);
            }
        }
        return false;
    }

    private static void findHamiltonianCycle(int graph[][])
    {
        int n = graph.length;
        int[] visited = new int[n];
        ArrayList<Integer> cycle = new ArrayList<>();

        int start = 0;

        visited[start] = 1;
        cycle.add(start);

        boolean found = FindCycle(graph, start, visited, start, 1, cycle);

        if(found)
            System.out.println("Hamiltonian Cycle: " + cycle);
        else
            System.out.println("No Hamiltonian Cycle Found.");
    }

    public static void main(String args[])
    {
        // ---------- TEST CASE 1 ----------
        // Simple cycle: 0–1–2–3–0  (Hamiltonian cycle exists)
        int[][] graph1 = {
            {0, 1, 0, 1},
            {1, 0, 1, 0},
            {0, 1, 0, 1},
            {1, 0, 1, 0}
        };

        // ---------- TEST CASE 2 ----------
        // Fully connected graph (always has Hamiltonian cycle)
        int[][] graph2 = {
            {0, 1, 1, 1},
            {1, 0, 1, 1},
            {1, 1, 0, 1},
            {1, 1, 1, 0}
        };

        // ---------- TEST CASE 3 ----------
        // Hamiltonian cycle DOES NOT exist
        int[][] graph3 = {
            {0, 1, 0, 0},
            {1, 0, 1, 0},
            {0, 1, 0, 0},
            {0, 0, 0, 0}  // node 3 isolated → no Hamiltonian cycle
        };

        // ---------- TEST CASE 4 ----------
        // 5-vertex graph with Hamiltonian cycle
        int[][] graph4 = {
            {0, 1, 1, 0, 1},
            {1, 0, 1, 1, 0},
            {1, 1, 0, 1, 0},
            {0, 1, 1, 0, 1},
            {1, 0, 0, 1, 0}
        };

        // ---------- TEST CASE 5 ----------
        // 6-vertex graph – NO Hamiltonian Cycle
        int[][] graph5 = {
            {0,1,0,0,0,0},
            {1,0,1,1,0,0},
            {0,1,0,0,0,0},
            {0,1,0,0,1,0},
            {0,0,0,1,0,1},
            {0,0,0,0,1,0}
        };

        // ---------- Now Call the Hamiltonian Function (NOT DEFINED) ----------
        System.out.println("Graph 1:");
         findHamiltonianCycle(graph1);

        System.out.println("\nGraph 2:");
         findHamiltonianCycle(graph2);

        System.out.println("\nGraph 3 (No Cycle Expected):");
         findHamiltonianCycle(graph3);

        System.out.println("\nGraph 4:");
         findHamiltonianCycle(graph4);

        System.out.println("\nGraph 5 (No Cycle Expected):");
         findHamiltonianCycle(graph5);
    }
}
