import java.util.*;
import java.util.regex.*;


class NaturalOrderComparator implements Comparator<String>
{
    @Override
    public int compare(String s1,String s2)
    {
        Pattern pattern=Pattern.compile("(\\D*)(\\d*)");
        Matcher m1=pattern.matcher(s1);
        Matcher m2=pattern.matcher(s2);
        while(m1.find()&&m2.find())
        {
            int txc=m1.group(1).compareTo(m2.group(1));
            if(txc!=0) return txc;

            String sn1=m1.group(2);
            String sn2=m2.group(2);

            if(sn1.isEmpty()) sn1="0";
            if(sn2.isEmpty()) sn2="0";

            int n1=Integer.parseInt(sn1);
            int n2=Integer.parseInt(sn2);
            if(n1!=n2) return n1-n2;
        }
        return s1.compareTo(s2);
    }
}

public class NaturalORder3 {

    public static void main(String[] args) {
        List<String> hardcoded = Arrays.asList(
            "file2.txt",
            "file10.txt",
            "file1.txt",
            "item01mark2",
            "item1mark3",
            "item10mark03",
            "item2.txt",
            "item11.txt",
            "chapter1_section4",
            "chapter1_section10",
            "chapter1_section2",
            "a1",
            "a10",
            "a2"
        );
        List<String> testList = new ArrayList<>(hardcoded);

        // Call the natural sort function (you should implement the comparator as discussed)
        Collections.sort(testList, new NaturalOrderComparator());

        System.out.println("Natural Sort Output:");
        for (String s : testList) {
            System.out.println(s);
        }
    }
    
}
