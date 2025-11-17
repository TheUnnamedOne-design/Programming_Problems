import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class NaturalSortExample {
    // Compile pattern: consecutive non-digits (\D*) then consecutive digits (\d*)
    private static final Pattern pattern = Pattern.compile("(\\D*)(\\d*)");

    public static void main(String[] args) {
        List<String> items = Arrays.asList(
            "item01mark2", "item1mark3", 
            "item10mark2", "item10mark03",
            "item2.txt", "item11.txt", "item10.txt", "item3.txt",
            "chapter1_section4", "chapter1_section10", "chapter1_section2"
        );
        System.out.println("Before sorting:");
        for (String item : items) System.out.println(item);

        items.sort(new Comparator<String>() {
            public int compare(String s1, String s2) {
                Matcher m1 = pattern.matcher(s1);
                Matcher m2 = pattern.matcher(s2);
                
                while (m1.find() && m2.find()) {
                    // Compare non-numeric part (group 1)
                    int textCompare = m1.group(1).compareTo(m2.group(1));
                    if (textCompare != 0) return textCompare;
                    // Compare numeric part (group 2), check for empty group
                    String num1 = m1.group(2);
                    String num2 = m2.group(2);
                    if (num1.isEmpty() && num2.isEmpty()) continue;
                    else if (num1.isEmpty()) return -1;
                    else if (num2.isEmpty()) return 1;
                    int diff = Integer.valueOf(num1).compareTo(Integer.valueOf(num2));
                    if (diff != 0) return diff;
                }
                // If everything so far is the same, shorter comes first
                return s1.length() - s2.length();
            }
        });

        System.out.println("\nAfter natural sorting:");
        for (String item : items) System.out.println(item);
    }
}
