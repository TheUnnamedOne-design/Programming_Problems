import java.util.*;
import java.io.*;

public class Strobogrammatic {

    // DO NOT DEFINE THIS METHOD (as per instruction)
    static ArrayList<String> generateStrobogrammatic(int n) {
        if(n==1)
        {
            ArrayList<String> arr=new ArrayList<String>();
            arr.add("0");
            arr.add("1");
            arr.add("8");
            return arr;
        }
        else if(n==0)
        {
            ArrayList<String> arr=new ArrayList<>();
            arr.add("");
            return arr;
        }

        ArrayList<String> arr=generateStrobogrammatic(n-2);
        int s=arr.size();
        for(int i=0;i<s;i++)
        {
            String hold=arr.get(0);
            arr.add("0"+hold+"0");
            arr.add("1"+hold+"1");
            arr.add("8"+hold+"8");
            arr.add("6"+hold+"9");
            arr.add("9"+hold+"6");
            arr.remove(0);
        }
        return arr;

    }

    public static void main(String[] args) {

        // ---------- TEST CASE 1 ----------
        int n1 = 1;
        System.out.println("Strobogrammatic numbers of length " + n1 + ":");
        ArrayList<String> result1 = generateStrobogrammatic(n1);
        System.out.println(result1);

        // ---------- TEST CASE 2 ----------
        int n2 = 2;
        System.out.println("\nStrobogrammatic numbers of length " + n2 + ":");
        ArrayList<String> result2 = generateStrobogrammatic(n2);
        System.out.println(result2);

        // ---------- TEST CASE 3 ----------
        int n3 = 3;
        System.out.println("\nStrobogrammatic numbers of length " + n3 + ":");
        ArrayList<String> result3 = generateStrobogrammatic(n3);
        System.out.println(result3);

        // ---------- TEST CASE 4 ----------
        int n4 = 4;
        System.out.println("\nStrobogrammatic numbers of length " + n4 + ":");
        ArrayList<String> result4 = generateStrobogrammatic(n4);
        System.out.println(result4);

        // ---------- TEST CASE 5 ----------
        int n5 = 5;
        System.out.println("\nStrobogrammatic numbers of length " + n5 + ":");
        ArrayList<String> result5 = generateStrobogrammatic(n5);
        System.out.println(result5);

        // ---------- TEST CASE 6 ----------
        int n6 = 6;
        System.out.println("\nStrobogrammatic numbers of length " + n6 + ":");
        ArrayList<String> result6 = generateStrobogrammatic(n6);
        System.out.println(result6);

        // ---------- TEST CASE 7 ----------
        int n7 = 7;
        System.out.println("\nStrobogrammatic numbers of length " + n7 + ":");
        ArrayList<String> result7 = generateStrobogrammatic(n7);
        System.out.println(result7);
    }
}
