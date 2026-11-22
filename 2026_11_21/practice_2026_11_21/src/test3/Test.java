package test3;

public class Test {

    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("hello");
        StringBuilder other = sb;
        sb.append("hello123");
        System.out.println(other);
    }

    public static void main2(String[] args) {
        String s1 = new String("cao");
        String s2 = s1;
        s1 += 100;
        System.out.println(s2);
    }


    public static void main1(String[] args) {
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = 0; i < 10000; i++) {
            stringBuilder.append(i);
        }
        String s = stringBuilder.toString();
        System.out.println(s);
    }
}
