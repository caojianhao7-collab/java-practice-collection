package test3;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Test {

    public static void main(String[] args) {
        String text = "2026-10-01 10:30:21";
        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        LocalDateTime time = LocalDateTime.parse(text,dateTimeFormatter);
    }

    public static void main2(String[] args) {
        LocalDateTime time = LocalDateTime.parse("2023-05-15T10:30:00");
    }

    public static void main1(String[] args) {
        LocalDateTime now = LocalDateTime.now();
        System.out.println(now);

        LocalDateTime time = LocalDateTime.of(2026,3,30,12,30);
        System.out.println(time);
    }
}
