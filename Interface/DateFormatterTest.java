import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

interface DateFormatterUtil {

    static String formatDate(LocalDate date, String pattern) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(pattern);
        return date.format(formatter);
    }
}

public class DateFormatterTest {

    public static void main(String[] args) {

        LocalDate today = LocalDate.now();

        String format1 = DateFormatterUtil.formatDate(today, "dd-MM-yyyy");
        String format2 = DateFormatterUtil.formatDate(today, "yyyy/MM/dd");

        System.out.println("Format 1: " + format1);
        System.out.println("Format 2: " + format2);
    }
}