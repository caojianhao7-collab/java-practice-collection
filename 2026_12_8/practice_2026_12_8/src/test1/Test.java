package test1;

public class Test {


    public static void main2(String[] args) {
        Integer a = 127;
        Integer b = 127;
        Integer c = 128;
        Integer d = 128;
        System.out.println(a == b);
        System.out.println(c == d);
        System.out.println(c.equals(d));
    }

    public static void main1(String[] args) {
        int num = 10;
        Integer num2 = Integer.valueOf(num);
        int num3 = num2.intValue();

        Integer a = 10;
        int b = a;
    }
}
