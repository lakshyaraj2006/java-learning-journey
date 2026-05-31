import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class CWH_102_CH15_PS {
    public static void main(String[] args) {
//        PS Q1
        ArrayList<String> ar = new ArrayList<>();

        ar.add("Student 1");
        ar.add("Student 2");
        ar.add("Student 3");
        ar.add("Student 4");
        ar.add("Student 5");
        ar.add("Student 6");
        ar.add("Student 7");
        ar.add("Student 8");
        ar.add("Student 9");
        ar.add("Student 10");

        for (Object o: ar) {
            System.out.println(o);
        }

//        PS Q2
        Date d = new Date();
        System.out.println(d.getHours() + ":" + d.getMinutes() + ":" + d.getSeconds());

//        PS Q3
        Calendar c = Calendar.getInstance();
        System.out.println(c.get(Calendar.HOUR_OF_DAY) + ":" + c.get(Calendar.MINUTE) + ":" + c.get(Calendar.SECOND));

//        PS Q4
        LocalDateTime dt = LocalDateTime.now();
        DateTimeFormatter df = DateTimeFormatter.ofPattern("H:m:s");

        String myTime = dt.format(df);
        System.out.println(myTime);

//        PS Q5
        Set<Integer> set = new HashSet<>();

        set.add(5);
        set.add(6);
        set.add(46);
        set.add(60);
        set.add(9);
        set.add(6);

        System.out.println(set);
    }
}
