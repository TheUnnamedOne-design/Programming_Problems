import java.io.*;
import java.util.*;
public class swap_nibble {
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int ln=0b11110000 & n;
        int rn=0b00001111 & n;

        int nans=(ln>>4)|(rn<<4);

        System.out.println(nans);
        System.out.println(Integer.toBinaryString(n)+" ----> "+Integer.toBinaryString(nans));


    }
}
