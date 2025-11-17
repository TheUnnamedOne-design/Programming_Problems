import java.util.HashMap;
import java.util.Map;

public class IsStrobogrammatic {

    // DO NOT DEFINE isStrobogrammatic() as per your rules
    static boolean isStrobogrammatic(String num) {
        
        int i=0,j=num.length()-1;
        Map<Character,Character> mp=new HashMap<>();
        mp.put('1', '1');
        mp.put('0', '0');
        mp.put('8', '8');
        mp.put('6', '9');
        mp.put('9', '6');
        while(i<j)
        {
            char ch=mp.getOrDefault(num.charAt(i), '-');
            if(ch!=num.charAt(j)) return false;
            i++;
            j--;
        }
        return true;
    }

    public static void main(String[] args) {

        // ---------- TEST CASES FOR STROBOGRAMMATIC CHECK ----------

        String t1 = "69";          // True
        String t2 = "88";          // True
        String t3 = "818";         // True
        String t4 = "696";         // True
        String t5 = "101";         // True
        String t6 = "619";         // True
        String t7 = "962269";      // True

        String f1 = "123";         // False
        String f2 = "95";          // False
        String f3 = "110";         // False
        String f4 = "968";         // False
        String f5 = "2";           // False
        String f6 = "7006";        // False
        String f7 = "689";         // False

        // ---------- CALLS TO METHOD (YOU WILL IMPLEMENT IT) ----------

        System.out.println(t1 + " → " + isStrobogrammatic(t1));
        System.out.println(t2 + " → " + isStrobogrammatic(t2));
        System.out.println(t3 + " → " + isStrobogrammatic(t3));
        System.out.println(t4 + " → " + isStrobogrammatic(t4));
        System.out.println(t5 + " → " + isStrobogrammatic(t5));
        System.out.println(t6 + " → " + isStrobogrammatic(t6));
        System.out.println(t7 + " → " + isStrobogrammatic(t7));

        System.out.println(f1 + " → " + isStrobogrammatic(f1));
        System.out.println(f2 + " → " + isStrobogrammatic(f2));
        System.out.println(f3 + " → " + isStrobogrammatic(f3));
        System.out.println(f4 + " → " + isStrobogrammatic(f4));
        System.out.println(f5 + " → " + isStrobogrammatic(f5));
        System.out.println(f6 + " → " + isStrobogrammatic(f6));
        System.out.println(f7 + " → " + isStrobogrammatic(f7));

    }
}
