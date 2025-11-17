import java.util.HashMap;
import java.util.Map;

public class LexFirstPalindrome {


    private static boolean validity(HashMap<Character,Integer> mp)
    {
        int o=0;
        for(Map.Entry<Character,Integer> entry:mp.entrySet())
        {
            char k=entry.getKey();
            int f=entry.getValue();
            if(f%2==1) o++;
        }
        if(o>1) return false;
        return true;
    }


    private static int index(char ch)
    {
        ch=Character.toLowerCase(ch);
        return (int)(ch-'a');
    }

    private static char characterInt(int index)
    {
        return (char)((int)('a')+index);
    }

    private static String findLexicographicallyFirstPalindrome(String s)
    {
        String ans="";

        HashMap<Character,Integer> mp=new HashMap<>();

        int i;
        for(i=0;i<s.length();i++)
        {
            mp.put(s.charAt(i), mp.getOrDefault(s.charAt(i), 0)+1);
        }


        if(!validity(mp)) return "NOT POSSIBLE TO MAKE PALINDROME";
        String hold="";

        for(Map.Entry<Character,Integer> entry:mp.entrySet())
        {
            if(entry.getValue()%2==1)
            {
                hold+=entry.getKey();
                mp.put(entry.getKey(), entry.getValue()-1);
                break;
            }
        }

        int freq[]=new int[26];


        for(Map.Entry<Character,Integer> entry:mp.entrySet())
        {
            freq[index(entry.getKey())]=entry.getValue();
        }

        
        for(i=25;i>=0;i--)
        {
            if(freq[i]>0)
            {
                for(int j=0;j<freq[i]/2;j++)
                {
                    hold=characterInt(i)+hold+characterInt(i);
                }
            }
        }



        return hold;
    }

    public static void main(String[] args) {
    // Test Case 1: Basic example from problem
    String str1 = "aabcc";
    String result1 = findLexicographicallyFirstPalindrome(str1);
    System.out.println("Test 1: " + result1);
    
    // Test Case 2: Standard palindrome rearrangement
    String str2 = "malayalam";
    String result2 = findLexicographicallyFirstPalindrome(str2);
    System.out.println("Test 2: " + result2);
    
    // Test Case 3: Even length string
    String str3 = "aabbcc";
    String result3 = findLexicographicallyFirstPalindrome(str3);
    System.out.println("Test 3: " + result3);
    
    // Test Case 4: Odd length with one unique char
    String str4 = "aabbccd";
    String result4 = findLexicographicallyFirstPalindrome(str4);
    System.out.println("Test 4: " + result4);
    
    // Test Case 5: Cannot form palindrome
    String str5 = "abcd";
    String result5 = findLexicographicallyFirstPalindrome(str5);
    System.out.println("Test 5: " + result5);
    
    // Test Case 6: Single character
    String str6 = "a";
    String result6 = findLexicographicallyFirstPalindrome(str6);
    System.out.println("Test 6: " + result6);
    
    // Test Case 7: All same characters
    String str7 = "aaaa";
    String result7 = findLexicographicallyFirstPalindrome(str7);
    System.out.println("Test 7: " + result7);
    
    // Test Case 8: Multiple character types
    String str8 = "aabbccddee";
    String result8 = findLexicographicallyFirstPalindrome(str8);
    System.out.println("Test 8: " + result8);
    
    // Test Case 9: Odd length, multiple pairs
    String str9 = "aabbccddeef";
    String result9 = findLexicographicallyFirstPalindrome(str9);
    System.out.println("Test 9: " + result9);
}


    
}
