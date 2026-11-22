package test1;

public class Test {
    public static void main(String[] args) {
        //String s1 = new String("cao");
        String s1 = new String(new char[]{'a', 'b', 'c'});
        String s2 = s1.intern();
        System.out.println(s1 == s2);
    }
}
