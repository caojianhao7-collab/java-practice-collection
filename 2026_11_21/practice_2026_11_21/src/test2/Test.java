package test2;

import java.util.Locale;

public class Test {

    public static void main10(String[] args) {
        String[] arr = "hello world hello hao".split(" ",3);
        String[] ip = "192.168.1.1".split("\\.");
    }

    public static void main9(String[] args) {
        String s = "hello world hello cc";
        String[] sArr = s.split(" ");
        System.out.println(sArr[0]);

    }

    public static void main8(String[] args) {
        String s = "   hello  world   ";
        System.out.println(s);
        String s2 = s.trim();
        System.out.println(s2);
    }

    public static void main7(String[] args) {
        String s1 = "caocao";
        String s2 = s1.substring(3);
        System.out.println(s2);
    }

    public static void main6(String[] args) {
        String date = String.format("%d-%d-%d", 2019, 9, 14);
    }

    public static void main5(String[] args) {
        String s = "hello";
        char[] arr = s.toCharArray();
        arr[0] = 'H';
        String result = new String(arr);
        String test = "Hello";
        System.out.println(result == test);
    }

    public static void main4(String[] args) {
        String s = "Hello Java";
        System.out.println(s.toUpperCase());
        System.out.println(s.toLowerCase());
    }

    public static void main3(String[] args) {
        String s = String.valueOf(1234);
        System.out.println(s);
        int a = Integer.parseInt("123");
        String c = String.valueOf(s);
        System.out.println(c);
    }

    public static void main2(String[] args) {
        String s = "aaabbbccc";
        System.out.println(s.lastIndexOf('a'));
        System.out.println(s.lastIndexOf('a',1));
        System.out.println(s.indexOf('b'));
        System.out.println(s.indexOf('a',1));
    }

    public static void main1(String[] args) {
        String a = new String("hello");
        String c = "Hello";
        System.out.println(a.equals(c));
        System.out.println(a.compareToIgnoreCase(c));
    }
}
