package test3;

public class Test {
    public static void main(String[] args) {
        Integer[] arr = {1,2,3};
        //SwapDemo.swap(arr,1,2);
        SwapDemo.<Integer>swap(arr,1,2);
    }
}
