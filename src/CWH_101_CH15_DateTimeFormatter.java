import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class CWH_101_CH15_DateTimeFormatter {
    public static void main(String[] args) {
        LocalDateTime dt = LocalDateTime.now();
        System.out.println(dt);

        DateTimeFormatter df = DateTimeFormatter.ofPattern("dd/MM/yyyy -- E H:m a");
        DateTimeFormatter df2 = DateTimeFormatter.ISO_LOCAL_DATE;

        String myDate = dt.format(df);
//        String myDate = dt.format(df2);
        System.out.println(myDate);
    }
}
